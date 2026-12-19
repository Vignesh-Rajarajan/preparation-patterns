package patterns.arraymatrix.frequencymap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/k-diff-pairs-in-an-array/
 * Problem: Count unique pairs (i, j) in nums whose absolute difference is k.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate i from 0 to n-2.
 *  - For each i, iterate j from i+1 to n-1 and check Math.abs(nums[i] - nums[j]) == k.
 *  - Store the pair (min, max) in a set to remove duplicates and return the set size.
 * Time: O(n^2), Space: O(n)
 * Why not enough: quadratic and needs a set for uniqueness.
 *
 * Method: findPairs(int[] nums, int k)
 * Approach 2: Frequency Hash Map
 * Algorithm:
 *  - Return 0 if k < 0; count each value in map.
 *  - For each entry with val and freq, if k > 0 count it when map.containsKey(val + k).
 *  - If k == 0 count it when freq >= 2.
 *  - Return count.
 * Time: O(n), Space: O(n)
 *
 * Class: Solution.findPairs(int[] nums, int k)
 * Approach 3: Sort + Two Pointers
 * Algorithm:
 *  - Sort nums and use left = 0, right = 1.
 *  - If left == right or diff < k do right++; if diff > k do left++.
 *  - On diff == k, do count++, move both pointers and skip duplicates of nums[left].
 *  - Return count.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - k = 0 is a special case: count values with frequency at least 2; negative k returns 0.
 *  - Pairs are by value, so duplicates such as [3,1,4,1,5] with k = 2 count (1,3) once.
 *  - Sorted input removes the need for a map via two pointers.
 */
public class FindPairs {

    public static int findPairs(int[] nums, int k) {
        if (k < 0) return 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int count = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int val = entry.getKey();
            int freq = entry.getValue();

            if (k > 0) {
                // If k > 0, we only need to check if 'val + k' exists.
                // This prevents double-counting (e.g., counting both (1,3) and (3,1)).
                if (map.containsKey(val + k)) {
                    count++;
                }
            } else {
                // If k = 0, a pair exists only if the number appears at least twice.
                if (freq >= 2) {
                    count++;
                }
            }
        }
        return count;
    }

    class Solution {
        public int findPairs(int[] nums, int k) {
            Arrays.sort(nums);
            int count = 0;
            int left = 0, right = 1;

            while (right < nums.length) {
                int diff = nums[right] - nums[left];

                // Increase right if difference is too small or pointers overlap
                if (left == right || diff < k) {
                    right++;
                }
                // Increase left if difference is too large
                else if (diff > k) {
                    left++;
                }
                // We found a valid pair
                else {
                    count++;
                    left++;
                    right++; // Move right as well to start looking for the next unique pair

                    // Skip all subsequent duplicates for the left pointer
                    // This ensures we only count each unique pair once
                    while (left < nums.length && nums[left] == nums[left - 1]) {
                        left++;
                    }
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        System.out.println(findPairs(new int[]{3, 1, 4, 1, 5}, 0));
    }
}
