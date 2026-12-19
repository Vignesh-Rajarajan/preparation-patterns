package patterns.binarysearch.onanswer;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/
 */
/**
 * https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/
 * Problem: Find the value that, when all larger elements are capped to it, gives a sum closest to target.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try each value v from 0 to max(arr).
 *  - Compute the sum of min(a, v) over the array.
 *  - Track the v with the smallest |target - sum|, preferring the smaller v on ties.
 * Time: O(n * max), Space: O(1)
 * Why not enough: max(arr) can be 10^5 and the sum is monotonic in v; sorting plus prefix sums or binary search is faster.
 *
 * Approach 2: Binary Search on Answer
 * Algorithm:
 *  - Set left = 0 and right = max(arr) + 1.
 *  - For mid, isConditionSatisfies() computes total = sum of min(j, mid).
 *  - Track the smallest |target - total| in closest and the corresponding mid in minElem (smaller on ties).
 *  - If total >= target set right = mid, else left = mid + 1; return minElem.
 * Time: O(n log(max)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Ties must return the smaller value; strict < comparison while scanning increasing mid handles it.
 *  - If target >= sum(arr), the answer is max(arr).
 *  - Sort + prefix sums gives O(n log n + n) without repeated sums.
 */
public class SumMutatedArrayCloseTarget {
    Integer closest = Integer.MAX_VALUE;
    Integer minElem = 0;

    public int findBestValue(int[] arr, int target) {
        int left = 0;
        int right = Arrays.stream(arr).max().orElse(0) + 1; // +1 is to extend the window slightly to overcome edge cases

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isConditionSatisfies(mid, arr, target)) {
                right = mid;
            } else {
                left = mid + 1;

            }
        }

        return minElem;
    }

    public boolean isConditionSatisfies(int mid, int[] arr, int target) {
        int total = 0;
        for (int j : arr) {
            total += Math.min(j, mid);

        }
        if (Math.abs(target - total) < closest) {
            closest = Math.abs(target - total);
            minElem = mid;
        } else if (Math.abs(target - total) == closest) {
            minElem = Math.min(minElem, mid);
        }

        return total >= target;
    }
}
