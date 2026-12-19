package patterns.backtracking;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 * <p>
 * Ref: http://www.geeksforgeeks.org/partition-set-k-subsets-equal-sum/
 */
/**
 * https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 * Problem: Decide whether an array can be divided into k non-empty subsets of equal sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Assign each of the n numbers to one of k subsets: k^n possible assignments.
 *  - For every full assignment compute the sum of each subset.
 *  - Return true if all k sums are equal (and every subset is non-empty).
 *  - Otherwise try the next assignment.
 * Time: O(k^n * n), Space: O(n)
 * Why not enough: it ignores symmetry between identical subsets and does not stop when a subset exceeds target.
 *
 * Approach 2: Backtracking with visited[]
 * Algorithm:
 *  - Return false if k > A.length or sum % k != 0; sort A and set target = sum / k.
 *  - dfs(A, sum, st, visited, target, round) returns true when round == 0.
 *  - When sum == target, start a new subset with dfs(..., 0, A.length - 1, ..., round - 1).
 *  - Otherwise, from i = st down to 0, take unvisited A[i] with sum + A[i] <= target, mark visited[i], recurse with i - 1, and unmark on failure.
 * Time: O(k * 2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Check sum % k != 0, k > n, and any element greater than target before searching.
 *  - Zeros and duplicates: duplicates cause repeated work; skip equal values or memoize on the visited bitmask.
 *  - Faster alternative: bitmask DP over used elements, dp[mask] = running sum % target, O(n * 2^n), valid for n <= 16.
 *  - Note this version sorts A in place and the dfs restarts at A.length - 1 for each new subset.
 */
public class CanPartitionKSubSets {
    public boolean canPartitionKSubsets(int[] A, int k) {
        if (k > A.length) return false;
        int sum = 0;
        for (int num : A) sum += num;
        if (sum % k != 0) return false;
        boolean[] visited = new boolean[A.length];
        Arrays.sort(A);
        return dfs(A, 0, A.length - 1, visited, sum / k, k);
    }

    public boolean dfs(int[] A, int sum, int st, boolean[] visited, int target, int round) {
        if (round == 0) return true;

        if (sum == target && dfs(A, 0, A.length - 1, visited, target, round - 1))
            return true;
        for (int i = st; i >= 0; --i) {
            if (!visited[i] && sum + A[i] <= target) {
                visited[i] = true;
                if (dfs(A, sum + A[i], i - 1, visited, target, round))
                    return true;
                visited[i] = false;
            }
        }
        return false;
    }
}
