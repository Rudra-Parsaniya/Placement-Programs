import java.util.Scanner;

// 5^2 = 25
// 76^2 = 5776
// number whoes sq ends in the exact same digit as the number itself 

public class Automorphic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value:");
        int n = sc.nextInt();

        int temp = n;   // store original number
        int count = 0;

        while(temp != 0){
            count++;
            temp = temp / 10;
        }

        int square = n * n;

        int rem = (int)(square % Math.pow(10, count));

        if(n == rem){
            System.out.println("It is an automorphic number");
        }
        else{
            System.out.println("It is not an automorphic number");
        }
        
    }
    
}
