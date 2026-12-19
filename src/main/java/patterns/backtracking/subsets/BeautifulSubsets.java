package patterns.backtracking.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/the-number-of-beautiful-subsets/
/**
 * https://leetcode.com/problems/the-number-of-beautiful-subsets/
 * Problem: Count non-empty subsets of nums in which no two elements differ by exactly k.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all 2^n subsets with a bitmask.
 *  - For each non-empty subset check every pair for a difference of exactly k.
 *  - Count the subsets with no bad pair.
 * Time: O(2^n * n^2), Space: O(n)
 * Why not enough: the pair check is O(n^2) per subset; backtracking checks only the new element against the current set (and sorting lets you check just num - k).
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Sort nums, then call backtrack(nums, k, 0, current) to build subsets in index order.
 *  - Each time current is non-empty it is a valid beautiful subset, so increment count.
 *  - For i from start to n-1, add nums[i] only if isSafe (no x in current with |x - nums[i]| == k).
 *  - Recurse with start = i + 1, then remove the last element of current (backtrack).
 * Time: O(2^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Faster: group values by remainder mod k, and for each group run a House Robber style DP; multiplies results.
 *  - Duplicates in nums count as different subsets (index-based), so equal values are separate choices.
 *  - Do not forget to subtract the empty subset if it is counted.
 *  - Sort once and use a frequency map in place of isSafe for O(1) checks.
 */
public class BeautifulSubsets {
    int count = 0;

    public int beautifulSubsets(int[] nums, int k) {
        Arrays.sort(nums);
        backtrack(nums, k, 0, new ArrayList<>());
        return count;
    }

    //Imagine nums = [2, 4, 6] and k = 2.
    //Call 1: current=[]. Not empty? No.
    //Loop i=0: Add 2. Call 2 (current=[2]).
    //current is not empty. Count = 1.
    //Loop i=1: 4 is not safe (4-2=2). Skip.
    //Loop i=2: 6 is safe. Add 6. Call 3 (current=[2, 6]).
    //current is not empty. Count = 2.
    //Loop ends (no more elements).
    //Backtrack to Call 1.
    //Loop i=1: Add 4. Call 4 (current=[4]).
    //current is not empty. Count = 3.
    //...and so on.
    private void backtrack(int[] nums, int k, int start, List<Integer> current) {
        // Each time we reach this point, 'current' is a valid beautiful subset
        if (!current.isEmpty()) {
            count++;
        }

        for (int i = start; i < nums.length; i++) {
            if (isSafe(current, nums[i], k)) {
                // 1. Action: Add the element
                current.add(nums[i]);

                // 2. Recurse: Move to the next possible elements
                backtrack(nums, k, i + 1, current);

                // 3. Backtrack: Remove the element to try the next 'i'
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isSafe(List<Integer> current, int num, int k) {
        for (int x : current) {
            if (Math.abs(x - num) == k) return false;
        }
        return true;
    }
}
