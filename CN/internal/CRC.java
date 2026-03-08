public class CRC {
    
    // XOR operation used in CRC division
    public static String xorOperation(String dividend, String divisor) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < dividend.length(); i++) {
            if (dividend.charAt(i) == divisor.charAt(i))
                result.append('0');
            else
                result.append('1');
        }
        return result.toString();
    }

    // Calculate CRC remainder
    public static String calculateCRC(String data, String generator) {
        int genLen = generator.length();
        
        // Append (generator.length - 1) zeros to data (without repeat)
        StringBuilder dividendBuilder = new StringBuilder(data);
        for (int i = 0; i < genLen - 1; i++) {
            dividendBuilder.append('0');
        }
        String dividend = dividendBuilder.toString();

        // Take the first generator-length bits
        String temp = dividend.substring(0, genLen);

        // Perform division
        for (int i = genLen; i < dividend.length(); i++) {
            if (temp.charAt(0) == '1') {
                // XOR with generator and bring down next bit
                temp = xorOperation(temp, generator) + dividend.charAt(i);
            } else {
                // If MSB = 0, just shift left and bring down next bit
                temp = temp.substring(1) + dividend.charAt(i);
            }
        }

        // One final step after loop (last remainder reduction)
        if (temp.charAt(0) == '1') {
            temp = xorOperation(temp, generator);
        } else {
            temp = temp.substring(1);
        }

        return temp; // remainder (CRC bits)
    }

    public static void main(String[] args) {
        String data = "11010011101100";        // Input data
        String generator = "1011";      // Generator polynomial (CRC-3)
        
        String crc = calculateCRC(data, generator);
        
        System.out.println("Data:        " + data);
        System.out.println("Generator:   " + generator);
        System.out.println("CRC:         " + crc);
        System.out.println("Transmitted: " + data + crc);
    }
}