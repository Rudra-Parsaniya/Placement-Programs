import java.util.*;

public class CountDuplicates_37 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int duplicateCount = 0;

        for(int i = 0; i < n; i++) {

            boolean alreadyChecked = false;

            // Check if element already processed
            for(int j = 0; j < i; j++) {

                if(arr[i] == arr[j]) {
                    alreadyChecked = true;
                    break;
                }
            }

            if(alreadyChecked)
                continue;

            int frequency = 0;

            // Count frequency
            for(int j = 0; j < n; j++) {

                if(arr[i] == arr[j]) {
                    frequency++;
                }
            }

            if(frequency > 1)
                duplicateCount++;
        }

        System.out.println(
                "Duplicate Count = " + duplicateCount);

        sc.close();
    }
}