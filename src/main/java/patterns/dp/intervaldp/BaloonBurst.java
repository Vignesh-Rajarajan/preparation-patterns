package patterns.dp.intervaldp;

// https://leetcode.com/problems/burst-balloons/
/**
 * Problem: Maximum coins collected by bursting all balloons, where bursting k gives nums[k-1] * nums[k] * nums[k+1].
 * https://leetcode.com/problems/burst-balloons/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each balloon k in the current range as the FIRST to burst.
 *  - Compute nums[k-1] * nums[k] * nums[k+1] and recurse on the remaining array.
 *  - Take the maximum over all choices.
 * Time: O(n!), Space: O(n)
 * Why not enough: after bursting the first balloon the neighbours change, so subproblems cannot be described by ranges; choosing the LAST balloon fixes that.
 *
 * Method: maxCoins()   (Memoization)
 * Algorithm:
 *  - Pad nums with 1 on both ends; cache[i][j] = max coins from bursting all balloons in i..j.
 *  - Base: i > j returns 0.
 *  - Transition: choose k as the LAST balloon burst: nums[i-1] * nums[k] * nums[j+1] + rec(i, k-1) + rec(k+1, j); take the max.
 *  - Answer: recursionHelper(newNums, 1, n).
 * Time: O(n^3), Space: O(n^2)
 *
 * Method: maxCoinsTabulation()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = max coins for balloons i..j (padded array nums).
 *  - Base: dp[i][j] = 0 for empty ranges.
 *  - Transition: iterate i from n down to 1, j from i to n, k in i..j: dp[i][k-1] + dp[k+1][j] + nums[k] * nums[i-1] * nums[j+1].
 *  - Answer: dp[1][n].
 * Time: O(n^3), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Key insight: pick the last balloon to burst in a range, so the left and right parts are independent.
 *  - Pad nums with 1 on both ends; remove zeros if allowed.
 *  - Follow-up: print the bursting order using stored split points.
 *  - Overflow: values up to 100 with n up to 300 fit in int, but larger inputs require long.
 */
public class BaloonBurst {
    public int maxCoins(int[] nums) {
        int len = nums.length + 2;
        int[] newNums = new int[len];
        newNums[0] = 1;
        for (int i = 1; i < len - 1; i++) {
            newNums[i] = nums[i - 1];
        }
        newNums[len - 1] = 1;
        Integer[][] cache = new Integer[len][len];
        return recursionHelper(newNums, 1, nums.length, cache);
    }

    public int recursionHelper(int[] nums, int i, int j, Integer[][] cache) {
        if (i > j) {
            return 0;
        }

        if (cache[i][j] != null) {
            return cache[i][j];
        }

        int result = 0;
        for (int k = i; k <= j; k++) {
            int computation = nums[i - 1] * nums[k] * nums[j + 1] +
                    recursionHelper(nums, i, k - 1, cache) +
                    recursionHelper(nums, k + 1, j, cache);

            result = Math.max(result, computation);

        }

        return cache[i][j] = result;
    }

    public int maxCoinsTabulation(int[] num) {
        int n = num.length;
        int[] nums = new int[n + 2];
        System.arraycopy(num, 0, nums, 1, n);
        nums[0] = 1;
        nums[n + 1] = 1;
        int[][] dp = new int[n + 2][n + 2];
        for (int i = n; i >= 1; i--) {
            for (int j = i; j <= n; j++) {
                int cost = Integer.MIN_VALUE;
                for (int k = i; k <= j; k++) {
                    int prev = nums[i - 1], next = nums[j + 1];
                    cost = Math.max(
                            cost, dp[i][k - 1] +
                                    dp[k + 1][j] + (nums[k] * prev * next));
                }
                dp[i][j] = cost;
            }
        }
        return dp[1][n];
    }
}
