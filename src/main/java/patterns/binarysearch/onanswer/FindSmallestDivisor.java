package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
 */
/**
 * https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
 * Problem: Find the smallest divisor such that the sum of ceil(num / divisor) is <= threshold.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each divisor d from 1 to max(nums).
 *  - Compute the sum of ceil(num / d) over all nums.
 *  - Return the first d where the sum is <= threshold.
 * Time: O(n * max), Space: O(1)
 * Why not enough: max(nums) can be 10^6, and the sum decreases monotonically with d, so binary search works.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set left = 1 and right = max(nums).
 *  - For mid, isFeasible() adds ceil(num / mid) for each num into total.
 *  - If total <= threshold, set right = mid; otherwise left = mid + 1.
 *  - Return left, the smallest feasible divisor.
 * Time: O(n log(max)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Use integer ceiling (num + d - 1) / d instead of Math.ceil with doubles to avoid precision issues.
 *  - threshold >= nums.length is guaranteed; otherwise no divisor works.
 *  - Sum can exceed int range for large inputs; use long.
 */
public class FindSmallestDivisor {
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1;
        int right = Arrays.stream(nums).max().orElse(0);

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isFeasible(nums, mid, threshold)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public boolean isFeasible(int[] nums, int mid, int threshold) {
        int total = 0;
        for (int num : nums) {
            total += (int) Math.ceil((double) num / mid);
        }
        return total <= threshold;
    }
}
