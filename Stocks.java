import java.util.*;

public class Stocks {
    public static void main(String[] args) {

        Scanner ob = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = ob.nextInt();

        int[] prices = new int[n];

        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = ob.nextInt();
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < n; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                int profit = prices[i] - minPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
    }
}