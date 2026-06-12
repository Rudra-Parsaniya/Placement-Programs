package Arrays;
// Function to check:
// 1. Array is in ascending order
// 2. At least one number occurs 3 or more times

import java.util.Scanner;

public class ArrayCheck {

    // Function returns 1 or 0
    static int checkArray(int arr[]) {

        // Check ascending order
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return 0;
            }
        }

        // Check occurrence count
        int count = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                count++;

                if (count >= 3) {
                    return 1;
                }

            } else {
                count = 1;
            }
        }

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = checkArray(arr);

        System.out.println("Output = " + result);
    }
}