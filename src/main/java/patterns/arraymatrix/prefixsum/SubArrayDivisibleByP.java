package patterns.arraymatrix.prefixsum;

import java.util.HashMap;

/**
 * https://leetcode.com/problems/make-sum-divisible-by-p/
 * <p>
 * Calculate the rem = sum(nums) % p, which means we need to remove a subarray which has sum % p == rem to make the rest sum divisible by p.
 * It also requires that the removed subarray should be the shortest subarray.
 * Then the questions become: Find the shortest array with sum(subarray) % p == rem.
 * Since we need the shortest length, last[remainder] = idx records the last index that (A[0] + A[1] + ... + A[i]) % p == remainder.
 * Everytime, we find a possible sum, we need get the right-most index to make sure that the subarray removed is the shortest.
 * If there is no element what we want, then i - (-N) > N. Since we cannot remove the whole array, therefore, return res when res < N.
 */
/**
 * Problem: Remove the shortest sub-array so the remaining sum is divisible by p; return its length (-1 if impossible).
 * https://leetcode.com/problems/make-sum-divisible-by-p/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute the total sum of nums.
 *  - For each start i, extend j from i to n-1 while maintaining the sum of nums[i..j].
 *  - If (total - sum) % p == 0 and the length j - i + 1 is less than n, update the minimum length.
 * Time: O(n^2), Space: O(1)
 * Why not enough: n up to 10^5; the needed remainder of the removed part is fixed, so a prefix-modulo map finds it directly.
 *
 * Approach 2: Prefix Sum Modulo + Hash Map
 * Algorithm:
 *  - Compute remainder = sum(nums) % p; if 0, return 0.
 *  - Put 0 -> -1 in prefixSumToIndex, then iterate i keeping prefixSum = (prefixSum + nums[i]) % p.
 *  - Store the latest index for prefixSum, then look up key = (prefixSum - remainder + p) % p.
 *  - If key exists, result = min(result, i - index of key); return -1 if result stays nums.length.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Total sum can overflow int; take % p while accumulating (the code does) or use long.
 *  - Removing the whole array is not allowed, hence result == nums.length means -1.
 *  - Put the current prefix in the map before the lookup so that the chosen start index is the latest (shortest); the key lookup uses (prefix - remainder + p) % p.
 *  - Remainder 0 returns 0 immediately.
 */
public class SubArrayDivisibleByP {

    public static int minSubarray(int[] nums, int p) {

        int remainder = 0, prefixSum = 0;
        for (int num : nums) {
            remainder = (remainder + num) % p;
        }

        if (remainder == 0) return 0;


        int result = nums.length;
        var prefixSumToIndex = new HashMap<Integer, Integer>();
        prefixSumToIndex.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            prefixSum = (prefixSum + nums[i]) % p;

            prefixSumToIndex.put(prefixSum, i);

            int key = (prefixSum - remainder + p) % p; //Avoid the case where prefixSum - remainder is negative

            if (prefixSumToIndex.containsKey(key)) {
                result = Math.min(result, i - prefixSumToIndex.get(key));
            }


        }

        return result == nums.length ? -1 : result;

    }

    public static void main(String[] args) {
        minSubarray(new int[]{3,1,4,2},6);
    }
}
