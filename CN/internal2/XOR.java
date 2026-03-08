import java.util.Scanner;

public class XOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();   // Read full line including spaces

        // Convert string to char array
        char[] arr = input.toCharArray();

        // XOR each character with 0 and print
        for (int i = 0; i < arr.length; i++) {
            char result = (char)(arr[i] ^ 0);  // XOR with 0 (no change)
            System.out.print(result);
        }

        sc.close();
    }
}
 
