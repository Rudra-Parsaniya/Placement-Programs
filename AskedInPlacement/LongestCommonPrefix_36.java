import java.util.*;

public class LongestCommonPrefix_36 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Strings: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];

        System.out.println("Enter Strings:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        Arrays.sort(arr);

        String first = arr[0];
        String last = arr[n - 1];

        String prefix = "";

        int len = Math.min(first.length(),
                           last.length());

        for(int i = 0; i < len; i++) {

            if(first.charAt(i) == last.charAt(i))
                prefix += first.charAt(i);
            else
                break;
        }

        System.out.println(
                "Longest Common Prefix = " + prefix);

        sc.close();
    }
}