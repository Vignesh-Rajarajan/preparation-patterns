package patterns.slidingwindow.variablesize;

import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/subarrays-with-k-different-integers/
/**
 * https://leetcode.com/problems/subarrays-with-k-different-integers/
 *
 * Problem: Count subarrays with exactly k distinct integers.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each start i from 0 to n-1, keep an empty set (or map) of values.
 *  - Extend j from i, adding nums[j] to the set.
 *  - If set.size() == k, increment count; if set.size() > k, break.
 *  - Return the total count.
 * Time: O(n^2), Space: O(k)
 * Why not enough: Quadratic; an "exactly k" window is not monotonic, which is why atMost(k) - atMost(k - 1) is used.
 *
 * Approach 2: Sliding Window (atMost(k) - atMost(k - 1))
 * Algorithm:
 *  - exactly(k) = slidingWindowAtMost(nums, k) - slidingWindowAtMost(nums, k - 1).
 *  - In slidingWindowAtMost, add nums[right] to freqMap.
 *  - While freqMap.size() > distinctK, decrement nums[left] (remove at 0) and left++.
 *  - Add right - left + 1 (subarrays ending at right) to totalCount.
 * Time: O(n), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - Exactly-k cannot be done with one shrinking window; the atMost difference trick is the pitfall to remember.
 *  - k == 1 makes atMost(0) return 0 correctly, since the window is emptied each time.
 *  - Count can reach about n^2 / 2; use long if n can be large.
 *  - Need the subarrays themselves rather than a count? Output size dominates, so enumerate with the two-window technique.
 */
public class SubarrayWithKDistinctNumbers {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return slidingWindowAtMost(nums, k) - slidingWindowAtMost(nums, k - 1);
    }

    // Helper function to count the number of subarrays with at most k distinct elements.
    private int slidingWindowAtMost(int[] nums, int distinctK) {
        // To store the occurrences of each element.
        Map<Integer, Integer> freqMap = new HashMap<>();
        int left = 0, totalCount = 0;

        // Right pointer of the sliding window iterates through the array.
        for (int right = 0; right < nums.length; right++) {
            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0) + 1);

            // If the number of distinct elements in the window exceeds k,
            // we shrink the window from the left until we have at most k distinct elements.
            while (freqMap.size() > distinctK) {
                freqMap.put(nums[left], freqMap.get(nums[left]) - 1);
                if (freqMap.get(nums[left]) == 0) {
                    freqMap.remove(nums[left]);
                }
                left++;
            }

            // Update the total count by adding the length of the current subarray.
            totalCount += (right - left + 1);
        }
        return totalCount;
    }
}
