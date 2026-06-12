//package AskedInPlacement;

import java.util.Arrays;
import java.util.Scanner;

public class CoinProblem_9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amount: ");
        int amount = sc.nextInt();

        System.out.print("Enter Number of Coins: ");
        int n = sc.nextInt();

        int[] coins = new int[n];

        System.out.println("Enter Coin Denominations:");

        for(int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        // Sort denominations
        Arrays.sort(coins);

        int count = 0;

        System.out.print("Coins Used: ");

        // Start from largest denomination
        for(int i = n - 1; i >= 0; i--) {

            while(amount >= coins[i]) {

                amount -= coins[i];
                count++;

                System.out.print(coins[i] + " ");
            }
        }

        System.out.println();
        System.out.println("Minimum Coins = " + count);

        sc.close();
    }
}
