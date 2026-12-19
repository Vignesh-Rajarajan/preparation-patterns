package patterns.dp.stocks;

/**
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee
 *
 * Problem: Maximum profit with unlimited transactions where each sale pays a fee.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse from day 0 with a holding flag.
 *  - Not holding: buy (pay the price) or skip.
 *  - Holding: sell (receive price minus fee) or skip.
 *  - Return the best profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; two states per day are enough for O(n).
 *
 * Approach 2: Tabulation (maxProfit)
 * Algorithm:
 *  - State: buy[i] = max profit on day i with last action buy; sell[i] = max profit on day i with last action sell.
 *  - Base case: buy[0] = -prices[0], sell[0] = 0.
 *  - Transition: buy[i] = max(buy[i-1], sell[i-1] - prices[i]); sell[i] = max(sell[i-1], buy[i-1] + prices[i] - fee).
 *  - Answer = sell[days-1].
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Memoization (maxProfitRecursive / recursionHelper)
 * Algorithm:
 *  - State: dp[idx][canSell] = best profit from day idx; canSell = 1 means holding.
 *  - Base case: idx >= prices.length -> 0.
 *  - Not holding: max(-prices[idx] + rec(idx+1, 1), rec(idx+1, 0)); holding: max(prices[idx] + rec(idx+1, 0) - fee, rec(idx+1, 1)).
 *  - Answer = recursionHelper(prices, 0, 0, fee, dp).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The fee is charged once per transaction (here on selling); charging it on both sides must be consistent.
 *  - Space optimise to two variables (cash, hold) for O(1).
 *  - A fee larger than any price rise yields 0.
 *  - Greedy variants exist but are easier to get wrong than the state DP.
 */
public class BuyAndSellWithTransactionFee {

    public int maxProfit(int[] prices, int fee) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        int days = prices.length;
        int[] buy = new int[days]; // the max profit in ith day when the last operation is buy
        int[] sell = new int[days]; // the max profit in ith day when the last operation is sell

        buy[0] = -prices[0];

        for (int i = 1; i < days; i++) {
            buy[i] = Math.max(buy[i - 1], sell[i - 1] - prices[i]);
            sell[i] = Math.max(sell[i - 1], buy[i - 1] + prices[i] - fee);
        }

        return sell[days - 1];
    }

    public int maxProfitRecursive(int[] prices, int fee) {
        Integer[][] dp = new Integer[prices.length + 1][2];
        return recursionHelper(prices, 0, 0, fee, dp);
    }

    public int recursionHelper(int[] prices, int idx, int canSell, int fee, Integer[][] dp) {

        if (idx >= prices.length) return 0;
        if (dp[idx][canSell] != null) return dp[idx][canSell];
        if (canSell == 0) {

            int buy = -prices[idx] + recursionHelper(prices, idx + 1, 1, fee, dp);
            int notBuy = recursionHelper(prices, idx + 1, 0, fee, dp);
            return dp[idx][canSell] = Math.max(buy, notBuy);
        } else {
            int sell = prices[idx] + recursionHelper(prices, idx + 1, 0, fee, dp) - fee;
            int notSell = recursionHelper(prices, idx + 1, 1, fee, dp);
            return dp[idx][canSell] = Math.max(sell, notSell);
        }
    }

}
