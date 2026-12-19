package patterns.slidingwindow.variablesize;

/**
 * revise
 *
 * https://www.geeksforgeeks.org/longest-subarray-sum-elements-atmost-k/
 * <p>
 * Given an array of integers,
 * our goal is to find the length of largest subarray
 * having sum of its elements atmost ‘k’ where k>0.
 * <p>
 * Examples:
 * <p>
 * Input : arr[] = {1, 2, 1, 0, 1, 1, 0},
 * k = 4
 * Output : 5
 * Explanation:
 * {1, 2, 1} => sum = 4, length = 3
 * {1, 2, 1, 0}, {2, 1, 0, 1} => sum = 4, length = 4
 * {1, 0, 1, 1, 0} =>5 sum = 3, length = 5
 */
// array is non-negative
/**
 * https://www.geeksforgeeks.org/longest-subarray-sum-elements-atmost-k/
 *
 * Problem: Longest subarray (non-negative elements) whose sum is at most target.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, set sum = 0.
 *  - Extend j from i, adding arr[j] to sum.
 *  - Stop as soon as sum > target.
 *  - Otherwise update maxCount with j - i + 1.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Quadratic; with non-negative values the window can be maintained incrementally.
 *
 * Approach 2: Sliding Window (variable size)
 * Algorithm:
 *  - Maintain sum and count (current window length).
 *  - If sum + arr[i] <= target, add arr[i] to sum and count++.
 *  - Else if sum != 0, slide the window: sum = sum - arr[i - count] + arr[i] (length unchanged).
 *  - Track maxCount = Math.max(count, maxCount) each step.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Array must be non-negative: negative numbers break the shrink/extend monotonicity; use prefix sums with a monotonic structure or binary search instead.
 *  - Zeros are fine and extend the window for free.
 *  - If every element is greater than target the answer is 0.
 *  - This version slides the window at constant length once it cannot grow; the length never shrinks, which is enough for the maximum.
 */
class LongestSubArraySumUtmostK {

    public static int utMostSum(int[] arr, int n, int target) {
        int sum = 0;
        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < n; i++) {
            if ((sum + arr[i]) <= target) {
                sum += arr[i];
                count++;
            } else if (sum != 0) {
                sum = sum - arr[i - count] + arr[i];
            }
            maxCount = Math.max(count, maxCount);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 0, 1, 1, 0};
        int n = arr.length;
        int k = 4;

        System.out.print(utMostSum(arr, n, k));
    }
}
