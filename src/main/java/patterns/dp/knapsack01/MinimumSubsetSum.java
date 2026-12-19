package patterns.dp.knapsack01;

/**
 * Given a set of positive numbers, partition the set into two subsets with minimum difference between their subset sums.
 * Input: {1, 2, 3, 9}
 * Output: 3
 * Explanation: We can partition the given set into two subsets where minimum absolute difference
 * between the sum of numbers is '3'. Following are the two subsets: {1, 2, 3} & {9}.
 * <p>
 * Input: {1, 3, 100, 4}
 * Output: 92
 * Explanation: We can partition the given set into two subsets where minimum absolute difference
 * between the sum of numbers is '92'. Here are the two subsets: {1, 3, 4} & {100}.
 */
/**
 * Problem: Partition arr into two subsets so that the absolute difference of their sums is minimum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over the elements keeping the sum assigned to subset 1.
 *  - For each element choose: add it to subset 1 or leave it for subset 2.
 *  - At the end the difference is |totalSum - 2 * sum1|.
 *  - Answer = the minimum difference over all choices.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; reachable subset sums can be tabulated once.
 *
 * Approach 2: Tabulation (minSubsetSumDifference)
 * Algorithm:
 *  - Compute totSum; state dp[ind][target] = true if a subset of arr[0..ind] sums to target.
 *  - Base case: dp[0][i] = (i == arr[0]).
 *  - Transition: dp[ind][target] = notTaken (dp[ind-1][target]) || taken (dp[ind-1][target - arr[ind]] if arr[ind] <= target).
 *  - Scan last row: for each reachable i, diff = |i - (totSum - i)|.
 *  - Answer = minimum diff.
 * Time: O(n * totSum), Space: O(n * totSum)
 *
 * Follow-ups / Watch out:
 *  - Only sums up to totSum / 2 need to be scanned; the code scans the full last row, which is correct but redundant.
 *  - Print the two subsets: backtrack through dp from the best reachable sum.
 *  - Works only for non-negative numbers; negatives break the table indexing.
 *  - For huge sums but small n, meet-in-the-middle (2^(n/2)) is the alternative.
 */
public class MinimumSubsetSum {

    int minSubsetSumDifference(int[] arr, int n) {
        int totSum = 0;
        // Calculate the total sum of the array elements
        for (int i = 0; i < n; i++) {
            totSum += arr[i];
        }

        // Create a DP table to store subset sum information
        boolean[][] dp = new boolean[n][totSum + 1];

        // Initialize the DP table for the first row
        for (int i = 0; i <= totSum; i++) {
            dp[0][i] = (i == arr[0]);
        }

        // Fill in the DP table using bottom-up dynamic programming
        for (int ind = 1; ind < n; ind++) {
            for (int target = 0; target <= totSum; target++) {
                // Calculate if the current element is not taken
                boolean notTaken = dp[ind - 1][target];

                // Calculate if the current element is taken
                boolean taken = false;
                if (arr[ind] <= target) {
                    taken = dp[ind - 1][target - arr[ind]];
                }

                // Update the DP table for the current element and target sum
                dp[ind][target] = notTaken || taken;
            }
        }

        int mini = Integer.MAX_VALUE;

        // Find the minimum absolute difference between two subsets
        for (int i = 0; i <= totSum; i++) {
            if (dp[n - 1][i]) {
                int diff = Math.abs(i - (totSum - i));
                mini = Math.min(mini, diff);
            }
        }
        return mini;
    }
}
