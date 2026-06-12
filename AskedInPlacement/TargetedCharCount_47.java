import java.util.*;

public class TargetedCharCount_47 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        System.out.print("Enter Character: ");
        char target = sc.next().charAt(0);

        int count = 0;

        char[] arr = str.toCharArray();

        for(char ch : arr) {

            if(ch == target) {
                count++;
            }
        }

        System.out.println(
                "Occurrence Count = " + count);

        sc.close();
    }
}