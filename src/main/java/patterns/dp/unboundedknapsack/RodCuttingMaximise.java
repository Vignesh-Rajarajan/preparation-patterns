package patterns.dp.unboundedknapsack;

// https://www.naukri.com/code360/problems/rod-cutting-problem
/**
 * https://www.naukri.com/code360/problems/rod-cutting-problem
 *
 * Problem: Cut a rod of length n into pieces (piece length idx + 1 sells for price[idx]) to maximise total price.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse on the remaining rod length.
 *  - Try every first cut length k from 1 to len: price[k-1] + solve(len - k).
 *  - Return the maximum; length 0 -> 0.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; 2^(n-1) ways to cut, but only n lengths.
 *
 * Approach 2: Memoization (cutRod / recursionUtil)
 * Algorithm:
 *  - State: cache[idx][totalLen] = max price using piece lengths 1..idx+1 for a rod of totalLen.
 *  - Base case: totalLen <= 0 or idx < 0 -> 0.
 *  - Transition: without = rec(idx-1, totalLen); with = price[idx] + rec(idx, totalLen - rodLen) if rodLen = idx + 1 <= totalLen.
 *  - Answer = max(with, without) from (price.length-1, n).
 * Time: O(n * n), Space: O(n * n)
 *
 * Approach 3: Tabulation (cutRodTabulation)
 * Algorithm:
 *  - State: dp[i][target] = max price using piece lengths 1..i+1 for rod length target.
 *  - Base case: dp[0][j] = j * price[0].
 *  - Transition: dp[i][target] = max(dp[i-1][target], price[i] + dp[i][target - rodLen]) if rodLen = i + 1 <= target.
 *  - Answer = dp[price.length-1][n].
 * Time: O(n * n), Space: O(n * n)
 *
 * Follow-ups / Watch out:
 *  - Reconstruct the cut lengths by tracking the best first cut per length.
 *  - If there is a cut cost, subtract it per cut.
 *  - A 1D dp over lengths gives O(n) space (same as unbounded knapsack).
 *  - price array can be shorter than n; handle the idx bounds.
 */
public class RodCuttingMaximise {
    public static int cutRod(int price[], int n) {
        Integer[][] cache = new Integer[price.length][n + 1];
        return recursionUtil(price, price.length - 1, n, cache);
    }

    static int recursionUtil(int[] price, int idx, int totalLen, Integer[][] cache) {
        if (totalLen <= 0) {
            return 0;
        }
        if (idx < 0) {
            return 0;
        }
        if (cache[idx][totalLen] != null) {
            return cache[idx][totalLen];
        }
        int without = recursionUtil(price, idx - 1, totalLen, cache);
        int with = Integer.MIN_VALUE;
        int rodLen = idx + 1;
        if (rodLen <= totalLen) {
            with = price[idx] + recursionUtil(price, idx, totalLen - rodLen, cache);
        }

        return cache[idx][totalLen] = Math.max(with, without);
    }

    public static int cutRodTabulation(int price[], int n) {
        int[][] dp = new int[price.length][n + 1];

        // What's the maximum value we can get for a rod of length j when we can only use rods of length 1
        // price[0] is the price of a rod of length 1
        // price[0] = 2 (meaning a rod of length 1 costs 2 units)
        // n = 4 (we want to cut a rod of length 4)
        // dp[0][0] = 0 * 2 = 0 (for length 0, no rods used)
        // dp[0][1] = 1 * 2 = 2 (for length 1, one rod of length 1)
        // dp[0][2] = 2 * 2 = 4 (for length 2, two rods of length 1)
        // dp[0][3] = 3 * 2 = 6 (for length 3, three rods of length 1)
        // dp[0][4] = 4 * 2 = 8 (for length 4, four rods of length 1)
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j * price[0];
        }

        for (int i = 1; i < price.length; i++) {
            for (int target = 0; target <= n; target++) {
                int without = dp[i - 1][target];
                int with = Integer.MIN_VALUE;
                int rodLen = i + 1;
                if (rodLen <= target) {
                    with = price[i] + dp[i][target - rodLen];
                }

                dp[i][target] = Math.max(with, without);
            }
        }

        return dp[price.length - 1][n];

    }
}
