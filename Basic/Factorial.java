import java.util.*;

public class Factorial {

    public static int factorial(int n){
        int fac = 1;
        for(int i=1; i<=n; i++){
            fac = fac * i;
        }

        return fac;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(factorial(n));

    }
}
