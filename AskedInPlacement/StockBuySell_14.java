import java.util.*;

public class StockBuySell_14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Days: ");
        int n = sc.nextInt();

        int[] prices = new int[n];

        System.out.println("Enter Prices:");

        for(int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int profit = 0;

        for(int i = 1; i < n; i++) {

            // Profit whenever price increases
            if(prices[i] > prices[i - 1]) {

                profit += prices[i] - prices[i - 1];
            }
        }

        System.out.println("Maximum Profit = " + profit);

        sc.close();
    }
}