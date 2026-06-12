package Arrays;

import java.util.*;

public class CountSumOfPairsEqualsk {

    public static int countPairs(int[] arr, int size, int k){
        int count = 0;
        for(int i=0; i<size; i++){
            for(int j=i+1; j<size; j++){
                if(arr[i] + arr[j] == k){
                    count++;
                }
            }
        }
        return count;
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

        System.out.println("Enter the value of k: ");
        int k = sc.nextInt();

        System.out.println(countPairs(arr, size, k));
    }
    
}
