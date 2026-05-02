package Arrays.Hard;

/**
 * Problem: Best Time to Buy and Sell Stock III - LeetCode 123
 * 
 * Maximum profit with at most 2 transactions.
 * 
 * Time: O(n), Space: O(1)
 */
public class BestTimeToBuyStockIII {

    public int maxProfit(int[] prices) {
        int buy1 = Integer.MAX_VALUE, buy2 = Integer.MAX_VALUE;
        int profit1 = 0, profit2 = 0;

        for (int price : prices) {
            buy1 = Math.min(buy1, price);
            profit1 = Math.max(profit1, price - buy1);
            buy2 = Math.min(buy2, price - profit1);
            profit2 = Math.max(profit2, price - buy2);
        }

        return profit2;
    }

    // DP approach for k transactions - LeetCode 188
    public int maxProfitK(int k, int[] prices) {
        if (prices.length == 0)
            return 0;

        if (k >= prices.length / 2) {
            int profit = 0;
            for (int i = 1; i < prices.length; i++) {
                if (prices[i] > prices[i - 1]) {
                    profit += prices[i] - prices[i - 1];
                }
            }
            return profit;
        }

        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        java.util.Arrays.fill(buy, Integer.MIN_VALUE);

        for (int price : prices) {
            for (int i = 1; i <= k; i++) {
                buy[i] = Math.max(buy[i], sell[i - 1] - price);
                sell[i] = Math.max(sell[i], buy[i] + price);
            }
        }

        return sell[k];
    }

    public static void main(String[] args) {
        BestTimeToBuyStockIII sol = new BestTimeToBuyStockIII();
        System.out.println("[3,3,5,0,0,3,1,4]: " + sol.maxProfit(new int[] { 3, 3, 5, 0, 0, 3, 1, 4 })); // 6
        System.out.println("[1,2,3,4,5]: " + sol.maxProfit(new int[] { 1, 2, 3, 4, 5 })); // 4
    }
}
