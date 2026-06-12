package Arrays;

import java.util.Scanner;

public class SearchUsingRec {

    public static boolean isPresent(int[] arr, int size, int key){
        if(size==0){
            return false;
        }
        if(arr[size-1] == key){
            return true;
        }
        return isPresent(arr, size-1, key);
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

        System.out.println("Enter the element you want to search: ");
        int key = sc.nextInt();

        System.out.println(isPresent(arr, size, key));
    }
    
}
