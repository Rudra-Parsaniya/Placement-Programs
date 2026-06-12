//package AskedInPlacement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DominantNo_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take size of array from user
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Take array elements as input
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Stores frequency of each number
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        // Count frequency of every element
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Count unique elements
        int uniqueCount = freqMap.size();

        List<Integer> dominantNumbers = new ArrayList<>();

        // Check if frequency > number of unique elements
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {

            int number = entry.getKey();
            int frequency = entry.getValue();

            if (frequency > uniqueCount) {
                dominantNumbers.add(number);
            }
        }

        // Print result
        if (dominantNumbers.isEmpty()) {
            System.out.println("No Dominant Number Found");
        } else {
            System.out.println("Dominant Numbers: " + dominantNumbers);
        }

        sc.close();
    }
}
