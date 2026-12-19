package patterns.dp.knapsack01;

/**
 * Problem: Given item weights wt and values val and capacity W, maximise total value (0/1 knapsack: each item is used at most once).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over items from the last index with the remaining capacity.
 *  - For each item choose: skip it, or take it if wt[i] <= capacity (add val[i], reduce capacity).
 *  - Base case: no items left or no capacity left -> 0.
 *  - Return the maximum of the two choices.
 * Time: O(2^N), Space: O(N) recursion stack
 * Why not enough: the same (item, capacity) pair repeats; a table keeps it at O(N * W).
 *
 * Approach 2: Tabulation (generalKanpscakTabulation)
 * Algorithm:
 *  - State: dp[i][w] = max value using items 0..i with capacity w.
 *  - Base case: dp[0][w] = val[0] if wt[0] <= w.
 *  - Transition: dp[i][w] = max(dp[i-1][w], val[i] + dp[i-1][w - wt[i]]) if wt[i] <= w.
 *  - Answer = dp[N-1][W].
 * Time: O(N * W), Space: O(N * W)
 *
 * Approach 3: Memoization (generalKnapSackRecursion / recursionUtilGeneralKanpsack)
 * Algorithm:
 *  - State: cache[idx][weight] = best value using items 0..idx with remaining capacity weight.
 *  - Base case: idx < 0 or weight <= 0 -> 0.
 *  - Transition: max(val[idx] + solve(idx-1, weight - wt[idx]) if wt[idx] <= weight, solve(idx-1, weight)).
 *  - Answer = recursion at (N-1, W).
 * Time: O(N * W), Space: O(N * W)
 *
 * Approach 4: Space-Optimised DP (findProfitSpaceOptimised)
 * Algorithm:
 *  - Keep a single array profits[c] = best value for capacity c.
 *  - For each item i, iterate j from W down to 0 (backwards so each item is used once).
 *  - profits[j] = max(val[i-1] + profits[j - wt[i-1]] if wt[i-1] <= j, profits[j]).
 *  - Answer = profits[W].
 * Time: O(N * W), Space: O(W)
 *
 * Method: backPackII()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over items with the remaining capacity m, choosing to take or skip each item.
 *  - Taking item i adds V[i] and uses A[i] of the capacity.
 *  - Return the best total value over both choices.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; backPackII's dp table caches (item, capacity).
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: dp[i][j] = best value using the first i items with capacity j (m is the capacity, A weights, V values).
 *  - If A[i-1] > j copy dp[i-1][j]; otherwise max(dp[i-1][j], V[i-1] + dp[i-1][j - A[i-1]]).
 *  - Answer = dp[A.length][m].
 * Time: O(n * m), Space: O(n * m)
 *
 * Follow-ups / Watch out:
 *  - Fixed: the tabulation include step now uses dp[i-1][w - wt[i]] (0/1); in 1D, iterate capacity downwards instead.
 *  - Reconstruct which items were chosen by walking back through the table comparing dp[i][w] with dp[i-1][w].
 *  - Fixed: backPackII now compares A[i-1] with the current capacity j and reads dp[i-1][j - A[i-1]].
 *  - If W is huge but values are small, swap the dimensions (dp over value, minimise weight); fractional knapsack is a greedy problem instead.
 */
class KanpSack {

    public int generalKanpscakTabulation(int N, int W, int[] val, int[] wt) {
        int[][] dp = new int[N][W + 1];
        for (int w = 0; w <= W; w++) {
            if (wt[0] <= w) {
                dp[0][w] = val[0];
            }
        }

        // Fill the dp table
        for (int i = 1; i < N; i++) {
            for (int w = 0; w <= W; w++) {
                // Don't include current item (copy value from previous item)
                dp[i][w] = dp[i - 1][w];

                // Include current item if possible
                if (wt[i] <= w) {
                    dp[i][w] = Math.max(dp[i][w],
                            val[i] + dp[i - 1][w - wt[i]]);
                }
            }
        }

        return dp[N - 1][W];
    }


    public int generalKnapSackRecursion(int N, int W, int[] val, int[] wt) {
        Integer[][] cache = new Integer[N][W + 1];
        return recursionUtilGeneralKanpsack(val, wt, W, N - 1, cache);
    }

    public int recursionUtilGeneralKanpsack(int[] val, int[] wt, int weight, int idx, Integer[][] cache) {
        // Base cases
        if (idx < 0 || weight <= 0) {
            return 0;
        }

        // Check cache
        if (cache[idx][weight] != null) {
            return cache[idx][weight];
        }
        int with = 0;
        if (wt[idx] <= weight) {
            with = val[idx] + recursionUtilGeneralKanpsack(val, wt, weight - wt[idx], idx - 1, cache); // only difference with bounded vs unbouded
        }
        int without = recursionUtilGeneralKanpsack(val, wt, weight, idx - 1, cache);
        return cache[idx][weight] = Math.max(with, without);
    }

    public int findProfitSpaceOptimised(int[] val, int[] wt, int W) {
        int[] profits = new int[W + 1];
        // if we have only one weight we take if it's not more than the capacity
        for (int c = 0; c <= W; c++) {
            if (wt[0] < c) profits[c] = profits[0];
        }

        for (int i = 1; i <= val.length; i++) {
            for (int j = W; j >= 0; j--) {
                int profit1 = 0, profit2 = 0;
                if (wt[i - 1] <= j) {
                    profit1 = val[i - 1] + profits[j - wt[i - 1]];
                }
                profit2 = profits[j];
                profits[j] = Math.max(profit1, profit2);
            }
        }
        return profits[W];
    }

    public int backPackII(int m, int[] A, int[] V) {
        int[][] dp = new int[A.length + 1][m + 1];
        for (int i = 1; i <= A.length; i++) {
            for (int j = 1; j <= m; j++) {
                if (A[i - 1] > j) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    int prevVal = dp[i - 1][j - A[i - 1]];
                    dp[i][j] = Math.max(dp[i - 1][j],
                            V[i - 1] + prevVal);
                }
            }
        }
        return dp[A.length][m];

    }

}