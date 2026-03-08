 import java.util.*;
import java.net.*;
import java.io.*;
public class serverprac {
    public static void main(String[] args)throws Exception {
        ServerSocket serverSocket=new ServerSocket(8800);
        Socket socket=serverSocket.accept();

        BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
        Scanner sc =new Scanner(System.in);

        

        System.out.print("message for server"+in.readLine());

        System.out.println("enter message for client");
        String msg=sc.nextLine();
        out.println(msg);
        sc.close();
        socket.close();
        
    }
}
 
