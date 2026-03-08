import java.io.*;
import java.net.*;

public class SimpleClient {
    public static void main(String[] args) {
        final String SERVER_IP = "127.0.0.1"; // localhost
        final int PORT = 5000;

        try (Socket socket = new Socket(SERVER_IP, PORT)) {
            System.out.println("Connected to server.");

            // Input & Output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Send message to server
            out.println("Hello Server!");

            // Read response
            String serverMessage = in.readLine();
            System.out.println("Server says: " + serverMessage);

            // Close connection
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}