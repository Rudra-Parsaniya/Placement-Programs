package Arrays;

import java.util.Scanner;

public class DeleteElement {

    public static int deleteElement(int[] arr, int size, int key){
        int index = -1;
        for(int i=0; i<size; i++){
            if(arr[i] == key){
                index = i;
                break;
            }
        }
        if(index == -1){
            System.out.println("Element not found in the array.");
            return size;
        }
        for(int i=index; i<size-1; i++){
            arr[i] = arr[i+1];
        }
        return size-1;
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

        System.out.println("Enter the element you want to delete: ");
        int key = sc.nextInt();

        size = deleteElement(arr, size, key);
        System.out.println("Updated array:");
        for (int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }

    }
}
