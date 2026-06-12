import java.util.*;

public class KthElementMergedArray_40 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of First Array: ");
        int m = sc.nextInt();

        int[] a = new int[m];

        System.out.println("Enter First Array Elements:");

        for(int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter Size of Second Array: ");
        int n = sc.nextInt();

        int[] b = new int[n];

        System.out.println("Enter Second Array Elements:");

        for(int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        int[] merged = new int[m + n];

        int index = 0;

        for(int num : a)
            merged[index++] = num;

        for(int num : b)
            merged[index++] = num;

        Arrays.sort(merged);

        System.out.println(
                "K-th Element = " + merged[k - 1]);

        sc.close();
    }
}