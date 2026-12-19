package patterns.binarysearch.onanswer;

import java.util.Arrays;

// https://leetcode.com/problems/split-array-largest-sum/
//https://takeuforward.org/data-structure/allocate-minimum-number-of-pages/
/**
 * Problem: Split nums into k contiguous parts so the largest part sum is minimized.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every candidate maximum sum from max(nums) up to sum(nums).
 *  - For each candidate, greedily count how many pieces are needed.
 *  - Return the first candidate that needs at most k pieces.
 * Time: O(n * sum), Space: O(1)
 * Why not enough: sum can be huge; feasibility is monotonic so binary search needs O(log(sum)) checks.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set start = max(nums) and end = sum(nums).
 *  - For mid, getPieces() greedily starts a new piece when sum + num > mid.
 *  - If pieces > k, mid is too small so start = mid + 1; otherwise end = mid.
 *  - Return start as the minimized largest sum.
 * Time: O(n log(sum)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - If k is greater than n, splitting is impossible (return -1 for the books version); k = 1 returns the total and k = n returns max element.
 *  - The lower bound must be max(nums), otherwise a single element could not fit in any part.
 *  - Related DP solution O(n^2 * k) is the alternative when the greedy monotonic check is not obvious.
 */
public class AssignBooks {

    private static int getPieces(int[] nums, int mid) {
        int sum = 0; // Current sum of the subarray
        int pieces = 1; // At least one subarray is needed

        for (int num : nums) {
            if (sum + num > mid) { // If adding num to current sum exceeds mid
                sum = num; // Start a new subarray
                pieces++; // Increase the count of subarrays
            } else {
                sum += num; // Continue adding to the current subarray
            }
        }
        return pieces;
    }

    public int splitArray(int[] nums, int k) {
        // Initial boundary values for binary search
        int start = Arrays.stream(nums).max().orElse(0); // The minimum possible largest sum is the max element in the array
        int end = Arrays.stream(nums).sum(); // The maximum possible largest sum is the sum of all elements in the array

        // Binary search for the minimum possible largest sum
        while (start < end) {
            int mid = start + (end - start) / 2; // Middle value between start and end
            int pieces = getPieces(nums, mid);

            // If more subarrays are needed than allowed, increase the lower bound
            if (pieces > k) {
                start = mid + 1; // Increase the lower bound since mid is too small
            } else {
                end = mid; // Decrease the upper bound since mid could be the answer
            }
        }

        // When start == end, we've found the minimum possible largest sum
        return start; // or return end; since start == end
    }
}
