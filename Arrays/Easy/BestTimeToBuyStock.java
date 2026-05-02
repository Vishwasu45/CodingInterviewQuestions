package Arrays.Easy;

/**
 * Problem: Best Time to Buy and Sell Stock - LeetCode 121
 * 
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * Find the maximum profit you can achieve. You may complete as many transactions as you like
 * (buy one and sell one share of the stock multiple times), but you must sell before you buy again.
 *
 * Constraint: You cannot hold multiple shares at once.
 *
 * Example 1:
 * Input: prices = [7, 1, 5, 3, 6, 4]
 * Output: 5
 * Explanation: Buy at 1, sell at 6. Profit = 6 - 1 = 5
 *
 * Example 2:
 * Input: prices = [7, 6, 4, 3, 1]
 * Output: 0
 * Explanation: No profit possible, prices keep decreasing
 *
 * Example 3:
 * Input: prices = [2, 4, 1, 7, 5, 11]
 * Output: 10
 * Explanation: Buy at 1, sell at 11. Profit = 10
 *
 * Constraints:
 * - 1 <= prices.length <= 10^5
 * - 0 <= prices[i] <= 10^4
 * - Single transaction only (buy once, sell once)
 *
 * @author Interview Prep
 */
public class BestTimeToBuyStock {

    /**
     * Approach 1: Single Pass with Min Tracking (Optimal for Part 1)
     * - Keep track of minimum price seen so far
     * - For each price, calculate profit if we sell at that price
     * - Track maximum profit
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2)
            return 0;

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }

    /**
     * Approach 2: Multiple Transactions (LeetCode 122)
     * - Buy and sell multiple times
     * - Each time price goes up, capture the profit
     * - Like collecting all upward differences
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int maxProfitMultiple(int[] prices) {
        if (prices == null || prices.length < 2)
            return 0;

        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    /**
     * Approach 3: DP - Track Best Buy Price
     * - Dynamic programming approach
     * - dp[i] = max profit at day i
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int maxProfitDP(int[] prices) {
        if (prices == null || prices.length < 2)
            return 0;

        int[] dp = new int[prices.length];
        int minPrice = prices[0];

        for (int i = 1; i < prices.length; i++) {
            dp[i] = Math.max(dp[i - 1], prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
        }

        return dp[prices.length - 1];
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        BestTimeToBuyStock sol = new BestTimeToBuyStock();

        // Test Case 1: Standard example with profit
        System.out.println("Test 1 - [7,1,5,3,6,4]: " +
                sol.maxProfit(new int[] { 7, 1, 5, 3, 6, 4 }));
        // Expected: 5 (buy at 1, sell at 6)

        // Test Case 2: Descending prices (no profit)
        System.out.println("Test 2 - [7,6,4,3,1]: " +
                sol.maxProfit(new int[] { 7, 6, 4, 3, 1 }));
        // Expected: 0

        // Test Case 3: Single peak
        System.out.println("Test 3 - [2,4,1,7,5,11]: " +
                sol.maxProfit(new int[] { 2, 4, 1, 7, 5, 11 }));
        // Expected: 10 (buy at 1, sell at 11)

        // Test Case 4: Multiple transactions
        System.out.println("Test 4 - [7,1,5,3,6,4] multiple: " +
                sol.maxProfitMultiple(new int[] { 7, 1, 5, 3, 6, 4 }));
        // Expected: 7 (buy 1 sell 5, buy 3 sell 6)

        // Test Case 5: Only two prices
        System.out.println("Test 5 - [2,4]: " +
                sol.maxProfit(new int[] { 2, 4 }));
        // Expected: 2

        // Test Case 6: All increasing
        System.out.println("Test 6 - [1,2,3,4,5]: " +
                sol.maxProfit(new int[] { 1, 2, 3, 4, 5 }));
        // Expected: 4 (buy at 1, sell at 5)

        // Test Case 7: All decreasing
        System.out.println("Test 7 - [5,4,3,2,1]: " +
                sol.maxProfit(new int[] { 5, 4, 3, 2, 1 }));
        // Expected: 0

        // Test Case 8: Single element
        System.out.println("Test 8 - [5]: " +
                sol.maxProfit(new int[] { 5 }));
        // Expected: 0

        // Test Case 9: DP approach
        System.out.println("Test 9 - DP [7,1,5,3,6,4]: " +
                sol.maxProfitDP(new int[] { 7, 1, 5, 3, 6, 4 }));
        // Expected: 5

        // Test Case 10: Multiple peaks multiple transactions
        System.out.println("Test 10 - [3,2,6,5,0,3]: " +
                sol.maxProfitMultiple(new int[] { 3, 2, 6, 5, 0, 3 }));
        // Expected: 7 (buy 2 sell 6, buy 0 sell 3)

        // Test Case 11: Verify approaches match
        int[] test = { 7, 1, 5, 3, 6, 4 };
        int r1 = sol.maxProfit(test);
        int r2 = sol.maxProfitDP(test);
        System.out.println("Test 11 - Approach match: " +
                (r1 == r2 ? "PASS (" + r1 + ")" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Long ascending
        System.out.println("Test 12 - [1,2,3,4,5,6,7,8,9,10]: " +
                sol.maxProfit(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }));
        // Expected: 9

        // Test Case 13: Valley and peak
        System.out.println("Test 13 - [3,1,4,1,5,9,2,6]: " +
                sol.maxProfit(new int[] { 3, 1, 4, 1, 5, 9, 2, 6 }));
        // Expected: 8 (buy at 1, sell at 9)

        // Test Case 14: Multiple valleys
        System.out.println("Test 14 - [5,1,2,1,3]: " +
                sol.maxProfit(new int[] { 5, 1, 2, 1, 3 }));
        // Expected: 2 (buy at 1, sell at 3)

        // Test Case 15: Large array
        int[] large = new int[100];
        for (int i = 0; i < 100; i++) {
            large[i] = i % 10;
        }
        System.out.println("Test 15 - Large array: " +
                (sol.maxProfit(large) == 9 ? "PASS (9)" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Key insight: track minimum price, not minimum index
 * 2. Single transaction: only need one min and one max
 * 3. Multiple transactions: sum all positive differences
 * 4. Can extend to "at most k transactions" (Hard)
 * 5. Always check array length constraints
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if you can make multiple transactions? (LeetCode 122)
 * 2. What if you can make at most k transactions? (LeetCode 123/188)
 * 3. What if there's a transaction fee? (LeetCode 714)
 * 4. What if you must hold for at least 1 day? (LeetCode 309 with cooldown)
 * 5. Find all possible profit values
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Min Track | O(n) | O(1) | Optimal, simple |
 * | DP | O(n) | O(n) | Extensible |
 * | Sorting | O(nlogn) | O(1) | Not applicable |
 *
 * KEY INSIGHTS:
 * - Only need to track best minimum so far
 * - Each element processed exactly once
 * - No need to look ahead
 * - Multiple transactions = sum of positive slopes
 *
 * RELATED PROBLEMS:
 * - LeetCode 122: Best Time to Buy and Sell Stock II
 * - LeetCode 123: Best Time to Buy and Sell Stock III
 * - LeetCode 188: Best Time to Buy and Sell Stock IV
 * - LeetCode 309: Best Time to Buy and Sell Stock with Cooldown
 * - LeetCode 714: Best Time to Buy and Sell Stock with Transaction Fee
 */
