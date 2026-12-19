package patterns.dp.knapsack01;

import java.util.Arrays;

// https://leetcode.com/problems/target-sum/description/
// tricky tabulation edge case: if first element is 0, we have two ways to make sum 0
/**
 * Problem: Count the ways to split arr into two subsets (equivalently assign +/-) whose difference equals the given difference.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each element decide: put it in subset 1 (sign +) or subset 2 (sign -).
 *  - Recurse over index while carrying the running difference (or the remaining target).
 *  - At index == n count 1 if the difference equals the required value, else 0.
 *  - Sum the counts of both choices.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: the same (index, target) pair is recomputed many times; DP stores each once.
 *
 * Approach 2: Memoization (findTargetSumWays / solve)
 * Algorithm:
 *  - Reduce to counting subsets with sum target = (sum - difference) / 2; return 0 if sum - difference < 0 or is odd.
 *  - State: dp[index][target] = number of subsets of arr[0..index] that sum to target.
 *  - Transition: notTake = solve(index-1, target); take = solve(index-1, target - arr[index]) if arr[index] <= target.
 *  - Base case: index < 0 -> return 1 if target == 0 else 0.
 *  - Answer = solve(n-1, target), results taken modulo MOD.
 * Time: O(n * target), Space: O(n * target)
 *
 * Approach 3: Tabulation (findTargetSumWaysIterative)
 * Algorithm:
 *  - State: dp[i][j] = number of subsets of arr[0..i] with sum j, with the same target reduction.
 *  - Base case: dp[0][0] = 2 if arr[0] == 0 else 1; dp[i][0] = 1; dp[0][arr[0]] = 1 if arr[0] != 0 and arr[0] <= target.
 *  - Transition: dp[i][j] = dp[i-1][j] (without) + dp[i-1][j - arr[i]] (with, if j >= arr[i]).
 *  - Answer = dp[n-1][target].
 * Time: O(n * target), Space: O(n * target)
 *
 * Follow-ups / Watch out:
 *  - Zeros in the array: each 0 can go to either side, so the count multiplies by 2 per zero; this is the dp[0][0] = 2 base case.
 *  - If sum - difference is negative or odd the answer is 0 (checked up front).
 *  - Space optimisation: a 1D array over target iterated from high to low (or a rolling row) gives O(target) space.
 *  - Counts can be huge: that is why results are taken modulo 1e9+7; intermediate adds use long.
 */
public class CountPartitionsWithGivenDifference {
    public static int findTargetSumWays(int[] arr, int difference) {
        int n = arr.length;
        // subset1 + subset2 = sum(arr)
        // subset1 - subset2 = difference
        // subset1 = sum(arr) - subset2
        // sum(arr) - subset2 - subset2 = difference
        // sum(arr) - 2 * subset2 = difference
        // subset2 = (sum(arr) - difference) / 2
        int sum = Arrays.stream(arr).sum();
        if (sum - difference < 0 || (sum - difference) % 2 == 1) return 0;
        int target = (sum - difference) / 2;
        Integer[][] dp = new Integer[n][target + 1];
        return solve(arr, n - 1, target, dp);
    }

    private static int solve(int[] arr, int index, int target, Integer[][] dp) {
        final int MOD = 1000000007;
        if (index < 0) { // remember this condition tricky
            // Return 1 only if target is 0, meaning we found a valid subset
            return target == 0 ? 1 : 0;
        }

        // If already calculated, return from memo
        if (dp[index][target] != null) {
            return dp[index][target];
        }

        // Don't take current element
        long notTake = solve(arr, index - 1, target, dp);

        // Take current element if it doesn't exceed target
        long take = 0;
        if (arr[index] <= target) {
            take = solve(arr, index - 1, target - arr[index], dp);
        }
        return dp[index][target] = (int) ((take + notTake) % MOD);
    }

    public int findTargetSumWaysIterative(int[] arr, int target) {
        int n = arr.length;
        int sum = Arrays.stream(arr).sum();
        if (sum - target < 0 || (sum - target) % 2 == 1)
            return 0;
        target = (sum - target) / 2;
        int[][] dp = new int[n][target + 1];

        // Handle first element edge case
        dp[0][0] = arr[0] == 0 ? 2 : 1;
        for (int i = 1; i < n; i++) {
            dp[i][0] = 1;
        }
        if (arr[0] != 0 && arr[0] <= target) {
            dp[0][arr[0]] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= target; j++) {
                int without = dp[i - 1][j];
                int with = j - arr[i] >= 0 ? dp[i - 1][j - arr[i]] : 0;

                dp[i][j] = with + without;
            }
        }

        return dp[n - 1][target];
    }
}
