// 9. WAP to find power a^b without using power and multiplication operator

import java.util.Scanner;

public class PowerWithoutMul {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (a): ");
        int a = sc.nextInt();

        System.out.print("Enter power (b): ");
        int b = sc.nextInt();

        int result = 1;

        // Calculate power using repeated addition
        for (int i = 1; i <= b; i++) {

            int temp = 0;

            // Multiply result * a using addition
            for (int j = 1; j <= a; j++) {
                temp = temp + result;
            }

            result = temp;
        }

        System.out.println("Answer = " + result);
    }
}