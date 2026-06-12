import java.util.Scanner;

public class Reverse {
    public static int reverseNumber(int n){
        int rev = 0;

        while(n>0){
            int i = n%10;
            rev = rev*10 + i ;
            n = n/10;
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        
        System.out.println(reverseNumber(n));
    }
}
