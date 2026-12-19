package patterns.dp.lis;

import java.util.Arrays;

// https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array
/**
 * https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array
 *
 * Problem: Minimum number of removals to turn nums into a mountain array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every subset of elements to keep (2^n).
 *  - Check whether the kept subsequence is a mountain (strictly up then strictly down, peak not at an end).
 *  - Maximise the kept size.
 *  - Answer = n - maximum kept.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; LIS from the left plus LDS from the right does it in O(n^2).
 *
 * Approach 2: LIS from left + LIS from right (Tabulation)
 * Algorithm:
 *  - State: left[i] = longest increasing subsequence ending at i; right[i] = longest decreasing subsequence starting at i; base case 1.
 *  - Compute left with j < i (nums[j] < nums[i]) and right with j > i (nums[j] < nums[i]).
 *  - For each valid peak i (left[i] > 1 and right[i] > 1): max = max(max, left[i] + right[i] - 1).
 *  - Answer = n - max.
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The peak cannot be the first or last element, hence left[i] > 1 and right[i] > 1.
 *  - Answer is n - max(left[i] + right[i] - 1).
 *  - Use binary-search LIS for O(n log n).
 *  - Return which elements are removed by tracking predecessors on both sides.
 */
public class MinRemovalToBitonicSequence {
    //Concept: We need to find the maximum number of elements of the array that can be
    //	involved in a mountain array. We know, that a mountain array contains a peak element
    //	and there is an increasing subsequence in the left of the peak and a decreasing subsequence in the right.
    //	So, we need to find out the element(peak), for which the total number of elements from the
    //	original array involved in the left increasing subsequence and the right decreasing
    //	subsequence, in maximum. This will create a mountain array with the peak element.
    //	Then, we can delete the rest of the elements of the array not involved in this mountain array.
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] left = new int[n]; // maximum increasing subsequence in the left of an element.
        int[] right = new int[n]; // maximum increasing subsequence in the left of an element.
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // calculating maximum increasing subsequence for the left of an index.
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && left[i] < left[j] + 1)
                    left[i] = left[j] + 1;
            }
        }

        // calculating maximum increasing subsequence for the right of an index.
        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (nums[j] < nums[i] && right[i] < right[j] + 1)
                    right[i] = right[j] + 1;
            }
        }

        // calculating the maximum number of elements that can be involved in a mountain array.
        int max = 0;
        for (int i = 1; i < n - 1; i++) {
            if (right[i] > 1 && left[i] > 1) // if element nums[i] is a valid peak,
                max = Math.max(max, left[i] + right[i] - 1);
        }

        // we need to delete the rest of the elements.
        return n - max;
    }
}
