import java.util.Scanner;

public class CharStuffing {

    public static String charStuff(String data) {
        String FLAG = "FLAG";
        String ESC  = "ESC";
        StringBuilder stuffed = new StringBuilder();

        // Start with FLAG
        stuffed.append(FLAG);

        // Scan through each character of the input
        for (int i = 0; i < data.length(); i++) {
            char ch = data.charAt(i);
            if (ch == 'F') {   // If 'F' is part of FLAG, stuff ESC
                stuffed.append(ESC);
            }
            stuffed.append(ch);
        }

        // End with FLAG
        stuffed.append(FLAG);

        return stuffed.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string data: ");
        String data = sc.next();

        System.out.println("Original Data : " + data);
        System.out.println("After Stuffing: " + charStuff(data));
        
        sc.close();
    }
}