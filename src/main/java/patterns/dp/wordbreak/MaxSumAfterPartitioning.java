package patterns.dp.wordbreak;

/**
 * Problem: Partition arr into contiguous subarrays of length at most k, each replaced by its maximum; maximise the total sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse on the start index idx.
 *  - Try every partition length from 1 to k, tracking the maximum element in it.
 *  - Value = max * len + recursion on the rest.
 *  - Return the best total.
 * Time: O(k^n), Space: O(n) recursion stack
 * Why not enough: exponential; suffix results repeat.
 *
 * Approach 2: Memoization (maxSumAfterPartitioning / recursionHelper)
 * Algorithm:
 *  - State: cache[idx] = best sum for the suffix arr[idx..].
 *  - Base case: idx >= arr.length -> 0.
 *  - Extend the partition from idx to i < min(n, idx + k), tracking len and the running max.
 *  - maxSum = max(maxSum, max * len + recursionHelper(i + 1)); answer = recursionHelper(0).
 * Time: O(n * k), Space: O(n)
 *
 * Approach 3: Tabulation (maxSumAfterPartitioningTabulation)
 * Algorithm:
 *  - State: dp[idx] = best sum for arr[idx..]; base case dp[n] = 0.
 *  - Loop idx from n-1 down to 0; extend i up to min(n, idx + k) with len and running max.
 *  - dp[idx] = max over i of max * len + dp[i + 1].
 *  - Answer = dp[0].
 * Time: O(n * k), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Return the partition boundaries by remembering the best length per index.
 *  - k > n is allowed; limit len with min(n, idx + k).
 *  - Bottom-up can keep only the last k values (O(k) space).
 *  - The partition length limit is the only difference from the unrestricted version.
 */
public class MaxSumAfterPartitioning {

    public int maxSumAfterPartitioning(int[] arr, int k) {
        Integer[] cache = new Integer[arr.length + 1];
        return recursionHelper(arr, 0, k, cache);
    }

    int recursionHelper(int[] arr, int idx, int k, Integer[] cache) {
        if (idx >= arr.length) {
            return 0;
        }
        if (cache[idx] != null) {
            return cache[idx];
        }
        int len = 0;
        int max = Integer.MIN_VALUE;
        int maxSum = Integer.MIN_VALUE;
        for (int i = idx; i < Math.min(arr.length, idx + k); i++) {
            len++;
            max = Math.max(arr[i], max);
            maxSum = Math.max(maxSum, max * len + recursionHelper(arr, i + 1, k, cache));
        }

        return cache[idx] = maxSum;
    }

    public int maxSumAfterPartitioningTabulation(int[] arr, int k) {
        int[] dp = new int[arr.length + 1];

        for (int idx = arr.length - 1; idx >= 0; idx--) {
            int len = 0;
            int max = Integer.MIN_VALUE;
            int maxSum = Integer.MIN_VALUE;
            for (int i = idx; i < Math.min(arr.length, idx + k); i++) {
                len++;
                max = Math.max(arr[i], max);
                maxSum = Math.max(maxSum, max * len + dp[i+1]);
            }
            dp[idx]=maxSum;
        }

        return dp[0];
    }
}
