import java.util.*;
import java.net.*;
import java.io.*;
public class clientprac {
    public static void main(String[] args)throws Exception {

        Socket socket=new Socket("localhost",8800);

        BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
        Scanner sc =new Scanner(System.in);

        System.out.println("enter message for server");
        String msg=sc.nextLine();
        out.println(msg);

        System.out.print("message for client"+in.readLine());
        sc.close();
        socket.close();
        
    }
}
