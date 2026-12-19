package patterns.dp.stocks;

// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
/**
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * Problem: Maximum profit with unlimited buy/sell transactions (one share held at a time).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over the day with a flag: can buy or holding.
 *  - If you can buy: buy today or skip. If holding: sell today or skip.
 *  - Return the maximum profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; per-day state (idx, canBuy) repeats.
 *
 * Approach 2: Memoization (maxProfit / helper)
 * Algorithm:
 *  - State: cache[idx][canBuy] = best profit from day idx; canBuy = 1 means not holding a stock.
 *  - Base case: idx >= prices.length -> 0.
 *  - canBuy: max(helper(idx+1, 0) - prices[idx], helper(idx+1, 1)); holding: max(helper(idx+1, 1) + prices[idx], helper(idx+1, 0)).
 *  - Answer = helper(prices, 0, 1, cache).
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Tabulation (maxProfitTabulation)
 * Algorithm:
 *  - State: dp[i][0] = best profit on day i not holding; dp[i][1] = holding.
 *  - Base case: dp[0][0] = 0, dp[0][1] = -prices[0].
 *  - Transition: dp[i][0] = max(dp[i-1][0], dp[i-1][1] + prices[i]); dp[i][1] = max(dp[i-1][1], dp[i-1][0] - prices[i]).
 *  - Answer = max(dp[n-1][0], dp[n-1][1]).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Greedy: sum of every positive day-to-day difference gives the same answer in O(n) time and O(1) space.
 *  - DP space reduces to two rolling variables.
 *  - Reconstruct the actual buy/sell days when asked.
 *  - Constraints on the number of transactions (k) or cooldown/fee change the DP.
 */
public class BuySell2 {

    public int maxProfit(int[] prices) {
        Integer[][] cache = new Integer[prices.length][2];
        return helper(prices, 0, 1, cache); // Added totalProfit parameter
    }

    private int helper(int[] prices, int idx, int canBuy, Integer[][] cache) {
        if (idx >= prices.length) {
            return 0;
        }

        if (cache[idx][canBuy] != null) {
            return cache[idx][canBuy];
        }

        if (canBuy == 1) { // Not holding stock
            // Either buy at current price or skip
            return cache[idx][canBuy] = Math.max(
                    helper(prices, idx + 1, 0, cache) - prices[idx], // buy, you need to subtract the price
                    helper(prices, idx + 1, 1, cache) // skip
            );
        } else { // Holding stock

            return cache[idx][canBuy] = Math.max(
                    helper(prices, idx + 1, 1, cache) + prices[idx], // sell and add price to profit
                    helper(prices, idx + 1, 0, cache) // keep holding
            );
        }
    }

    public int maxProfitTabulation(int[] prices) {
        int[][] dp = new int[prices.length][2];

        // Base case: on day 0
        dp[0][0] = 0;           // Not holding any stock
        dp[0][1] = -prices[0];  // Buy stock on day 0

        for (int i = 1; i < prices.length; i++) {
            // If not holding stock (j=0)
            dp[i][0] = Math.max(
                    dp[i - 1][0],         // Continue not holding
                    dp[i - 1][1] + prices[i]  // Sell stock
            );

            // If holding stock (j=1)
            dp[i][1] = Math.max(
                    dp[i - 1][1],         // Continue holding
                    dp[i - 1][0] - prices[i]  // Buy stock
            );
        }

        return Math.max(dp[prices.length - 1][0], dp[prices.length - 1][1]);
    }
}
