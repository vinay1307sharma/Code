import java.util.*;
public class question9 {
    public int calculateWordDifference(String input1) {
         String[] words = input1.split(" ");
         StringBuilder result = new StringBuilder();
         for (String word : words) {
            int sum = 0;
            int n = word.length();
            for (int i = 0; i < n / 2; i++) {
                sum += Math.abs(word.charAt(i) - word.charAt(n - 1 - i));
            }
            if (n % 2 != 0) {
                sum += (int) word.charAt(n / 2);
            }
            
            result.append(sum);
        }

        return Integer.parseInt(result.toString());
    }
}
