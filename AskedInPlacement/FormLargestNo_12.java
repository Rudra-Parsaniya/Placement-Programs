import java.util.*;

public class FormLargestNo_12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size: ");
        int n = sc.nextInt();

        String[] arr = new String[n];

        System.out.println("Enter Numbers:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        for(int i = 0; i < n - 1; i++) {

            for(int j = i + 1; j < n; j++) {

                String a = arr[i] + arr[j];
                String b = arr[j] + arr[i];

                if(a.compareTo(b) < 0) {

                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        String result = "";

        for(String s : arr)
            result += s;

        System.out.println("Largest Number = " + result);
    }
}