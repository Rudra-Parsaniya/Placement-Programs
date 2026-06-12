//package AskedInPlacement;
import java.util.*;

public class HarmoniousSubstring_6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        int n = str.length();

        // Generate all substrings
        for(int i = 0; i < n; i++) {

            for(int j = i; j < n; j++) {

                String sub = str.substring(i, j + 1);

                int maxFreq = 0;
                int minFreq = Integer.MAX_VALUE;

                // Check frequency of each character
                for(char ch = 'A'; ch <= 'Z'; ch++) {

                    int count = 0;

                    for(int k = 0; k < sub.length(); k++) {

                        if(Character.toUpperCase(sub.charAt(k)) == ch) {
                            count++;
                        }
                    }

                    if(count > 0) {
                        maxFreq = Math.max(maxFreq, count);
                        minFreq = Math.min(minFreq, count);
                    }
                }

                // Harmonious condition
                if(maxFreq - minFreq <= 1) {
                    System.out.println(sub);
                }
            }
        }

        sc.close();
    }
}