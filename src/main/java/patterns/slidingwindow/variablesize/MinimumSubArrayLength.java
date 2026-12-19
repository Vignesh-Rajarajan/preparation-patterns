package patterns.slidingwindow.variablesize;

/**
 * Problem: Smallest length of a contiguous subarray with sum >= target (0 if none).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, set sum = 0.
 *  - Extend j from i adding nums[j] to sum.
 *  - When sum >= target update result with j - i + 1 and stop extending.
 *  - Return 0 if no subarray reaches the target.
 * Time: O(n^2), Space: O(1)
 * Why not enough: Quadratic; positive numbers let two pointers shrink from the left.
 *
 * Approach 2: Sliding Window (variable size)
 * Algorithm:
 *  - Add nums[left] to sum while left (window end) moves forward.
 *  - While sum >= target, result = Math.min(result, left - right + 1).
 *  - Subtract nums[right] from sum and right++ to shrink.
 *  - Return 0 if result is still Integer.MAX_VALUE.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Works because all numbers are positive; with negatives use prefix sums plus a monotonic deque.
 *  - Binary search over prefix sums gives an O(n log n) alternative.
 *  - A single element >= target yields length 1; no valid subarray yields 0.
 *  - Return the subarray itself by recording the window start with the best length.
 */
public class MinimumSubArrayLength {

    /**
     * tricky int sliding window
     */
    public static int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int right = 0;
        int sum = 0;
        int result = Integer.MAX_VALUE;
        while (left < nums.length) {
            sum += nums[left];
            while (sum >= target) {
                result = Math.min(result, left - right + 1);
                sum -= nums[right];
                right++;
            }

            left++;
        }

        return result == Integer.MAX_VALUE ? 0 : result;
    }

    public static void main(String[] args) {
        minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3});
    }
}
