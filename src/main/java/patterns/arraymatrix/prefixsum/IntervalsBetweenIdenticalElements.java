package patterns.arraymatrix.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: For each index, return the sum of distances to all other indices holding the same value.
 * https://leetcode.com/problems/intervals-between-identical-elements
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i, loop over every index j in the array.
 *  - If arr[j] == arr[i] and j != i, add |i - j| to output[i].
 *  - Store the total (as long) in output[i].
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: n can be 10^5, so quadratic is too slow; the distance sums can be grouped per value with prefix sums.
 *
 * Approach 2: Prefix Sum with Hash Maps (Two Passes)
 * Algorithm:
 *  - Left to right: keep sumMap (sum of earlier indices) and countMap (how many) per value.
 *  - For index i add i * leftcount - leftsum to output[i] (all earlier indices are smaller).
 *  - Reset both maps and go right to left with the same idea.
 *  - Add rightsum - i * rightcount to output[i] (all later indices are larger) and return output.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Distances sum to O(n^2) magnitude, so output must be long and i * count must be cast to long before multiplying.
 *  - A value that appears once yields 0.
 *  - Alternative: group indices per value into lists and use a prefix sum over each list in one pass.
 *  - Variation: sum of distances to the nearest equal element only, which becomes a simple neighbour check.
 */
public class IntervalsBetweenIdenticalElements {

    /**
     * https://leetcode.com/problems/intervals-between-identical-elements
     *
     * Consider 1's at different postions of an array.
     * x  y  z   p   q
     * 1  1  1   1   1
     *
     * consider 1 at index z: |z - x| + |z - y| + |z - p| + |z - q|
     *
     * when we are looping from left to right we are storing sum and count of previous indices of num in maps.
     * |z - x| + |z - y| = z - x + z - y, since z is greater than x and y.
     * z - x + z - y = 2z - (x + y) = (count) * (currentIndex) - (sum).
     *
     * Similarly, we can calculate the |z - p| + |z - q| when we loop from right to left.
     *
     * @param arr
     * @return
     */
    public long[] getDistances(int[] arr) {
        long[] output = new long[arr.length];
        Map<Integer, Long> sumMap = new HashMap<>();
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int i = 0; i < arr.length; ++i) {
            long leftsum = sumMap.getOrDefault(arr[i], 0L);
            int leftcount = countMap.getOrDefault(arr[i], 0);

            output[i] += i * (long) leftcount - leftsum;
            sumMap.put(arr[i], leftsum + i);
            countMap.put(arr[i], leftcount + 1);
        }

        sumMap = new HashMap<>();
        countMap = new HashMap<>();
        int len = arr.length;
        for (int i = len - 1; i >= 0; --i) {
            //since now the current index goes from right to left, all of the prev would be greater than our current idx
            long rightsum = sumMap.getOrDefault(arr[i], 0L);
            int rightcount = countMap.getOrDefault(arr[i], 0);

            output[i] += rightsum - i * (long) rightcount;
            sumMap.put(arr[i], rightsum + i);
            countMap.put(arr[i], rightcount + 1);
        }

        return output;
    }
}
