public class BitStuffing {
    public static String bitStuff(String data) {
        String result = "";
        int count = 0;
        
        for(int i = 0; i < data.length(); i++) {
            result += data.charAt(i);
            if(data.charAt(i) == '1') {
                count++;
                if(count == 5) {
                    result += "0"; // Insert 0 after 5 consecutive 1s
                    count = 0;
                }
            } else {
                count = 0;
            }
        }
        return result;
    }
    
    public static void main(String[] args) {
        String data = "1111101111";
        System.out.println("Original: " + data);
        System.out.println("Stuffed: " + bitStuff(data));
    }
}