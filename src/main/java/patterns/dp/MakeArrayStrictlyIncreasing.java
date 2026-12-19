package patterns.dp;

/**
 * https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing
 */
/**
 * Problem: Check whether removing exactly one element (or none) makes nums strictly increasing.
 * https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try removing each index i from 0 to n-1 in turn.
 *  - For each removal scan the remaining elements and check they are strictly increasing.
 *  - Return true if any removal (or no removal) works.
 * Time: O(n^2), Space: O(1)
 * Why not enough: re-scanning the whole array for every removal is wasteful; a single pass finds the only dip that matters.
 *
 * Approach 2: Single pass with violation counter
 * Algorithm:
 *  - Iterate i from 1 to n-1 looking for nums[i-1] >= nums[i].
 *  - On a violation, take iMinusTwoValue = nums[i-2] (or MIN) and iPlusOneValue = nums[i+1] (or MAX).
 *  - If removing nums[i] or nums[i-1] keeps it between those neighbours, increment the deletion counter.
 *  - Otherwise return false; at the end return counter <= 1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: when nums[i-1] >= nums[i] you must consider removing either i-1 or i; checking only one fails on cases like [1,2,10,5,7] vs [2,3,1,2].
 *  - Equal neighbours count as a violation because the result must be STRICTLY increasing ([1,1,1] is false).
 *  - Follow-up: generalise to removing at most k elements (becomes an LIS style question: n - LIS <= k).
 *  - Edge cases: an already increasing array returns true; length 2 always returns true.
 */
public class MakeArrayStrictlyIncreasing {
    public boolean canBeIncreasing(int[] nums) {
        int numberOfDeletionsNeededToMakeStrictlyIncreasing = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] >= nums[i]) {

                int iMinusTwoValue = i - 2 < 0 ? Integer.MIN_VALUE : nums[i - 2];
                int iPlusOneValue = i + 1 == nums.length ? Integer.MAX_VALUE : nums[i + 1];

                //[1,2,10,5,7]
                //[2,3,1,2] -- false
                //[1,1,1] -- false
                //[100,21,100]
                //[1,2,3]
                //[105,924,32,968]
                if ((nums[i] > iMinusTwoValue && nums[i] < iPlusOneValue) ||
                        (nums[i - 1] > iMinusTwoValue && nums[i - 1] < iPlusOneValue)) {
                    ++numberOfDeletionsNeededToMakeStrictlyIncreasing;
                } else {
                    return false; // found an unfixable non-increase
                }

            }
        }
        return numberOfDeletionsNeededToMakeStrictlyIncreasing <= 1;
    }
}
