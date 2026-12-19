package patterns.twopointers.converging;

import java.util.*;

/**
 * https://leetcode.com/problems/4sum-ii/
 */
/**
 * https://leetcode.com/problems/4sum-ii/
 * Problem: Count four-sum tuples (fourSumCount) and list unique quadruplets summing to target (fourSum).
 *
 * Method: fourSumCount()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Use four nested loops over A, B, C and D.
 *  - Count tuples whose sum is 0.
 * Time: O(n^4), Space: O(1)
 * Why not enough: too slow; meeting in the middle with a map of pair sums is O(n^2).
 * Approach 1: Hash Map of Pair Sums
 * Algorithm:
 *  - For every value in A and i in B, store sum -> frequency in sumMap.
 *  - For every i in C and j in D, compute sum = i + j.
 *  - Add sumMap.getOrDefault(-sum, 0) to count.
 *  - Return count.
 * Time: O(n^2), Space: O(n^2)
 *
 * Method: fourSum()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Use four nested loops over indices i < j < k < l.
 *  - Check nums[i] + nums[j] + nums[k] + nums[l] == target and add to a set to remove duplicates.
 * Time: O(n^4), Space: O(1) extra
 * Why not enough: sorting and two pointers reduce one loop level to O(n^3).
 * Approach 2: Sort + Two Pointers
 * Algorithm:
 *  - Sort nums; loop i from 0 to n-4 and j from i+1 to n-3, skipping duplicate values.
 *  - Set left = j + 1 and right = n - 1, computing a long sum of the four elements.
 *  - If sum == target, add the quadruplet and skip duplicates on left and right.
 *  - If sum < target do left++; otherwise do right--.
 * Time: O(n^3), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Use long for the sum - four ints can overflow.
 *  - Skip duplicates on all four positions to avoid repeated quadruplets.
 *  - k-Sum generalisation: recursion that reduces to 2-sum at the base, O(n^(k-1)).
 *  - fourSumCount counts index tuples (duplicates count), unlike fourSum which returns unique value quadruplets.
 */
public class FourSum {

    public static void main(String[] args) {
        int[] A = {1, 2};
        int[] B = {-2, -1};
        int[] C = {-1, 2};
        int[] D = {0, 2};

        FourSum fs = new FourSum();
        fs.fourSumCount(A, B, C, D);
    }

    public int fourSumCount(int[] A, int[] B, int[] C, int[] D) {
        Map<Integer, Integer> sumMap = new HashMap<>();

        for (int value : A) {
            for (int i : B) {
                int sum = value + i;
                sumMap.put(sum, sumMap.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;
        /**
         * Compute all the possible sums of the arrays C and D.
         * If the hash map contains the opposite value of the current sum,
         * increase the count of four elements sum to 0 by the counter in the map.
         */
        for (int i : C) {
            for (int j : D) {
                int sum = i + j;
                count += sumMap.getOrDefault(-sum, 0);
            }
        }

        return count;
    }

    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);

        //Loop Constraints: Changed the outer loops to i < n - 3 and j < n - 2.
        // It doesn't change the Big O,
        // but it's logically cleaner since you need at least 4 and 3 elements remaining respectively.
        //If your array has a length of $n = 6$ (indices 0 to 5):
        // The first pointer ($i$): If $i$ reaches index 4, you only have two numbers left (indices 4 and 5).
        // You can't possibly find a quadruplet starting there.
        // By setting the limit to i < n - 3, the loop stops after $i$ hits index 2.
        // This ensures there are at least three more slots available ($j$, $left$, and $right$) to complete the set.
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicates for i

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue; // Skip duplicates for j

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    // Use long to prevent overflow when target is large or numbers are near INT_MAX
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == target) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[++left]) ;  // Move and skip dups
                        while (left < right && nums[right] == nums[--right]) ; // Move and skip dups
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return res;
    }
}
