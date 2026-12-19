package patterns.dp.stocks;

/**
 * Problem: Maximum profit with unlimited transactions, but a one-day cooldown after each sale.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over days with a holding flag.
 *  - Not holding: buy or skip. Holding: sell (then jump to idx + 2 for the cooldown) or skip.
 *  - Return the best profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; 3-state machine gives O(n).
 *
 * Approach 2: State-machine Tabulation (maxProfit)
 * Algorithm:
 *  - State: buy[i] = best profit holding a stock, sold[i] = just sold on day i, rest[i] = idle without stock.
 *  - Base case: buy[0] = -prices[0], sold[0] = rest[0] = 0.
 *  - Transition: buy[i] = max(buy[i-1], rest[i-1] - prices[i]); sold[i] = buy[i-1] + prices[i]; rest[i] = max(rest[i-1], sold[i-1]).
 *  - Answer = max(sold[n-1], rest[n-1]).
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Two-state Tabulation (maxProfitExtraSpace)
 * Algorithm:
 *  - State: dp[i][0] = best profit not holding on day i; dp[i][1] = holding.
 *  - Base cases: dp[0][*] and dp[1][*] set explicitly.
 *  - Transition: dp[i][0] = max(dp[i-1][0], dp[i-1][1] + prices[i]); dp[i][1] = max(dp[i-1][1], dp[i-2][0] - prices[i]) (cooldown).
 *  - Answer = dp[n-1][0].
 * Time: O(n), Space: O(n)
 *
 * Approach 4: Memoization (maxProfitRecursive / recursionHelper)
 * Algorithm:
 *  - State: dp[idx][canSell] = best profit from day idx; canSell = 1 means holding.
 *  - Base case: idx >= prices.length -> 0.
 *  - Not holding: max(-prices[idx] + rec(idx+1, 1), rec(idx+1, 0)); holding: max(prices[idx] + rec(idx+2, 0), rec(idx+1, 1)) (skip a day for cooldown).
 *  - Answer = recursionHelper(prices, 0, 0, dp).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The cooldown is the one-day delay after a sale (idx + 2 in recursion, i-2 in the table).
 *  - Space optimise to three variables (hold, sold, rest).
 *  - Be careful with small n (n < 2) where dp[1] initialisation does not exist.
 *  - Generalise: k-day cooldown uses idx + k + 1; combine with a fee by subtracting it on sale.
 */
public class StockBuySellWithCoolDown {

    public int maxProfit(int[] prices) {

        if (prices == null || prices.length == 0)
            return 0;

        int n = prices.length;
        int[] buy = new int[n];
        int[] sold = new int[n];
        int[] rest = new int[n];

        // Initial conditions
        buy[0] = -prices[0]; // Buying the stock on the first day
        sold[0] = 0; // No profit as we haven't sold anything yet
        rest[0] = 0; // No profit as we haven't done anything

        for (int i = 1; i < n; i++) {
            buy[i] = Math.max(buy[i - 1], rest[i - 1] - prices[i]);
            sold[i] = buy[i - 1] + prices[i];
            rest[i] = Math.max(rest[i - 1], sold[i - 1]);
        }

        return Math.max(sold[n - 1], rest[n - 1]);
    }

    public int maxProfitExtraSpace(int[] prices) {
        int n = prices.length;
        if (n < 2) return 0;

        int[][] dp = new int[n][2];

        // Base cases
        dp[0][0] = 0;
        dp[0][1] = -prices[0];
        dp[1][0] = Math.max(dp[0][0], dp[0][1] + prices[1]);
        dp[1][1] = Math.max(dp[0][1], dp[0][0] - prices[1]);

        for (int i = 2; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);
            // (buy) state now considers the previous two days' state (dp[i - 2][0])
            // instead of just the previous day.
            // This is to account for the cool-down period,
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 2][0] - prices[i]);
        }

        return dp[n - 1][0];
    }

    public int maxProfitRecursive(int[] prices) {
        Integer[][] dp = new Integer[prices.length][2];
        return recursionHelper(prices, 0, 0, dp);
    }

    public int recursionHelper(int[] prices, int idx, int canSell, Integer[][] dp) {
        if (idx >= prices.length) return 0;
        if (dp[idx][canSell] != null) return dp[idx][canSell];
        if (canSell == 0) {
            int buy = -prices[idx] + recursionHelper(prices, idx + 1, 1, dp);
            int notBuy = recursionHelper(prices, idx + 1, 0, dp);
            return dp[idx][canSell] = Math.max(buy, notBuy);
        } else {
            int sell = prices[idx] + recursionHelper(prices, idx + 2, 0, dp);
            int notSell = recursionHelper(prices, idx + 1, 1, dp);
            return dp[idx][canSell] = Math.max(sell, notSell);
        }
    }
}
