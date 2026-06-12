import java.util.Scanner;

public class PalindromeNum {
    public static boolean isPalindrome(int n){
        int org = n;
        int rev = 0;

        while(n>0){
            int i = n%10;
            rev = rev*10 + i ;
            n = n/10;
        }
        return org == rev;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        
        System.out.println(isPalindrome(n));
    }
}
