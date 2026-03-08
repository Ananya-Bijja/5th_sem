import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 8081);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        Scanner sc = new Scanner(System.in);

        // Type message for server
        System.out.print("Enter message for server: ");
        String msg = sc.nextLine();
        out.println(msg);

        // Receive reply
        System.out.println("Server: " + in.readLine());

        socket.close();
        sc.close();
    }
}