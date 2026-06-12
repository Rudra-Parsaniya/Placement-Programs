// WAP to calculate total chocolates with wrapper offer

import java.util.Scanner;

public class ChocolateProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total money (n): ");
        int n = sc.nextInt();

        System.out.print("Enter price of one chocolate (m): ");
        int m = sc.nextInt();

        System.out.print("Enter wrapper exchange number (k): ");
        int k = sc.nextInt();

        // Initial chocolates
        int chocolates = n / m;

        // Wrappers count
        int wrappers = chocolates;

        // Exchange wrappers for chocolates
        while (wrappers >= k) {

            int extraChocolates = wrappers / k;

            chocolates = chocolates + extraChocolates;

            wrappers = extraChocolates + (wrappers % k);
        }

        System.out.println("Total chocolates you can eat = " + chocolates);
    }
}