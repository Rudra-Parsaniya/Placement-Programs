package Arrays;

import java.util.Scanner;

public class RotateArray {

    public static void rotateArray(int [] arr, int size, int k){
        k = k%size; // in case k is greater than size of the array

        for(int i=0; i<k; i++){
            int last = arr[size-1];
            for(int j=size-1; j>0; j--){
                arr[j] = arr[j-1];
            }
            arr[0] = last;
        }
    }
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size]; 
        
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("your array is: ");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Enter the number of positions you want to rotate the array: ");
        int k = sc.nextInt();

        rotateArray(arr, size, k);

        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
    }
    
}
