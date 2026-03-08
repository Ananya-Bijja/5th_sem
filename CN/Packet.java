// Packet/Frame Representation
class Packet {
    // Basic fields
    String sourceMAC;
    String destMAC;
    String sourceIP;
    String destIP;
    int sourcePort; // For Layer 4
    int destPort;   // For Layer 4
    String protocol; // e.g., "TCP", "UDP", "ICMP"
    String payload;
    int ttl; // For Router

    // Constructor, getters, setters
    // ...
}

// Port Abstraction
class Port {
    String id;
    NetworkDevice connectedDevice; // The device this port is part of
    Port connectedToPort; // The other end of the connection

    // Constructor, getters, setters
    // ...

    public void sendPacket(Packet p) {
        if (connectedToPort != null) {
            System.out.println(connectedDevice.getClass().getSimpleName() + " " + id + " sending packet to " + connectedToPort.getConnectedDevice().getClass().getSimpleName());
            connectedToPort.getConnectedDevice().receivePacket(p, connectedToPort);
        }
    }
}

// Common Interface for Network Devices
interface NetworkDevice {
    void receivePacket(Packet packet, Port incomingPort);
    void addPort(Port port);
    List<Port> getPorts();
}

// Hub Implementation
class Hub implements NetworkDevice {
    private List<Port> ports = new ArrayList<>();

    @Override
    public void addPort(Port port) {
        ports.add(port);
        port.setConnectedDevice(this);
    }

    @Override
    public List<Port> getPorts() {
        return ports;
    }

    @Override
    public void receivePacket(Packet packet, Port incomingPort) {
        System.out.println("Hub received packet from " + incomingPort.getId() + ". Broadcasting...");
        for (Port port : ports) {
            if (port != incomingPort) {
                port.sendPacket(packet);
            }
        }
    }
}

// Bridge/Switch Implementation (simplified, similar logic for both)
class Switch implements NetworkDevice {
    private List<Port> ports = new ArrayList<>();
    private Map<String, Port> macAddressTable = new HashMap<>(); // MAC -> Port

    @Override
    public void addPort(Port port) {
        ports.add(port);
        port.setConnectedDevice(this);
    }

    @Override
    public List<Port> getPorts() {
        return ports;
    }

    @Override
    public void receivePacket(Packet packet, Port incomingPort) {
        System.out.println("Switch received packet from " + incomingPort.getId());

        // Learning
        macAddressTable.put(packet.sourceMAC, incomingPort);
        System.out.println("Switch learned MAC: " + packet.sourceMAC + " on port " + incomingPort.getId());

        // Forwarding
        Port destinationPort = macAddressTable.get(packet.destMAC);
        if (destinationPort != null && destinationPort != incomingPort) {
            System.out.println("Switch forwarding packet to known MAC: " + packet.destMAC + " on port " + destinationPort.getId());
            destinationPort.sendPacket(packet);
        } else {
            System.out.println("Switch broadcasting packet (unknown/broadcast MAC): " + packet.destMAC);
            for (Port port : ports) {
                if (port != incomingPort) {
                    port.sendPacket(packet);
                }
            }
        }
    }
}

// Router Implementation (simplified)
class Router implements NetworkDevice {
    private List<Port> ports = new ArrayList<>();
    // Map IP address to port for the router's own interfaces
    private Map<String, Port> ipToPortMap = new HashMap<>();
    private Map<String, RouteEntry> routingTable = new HashMap<>(); // Dest IP -> RouteEntry

    // Internal class for routing table entries
    private static class RouteEntry {
        String nextHopIP;
        Port outgoingPort;

        public RouteEntry(String nextHopIP, Port outgoingPort) {
            this.nextHopIP = nextHopIP;
            this.outgoingPort = outgoingPort;
        }
    }

    @Override
    public void addPort(Port port) {
        ports.add(port);
        port.setConnectedDevice(this);
        // Assuming each port has an IP associated
        // For a full simulation, port would have its own IP/Subnet
        // ipToPortMap.put(port.getIPAddress(), port);
    }

    @Override
    public List<Port> getPorts() {
        return ports;
    }

    public void addRoute(String destinationNetwork, String nextHopIP, Port outgoingPort) {
        // Simplified: using destination IP as key, but real routing uses network prefixes
        routingTable.put(destinationNetwork, new RouteEntry(nextHopIP, outgoingPort));
    }

    @Override
    public void receivePacket(Packet packet, Port incomingPort) {
        System.out.println("Router received packet for " + packet.destIP + " from " + incomingPort.getId());

        // Decrement TTL
        packet.ttl--;
        if (packet.ttl <= 0) {
            System.out.println("Packet TTL expired. Dropping packet.");
            return;
        }

        // Routing decision
        RouteEntry route = routingTable.get(packet.destIP); // Simplified: direct IP match
        if (route != null) {
            System.out.println("Router forwarding packet via " + route.outgoingPort.getId() + " to " + route.nextHopIP);
            // In a real scenario, the router would update source/dest MAC for the next hop
            // For simplicity, we just forward the packet payload
            route.outgoingPort.sendPacket(packet);
        } else {
            System.out.println("No route found for " + packet.destIP + ". Dropping packet.");
        }
    }
}

// Firewall Implementation (simplified)
class Firewall implements NetworkDevice {
    private List<Port> ports = new ArrayList<>();
    private List<FirewallRule> rules = new ArrayList<>();

    // Internal class for firewall rules
    private static class FirewallRule {
        String sourceIP;
        String destIP;
        int destPort;
        String action; // "ALLOW" or "DENY"

        public FirewallRule(String sourceIP, String destIP, int destPort, String action) {
            this.sourceIP = sourceIP;
            this.destIP = destIP;
            this.destPort = destPort;
            this.action = action;
        }

        public boolean matches(Packet p) {
            boolean ipMatch = (sourceIP == null || sourceIP.equals(p.sourceIP)) &&
                              (destIP == null || destIP.equals(p.destIP));
            boolean portMatch = (destPort == 0 || destPort == p.destPort); // 0 for any port

            return ipMatch && portMatch;
        }
    }

    @Override
    public void addPort(Port port) {
        ports.add(port);
        port.setConnectedDevice(this);
    }

    @Override
    public List<Port> getPorts() {
        return ports;
    }

    public void addRule(String sourceIP, String destIP, int destPort, String action) {
        rules.add(new FirewallRule(sourceIP, destIP, destPort, action));
    }

    @Override
    public void receivePacket(Packet packet, Port incomingPort) {
        System.out.println("Firewall received packet from " + incomingPort.getId() + " for " + packet.destIP + ":" + packet.destPort);

        boolean allowed = false;
        for (FirewallRule rule : rules) {
            if (rule.matches(packet)) {
                if ("DENY".equals(rule.action)) {
                    System.out.println("Firewall denied packet: Rule matched DENY.");
                    return; // Drop packet
                } else if ("ALLOW".equals(rule.action)) {
                    allowed = true;
                    break; // Rule matched ALLOW, proceed
                }
            }
        }

        if (allowed) {
            System.out.println("Firewall allowed packet. Forwarding...");
            // For simplicity, just forward to all other ports.
            // In a real scenario, a firewall might integrate with routing logic.
            for (Port port : ports) {
                if (port != incomingPort) {
                    port.sendPacket(packet);
                }
            }
        } else {
            System.out.println("Firewall denied packet: No ALLOW rule matched, or default DENY.");
            // Default deny if no allow rule matches
        }
    }
}

// Main Simulation Class
public class NetworkSimulator {
    public static void main(String[] args) {
        // Create devices
        Hub hub1 = new Hub();
        Switch sw1 = new Switch();
        Router r1 = new Router();
        Firewall fw1 = new Firewall();

        // Create ports
        Port hubPort1 = new Port("Hub-P1");
        Port hubPort2 = new Port("Hub-P2");
        Port swPort1 = new Port("Switch-P1");
        Port swPort2 = new Port("Switch-P2");
        Port rPort1 = new Port("Router-P1");
        Port rPort2 = new Port("Router-P2");
        Port fwPort1 = new Port("Firewall-P1");
        Port fwPort2 = new Port("Firewall-P2");

        // Add ports to devices
        hub1.addPort(hubPort1);
        hub1.addPort(hubPort2);
        sw1.addPort(swPort1);
        sw1.addPort(swPort2);
        r1.addPort(rPort1);
        r1.addPort(rPort2);
        fw1.addPort(fwPort1);
        fw1.addPort(fwPort2);

        // Connect devices (simplified point-to-point connections for simulation)
        // Hub to Switch
        hubPort1.setConnectedToPort(swPort1);
        swPort1.setConnectedToPort(hubPort1);

        // Switch to Router
        swPort2.setConnectedToPort(rPort1);
        rPort1.setConnectedToPort(swPort2);

        // Router to Firewall
        rPort2.setConnectedToPort(fwPort1);
        fwPort1.setConnectedToPort(rPort2);

        // Configure router routes
        r1.addRoute("192.168.2.10", "192.168.2.1", rPort2); // Route to a specific IP via rPort2

        // Configure firewall rules
        fw1.addRule("192.168.1.10", "192.168.2.10", 80, "ALLOW"); // Allow HTTP from specific source
        fw1.addRule(null, null, 22, "DENY"); // Deny SSH from anywhere

        // Simulate a packet flow
        System.out.println("\n--- Packet from Host A (connected to Hub) to Host B (connected via Switch->Router->Firewall) ---");
        Packet p1 = new Packet("AA:AA:AA:AA:AA:AA", "BB:BB:BB:BB:BB:BB", "192.168.1.10", "192.168.2.10", 80, "TCP", "Hello World!", 64);
        hubPort2.sendPacket(p1); // Simulate host A sending packet to hub

        System.out.println("\n--- Packet that should be denied by Firewall (SSH) ---");
        Packet p2 = new Packet("CC:CC:CC:CC:CC:CC", "DD:DD:DD:DD:DD:DD", "192.168.1.20", "192.168.2.20", 22, "TCP", "SSH Attempt", 64);
        // Simulate this packet arriving at the firewall, perhaps directly for testing
        fwPort1.sendPacket(p2); // Assume this packet reached firewall from some upstream device

        System.out.println("\n--- Packet with expired TTL (should be dropped by Router) ---");
        Packet p3 = new Packet("EE:EE:EE:EE:EE:EE", "FF:FF:FF:FF:FF:FF", "192.168.3.10", "192.168.4.10", 80, "TCP", "Short TTL", 1);
        rPort1.sendPacket(p3); // Simulate this packet arriving at the router
    }
}