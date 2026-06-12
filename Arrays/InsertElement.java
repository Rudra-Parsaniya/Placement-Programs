package Arrays;

import java.util.Scanner;

public class InsertElement {

    public static void insertElement(int[]arr, int size, int element, int pos){
        for(int i=size; i>pos; i--){
            arr[i] = arr[i-1];
        }
        arr[pos] = element;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size + 1]; // +1 for the new element to be inserted
        
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("your array is: ");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Enter the element you want to insert: ");
        int element = sc.nextInt();
        System.out.println("Enter the position where you want to insert the element: ");
        int pos = sc.nextInt();

        insertElement(arr, size, element, pos);
        size++;

        System.out.println("Updated array:");
        for (int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        } 

    }
}
