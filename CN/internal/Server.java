import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8081);
        Socket socket = server.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        // Receive message from client
        System.out.println("Client: " + in.readLine());

        // Type reply in terminal
        System.out.print("Enter message for client: ");
        String reply = sc.nextLine();
        out.println(reply);

        socket.close();
        server.close();
        sc.close();
    }
} 
