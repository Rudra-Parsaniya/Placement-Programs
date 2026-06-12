package Arrays;

import java.util.*;
public class p {

    static int checkArray(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            if(arr[i] > arr[i+1]){
                return 0;
            }
        }

        int count = 1;
        
        for(int i=1; i<arr.length; i++){
            if(arr[i] == arr[i-1]){
                count++;
                if(count>=3){
                    return 1;
                }
            }
            else{
                count = 1;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("size of an array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("enter elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int result = checkArray(arr);
        System.out.println(result);
    }
    
}
