package patterns.arraymatrix.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/subarray-sum-equals-k/
 */
/**
 * Problem: Count sub-arrays whose sum equals k.
 * https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Iterate through the array with an index i from 0 to n-1.
 *  - For each i, extend j from i to n-1 while maintaining a running sum of nums[i..j].
 *  - If the running sum equals k, increment the count.
 * Time: O(n^2), Space: O(1)
 * Why not enough: negatives rule out a sliding window, so the only fix is to remember earlier prefix sums in a map.
 *
 * Approach 2: Prefix Sum + Hash Map
 * Algorithm:
 *  - Seed map with {0: 1} for sub-arrays starting at index 0.
 *  - Iterate with left, adding nums[left] to the running sum.
 *  - If map has sum - k, add its count to result (each is a start of a valid sub-array).
 *  - Increment map[sum] and return result.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Negatives and zeros are allowed, so a sliding window is wrong; the map must store counts, not just presence.
 *  - Seed map with {0: 1}, otherwise sub-arrays starting at index 0 are missed.
 *  - Sum can overflow int for large values; use long keys if needed.
 *  - Variation: longest sub-array with sum k (store first index only), or all-positive input where two pointers work in O(1) space.
 */
public class SubArraySumEqualsK {
    public int subarraySum(int[] nums, int k) {
        int left = 0;

        int sum = 0;
        int result = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        // Let’s assume (D+E+3=k)
        // sum =A+B+C+D+E+3
        // preSum = A+B+C
        // Thus, we can compose critical equation
        // sum - preSum = k
        // Since we’re looking for specific preSum to compose value k
        // we can re-arrange the above equation like below
        // sum - k = preSum
        // For multiple matching counts
        // Ex:
        // input [0,-1,1,2,3] k=5
        // We notice that it’s necessary to record occurrence of specific preSum.
        // In this case, we need to know preSum 2 occur three times. [0,-1,1,2], [-1,1,2], [2]
        // This indicate that it's necessary to record preSum counts

        while (left < nums.length) {
            sum += nums[left];
            if (map.get(sum - k) != null) {
                result += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
            left++;

        }
        return result;

    }

}