package patterns.arraymatrix.prefixsum;

/**
 * https://leetcode.com/problems/range-sum-query-immutable/
 *
 * First calculate prefix sums array for the given array nums.
 * Now, your task is to find sum of elements from left to right.
 * If left == 0, means we need to directly return sum at the index pref[right].
 * Otherwise, just return the difference of sums at pref[right] - pref[left - 1].
 *
 * Example:
 * ar = [-2, 0, 3, -5, 2, -1]
 * range = [0, 2], [2, 5]
 *
 * Prefix Sums Array = [-2,-2,1,-4,-2,-3]
 *
 * Output:
 * For query 1, left == 0, return prefix sum at index right. Print pref[2] = 1
 * For query 2, left != 0, return pref[right] - pref[left - 1]. Print pref[5] - pref[1] = -1
 */
/**
 * Problem: Answer many immutable range-sum queries over an array.
 * https://leetcode.com/problems/range-sum-query-immutable/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store nums as is.
 *  - For each sumRange(i, j) query, iterate k from i to j.
 *  - Add nums[k] to a running total and return it.
 * Time: O(n) per query, Space: O(1)
 * Why not enough: with many queries the repeated scans add up; one prefix pass makes each query O(1).
 *
 * Approach 2: Prefix Sum
 * Algorithm:
 *  - In NumArray(), build dp[i] = dp[i-1] + nums[i] (running prefix sums).
 *  - In sumRange(i, j), if i == 0 return dp[j].
 *  - Otherwise return dp[j] - dp[i - 1].
 * Time: O(n) build, O(1) per query, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - If the array is mutable (point updates), switch to a Fenwick tree or segment tree: O(log n) update and query.
 *  - A leading 0 sentinel (size n + 1) removes the i == 0 special case.
 *  - Empty input leaves dp null here, so sumRange would throw. Fixed: the former void NumArray method is now a real constructor, so dp is actually built.
 *  - Large sums can overflow int; use long if values are big.
 */
public class RangeSum {
    int[] dp;

    public RangeSum(int[] nums) {
        if (nums.length == 0) return;
        dp = new int[nums.length];
        dp[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            dp[i] = dp[i - 1] + nums[i];
        }
    }

    public int sumRange(int i, int j) {
        if (i == 0) return dp[j];
        return dp[j] - dp[i - 1];
    }
}