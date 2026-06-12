package Strings;

import java.util.Scanner;

public class PallindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your string: ");
        String s = sc.nextLine();

        int i = 0;
        int j = s.length()-1;

        boolean isPallindrome = true;
        
        while(i<j){
            if (s.charAt(i) != s.charAt(j)) {
                isPallindrome = false;
                break;
            }
            i++;
            j--;
        }
    
        if(isPallindrome==true){
            System.out.println("string is  pallindrome");
        }
        else{
            System.out.println("string is not pallindrome");
        }
    }   
}
