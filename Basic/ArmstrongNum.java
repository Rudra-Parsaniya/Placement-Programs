import java.util.Scanner;

// 153
// 1^3 + 5^3 + 3^3 
//  1  + 125 +  27  
// 153
public class ArmstrongNum {

    public static boolean isArmstrong(int n){
        int org = n;
        int sum = 0;

        while(n>0){
            int i = n%10;
            sum = sum + i*i*i;
            n = n/10;
        }
        return sum == org;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if(isArmstrong(n)){
            System.out.println(n + " is an Armstrong number.");
        } else {
            System.out.println(n + " is not an Armstrong number.");
        }
    }
}
