//package AskedInPlacement;

import java.util.Scanner;

public class MaxMinEfficient_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input elements
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for(int num : arr) {

            // Maximum & Second Maximum
            if(num > max) {
                secondMax = max;
                max = num;
            }
            else if(num > secondMax && num != max) {
                secondMax = num;
            }

            // Minimum & Second Minimum
            if(num < min) {
                secondMin = min;
                min = num;
            }
            else if(num < secondMin && num != min) {
                secondMin = num;
            }
        }

        System.out.println("Maximum = " + max);
        System.out.println("Second Maximum = " + secondMax);
        System.out.println("Minimum = " + min);
        System.out.println("Second Minimum = " + secondMin);

        sc.close();
    }
}
