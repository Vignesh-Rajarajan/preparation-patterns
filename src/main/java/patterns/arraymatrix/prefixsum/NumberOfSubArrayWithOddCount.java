package patterns.arraymatrix.prefixsum;

// https://leetcode.com/problems/count-number-of-nice-subarrays/
// this is same as NumberOfSubArraysWithSum problem, if you assume odd numbers as 1 and even numbers as 0
/**
 * Problem: Count sub-arrays containing exactly k odd numbers (nice subarrays).
 * https://leetcode.com/problems/count-number-of-nice-subarrays/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1, counting odd numbers in nums[i..j].
 *  - Increment the result whenever the odd count equals k (stop once it exceeds k).
 * Time: O(n^2), Space: O(1)
 * Why not enough: n up to 5 * 10^4; a window or prefix-count trick avoids rescanning.
 *
 * Approach 2: Sliding Window
 * Algorithm:
 *  - Expand right; when nums[right] is odd, increment oddCount and reset count = 0.
 *  - While oddCount >= k, shrink from left: increment count for each valid left start and drop oddCount if nums[left] is odd.
 *  - Add count (valid left starts for this right end) to result.
 *  - Advance right and return result after the loop.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Equivalent to counting sub-arrays with sum k after mapping odd to 1 and even to 0 (prefix-sum + hash map version).
 *  - Another form: atMost(k) - atMost(k - 1).
 *  - k == 0 breaks this loop (oddCount >= 0 is always true and left can run past the array); handle it separately.
 *  - Runs of even numbers around the odd ones multiply the count, so count left starts, not just windows.
 */
public class NumberOfSubArrayWithOddCount {
    // careful with count of subarrays
    // Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
    // Output: 16
    public int numberOfSubarrays(int[] nums, int k) {
        int left = 0, right = 0;
        int oddCount = 0;
        int result = 0;
        int count = 0;
        while (right < nums.length) {

            if (nums[right] % 2 == 1) {
                oddCount++;
                count = 0;
            }
            while (oddCount >= k) {
                count++;
                if (nums[left] % 2 == 1) {
                    oddCount--;
                }
                left++;
            }
            result += count;

            right++;
        }

        return result;
    }
}
