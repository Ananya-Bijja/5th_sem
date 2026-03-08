import java.util.*;

public class BitStuff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice:\n1. Bit Stuffing\n2. Character Stuffing");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.println("Enter your data:");
        String s = sc.nextLine();

        if (n == 1) bit(s);
        else if (n == 2) charac(s);
        else System.out.print("Invalid choice!");
    }

    static void bit(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append("01111110 "); // start flag
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                c++;
                sb.append('1');
                if (c == 5) {
                    sb.append('0'); // insert stuffed 0
                    c = 0;
                }
            } else {
                sb.append('0');
                c = 0;
            }
        }
        sb.append(" 01111110"); // end flag
        System.out.println("Bit Stuffed Output: " + sb.toString());
    }

    static void charac(String s) {
        char FLAG = '$';
        char ESC = '\\';
        StringBuilder sb = new StringBuilder();
        sb.append(FLAG); // starting flag
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == FLAG || s.charAt(i) == ESC) {
                sb.append(ESC); // insert escape before FLAG/ESC
            }
            sb.append(s.charAt(i));
        }
        sb.append(FLAG); // ending flag
        System.out.println("Character Stuffed Output: " + sb.toString());
    }
}
