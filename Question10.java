import java.util.*;
public class Question10 {
    public int calculateDigitalRoot(String input1) {
        
    String[] words = input1.split(" ");
        int totalLength = 0;

        // Calculate the total length of all words
        for (String word : words) {
            totalLength += word.length();
        }

        // Calculate the digital root of the total length
        while (totalLength > 9) {
            int sumOfDigits = 0;
            String s = String.valueOf(totalLength);
            for (char c : s.toCharArray()) {
                sumOfDigits += Character.getNumericValue(c);
            }
            totalLength = sumOfDigits;
        }

        return totalLength;
    }
}
