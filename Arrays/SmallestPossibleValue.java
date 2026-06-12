package Arrays;
import java.util.*;
public class SmallestPossibleValue {
        static long minNumber(long num) {
        char[] digits = String.valueOf(num).toCharArray(); //converts no. to char array
        Arrays.sort(digits); //sorts the char array

        if (digits[0] == '0') {
            for (int i = 1; i < digits.length; i++) {
                if (digits[i] != '0') {
                    char temp = digits[0];
                    digits[0] = digits[i];
                    digits[i] = temp;
                    break;
                }
            }
        }

        return Long.parseLong(new String(digits)); //converts back to number
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long num = sc.nextLong();
        System.out.println(minNumber(num));
    }

}


