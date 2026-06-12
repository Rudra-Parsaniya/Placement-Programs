import java.util.Scanner;

public class PowerOfNum {

    public static int power(int n, int p){
        int pow = 1;
        for(int i=1; i<=p; i++){
            pow = pow * n;
        }
        return pow;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Enter the power: ");
        int p = sc.nextInt();

        System.out.println(power(n,p));
    }
}
