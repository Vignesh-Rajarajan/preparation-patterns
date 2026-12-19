package patterns.greedy;

/**
 * https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/
 */
/**
 * https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/
 * Problem: Minimum +1 operations to make nums strictly increasing.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i from 1, try raising nums[i] by 0, 1, 2, ... one step at a time.
 *  - After each raise check whether nums[i] > nums[i - 1].
 *  - Stop at the first success and add the steps to total.
 * Time: O(n * maxValue), Space: O(1)
 * Why not enough: repeated unit increments; the needed amount is computable directly.
 *
 * Approach 2: Greedy Single Pass
 * Algorithm:
 *  - Return 0 for arrays of length 0 or 1.
 *  - For i from 1, skip if nums[i] > nums[i - 1].
 *  - Otherwise needed = |nums[i] - nums[i - 1]| + 1; add it to total.
 *  - Raise nums[i] by needed so it becomes nums[i - 1] + 1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why is raising to exactly nums[i - 1] + 1 optimal? Raising more only forces later elements to be raised more; raising less is invalid.
 *  - Only increments are allowed, so we cannot lower earlier elements.
 *  - Edge cases: empty/single array, already strictly increasing, equal elements, possible int overflow for large inputs (use long).
 *  - Note the code mutates the input array.
 */
public class MinOperationToMakeArrayIncreasing {

    public int minOperations(int[] nums) {
        if (nums.length == 0 || nums.length == 1) return 0;
        int total = 0;

        /**
         If at any point, nums[i] <= nums[i - 1],
         then we need to increment nums[i] to make the array strictly increasing.
         The number of increments needed is given by - nums[i - 1] + nums[i] + 1.
         Basically, it is the number of increments needed to take nums[i] to atleast nums[i - 1] + 1.
         **/
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) continue;
            total += Math.abs(nums[i] - nums[i - 1]) + 1;
            nums[i] += Math.abs(nums[i] - nums[i - 1]) + 1;
        }

        return total;
    }
}
