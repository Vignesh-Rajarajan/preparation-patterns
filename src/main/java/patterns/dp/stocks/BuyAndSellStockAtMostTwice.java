package patterns.dp.stocks;

// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
/**
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 *
 * Problem: Maximum profit with at most two buy-sell transactions.
 *
 * Method: maxProfit()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Choose a split day i.
 *  - Compute the best single transaction in days 0..i and in days i+1..n-1 with nested loops.
 *  - Answer = max over i of the two sums.
 * Time: O(n^2) (or O(n^3) naively), Space: O(1)
 * Why not enough: re-scans each side; prefix/suffix arrays compute them once.
 *
 * Approach 2: Prefix/Suffix profit arrays
 * Algorithm:
 *  - profit1[i] = best profit from days 0..i (scan left to right tracking min price).
 *  - profit2[i] = best profit from days i..n-1 (scan right to left tracking max price).
 *  - Base case: profit1[0] = 0 and profit2[n-1] = 0.
 *  - Answer = max over i of profit1[i] + profit2[i].
 * Time: O(n), Space: O(n)
 *
 * Method: maxProfitRecursive()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over the day with a holding flag and the remaining transactions (2).
 *  - Not holding: buy or skip. Holding: sell (uses one transaction) or skip.
 *  - Return the maximum profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: overlapping (day, flag, txn) states; memoisation caps it at O(n * 2 * 3).
 *
 * Approach 2: Memoization (recursionHelper)
 * Algorithm:
 *  - State: dp[idx][canSell][txn] = best profit from day idx, holding flag canSell, txn transactions left.
 *  - Base case: txn == 0 or idx >= prices.length -> 0.
 *  - If not holding: max(-prices[idx] + rec(idx+1, 1, txn), rec(idx+1, 0, txn)); if holding: max(prices[idx] + rec(idx+1, 0, txn-1), rec(idx+1, 1, txn)).
 *  - Answer = recursionHelper(prices, 0, 0, 2, dp).
 * Time: O(n * 2 * 3), Space: O(n * 2 * 3)
 *
 * Method: maxProfitDP()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Same take/skip recurrence as plain recursion on (day, holding, transactions left).
 *  - Tabulation fills the same states bottom-up.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential without a table.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: dp[i][k][0] = best profit on day i with at most k transactions and no stock held; dp[i][k][1] = while holding.
 *  - Base case: i == 0 or k == 0 -> dp[i][k][0] = 0, dp[i][k][1] = -prices[i].
 *  - Transition: dp[i][k][0] = max(dp[i-1][k][0], dp[i-1][k][1] + prices[i]); dp[i][k][1] = max(dp[i-1][k-1][0] - prices[i], dp[i-1][k][1]).
 *  - Answer = dp[n-1][2][0].
 * Time: O(n * k), Space: O(n * k)
 *
 * Follow-ups / Watch out:
 *  - Generalises to K transactions (see StockBuySellKTransactions) and can be reduced to four O(1) variables (buy1, sell1, buy2, sell2).
 *  - Profit from two transactions must not overlap; selling and buying on the same day is fine.
 *  - Zero profit: if prices only fall, the answer is 0.
 *  - The prefix/suffix method splits at a day; ensure both profit1[0] and profit2[n-1] base values are 0.
 */
class BuyAndSellStockAtMostTwice {

    /**
     * the idea is when we find a profit which is from
     * i to n, we can break it in to i to k, k+1 to n
     * in this manner at each point we can calculate profit from
     * (left min element to current element) and (current element to right max element)
     * the second part of the above eq can be achieved by coming from right to left
     * for input          [3,3,5,0,0,3,1,4]
     * profit from	l->r  [0,0,2,2,2,3,3,4]
     * profit from r->l  [4,4,4,4,4,3,3,0]
     * this simply states that at index 2 if we come from left the profit is 2
     * and we can initiate another transaction to obtain another profit
     */
    public static int maxProfit(int[] prices) {
        int[] profit1 = new int[prices.length];
        int[] profit2 = new int[prices.length];

        int min = prices[0];
        for (int i = 1; i < prices.length; i++) {
            min = Math.min(min, prices[i]);
            profit1[i] = Math.max(profit1[i - 1], prices[i] - min);
        }


        int max = prices[prices.length - 1];

        for (int i = prices.length - 2; i >= 0; i--) {
            max = Math.max(max, prices[i]);
            profit2[i] = Math.max(profit2[i + 1], max - prices[i]);
        }
        //at any pos 'i' profit1[i] denotes profit upto 0 to i
        // at any pos 'i' profit2[i] denotes profit upto i+1 to n
        int result = 0;
        for (int i = 0; i < prices.length; i++) {
            result = Math.max(result, profit2[i] + profit1[i]);
        }
        return result;
    }

    /**
     * Buy sell recursive template
     */
    public int maxProfitRecursive(int[] prices) {
        Integer[][][] dp = new Integer[prices.length + 1][2][3];
        return recursionHelper(prices, 0, 0, 2, dp);
    }

    public int recursionHelper(int[] prices, int idx, int canSell, int txn, Integer[][][] dp) {

        if (txn == 0) return 0;
        if (idx >= prices.length) return 0;
        if (dp[idx][canSell][txn] != null) return dp[idx][canSell][txn];
        if (canSell == 0) {
            int buy = -prices[idx] + recursionHelper(prices, idx + 1, 1, txn, dp);
            int notBuy = recursionHelper(prices, idx + 1, 0, txn, dp);
            return dp[idx][canSell][txn] = Math.max(buy, notBuy);
        } else {
            int sell = prices[idx] + recursionHelper(prices, idx + 1, 0, txn - 1, dp);
            int notSell = recursionHelper(prices, idx + 1, 1, txn, dp);
            return dp[idx][canSell][txn] = Math.max(sell, notSell);
        }
    }

    public int maxProfitDP(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][3][2];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k <= 2; k++) {
                if (i == 0 || k == 0) {
                    dp[i][k][0] = 0;
                    dp[i][k][1] = -prices[i];
                    continue;
                }

                dp[i][k][0] = Math.max(dp[i - 1][k][0], dp[i - 1][k][1] + prices[i]);
                //The intuition behind using dp[i - 1][k-1][0] is that you need to have made k-1 transactions
                // before the current day in order to be able to make the k-th transaction (buy a stock) on the current day.
                // This ensures that you are adhering to the constraint of at most 2 transactions.
                dp[i][k][1] = Math.max(dp[i - 1][k - 1][0] - prices[i], dp[i - 1][k][1]);
            }
        }

        // Return the maximum profit with 2 transactions
        return dp[n - 1][2][0];
    }

}
