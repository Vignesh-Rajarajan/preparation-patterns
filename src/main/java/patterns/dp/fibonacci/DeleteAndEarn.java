package patterns.dp.fibonacci;

import java.util.Arrays;

/**
 * Problem: Maximise points by deleting nums[i] to earn nums[i], which also deletes all nums[i]-1 and nums[i]+1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Sort the numbers and recursively decide for each distinct value: take it or skip it.
 *  - Taking value x earns x times its count and removes all x-1 and x+1, so jump past them.
 *  - Skipping moves to the next distinct value; return the maximum of the two.
 * Time: O(2^d) where d is the number of distinct values, Space: O(d)
 * Why not enough: the best score from each suffix is recomputed along many take / skip paths.
 *
 * Method: deleteAndEarn()   (Sort + Memoization)
 * Algorithm:
 *  - Sort nums; dp[idx] = max points from index idx onward.
 *  - Base: idx == nums.length returns 0.
 *  - Take: earned = sum of all equal values, skip past them and past values equal to nums[idx]+1, then add recursionUtil(skip).
 *  - Skip: recursionUtil(idx + 1); dp[idx] = max(earned, skipped).
 * Time: O(n log n), Space: O(n)
 *
 * Method: deleteAndEarnBottomUp()   (Space-Optimised DP, House Robber style)
 * Algorithm:
 *  - values[x] = total points available for number x (x * count).
 *  - Taking x forbids x-1 and x+1, same as robbing non-adjacent houses.
 *  - For each value: temp = max(skip + value, take); skip = take; take = temp.
 *  - Answer: take.
 * Time: O(n + maxVal), Space: O(maxVal)
 *
 * Follow-ups / Watch out:
 *  - Reduces to House Robber on the bucketed sums array; the bottom-up version uses a fixed size 10001, so bigger values need a sort and compress approach.
 *  - Pitfall: duplicates must be summed together (taking one occurrence means taking them all).
 *  - Follow-up: if the value range is huge, group by distinct sorted values and only treat consecutive values as adjacent.
 *  - Edge case: single element, and values with gaps (no adjacency penalty across a gap).
 */
public class DeleteAndEarn {

    public int deleteAndEarn(int[] nums) {
        // if we sort the array, we do not need to delete elements smaller than nums[idx] (ie nums[idx] - 1) because they are already computed
        // and saved in memo, we only need to delete nums[idx] + 1 and we can do this simply by skipping them since the array is sorted
        Arrays.sort(nums);
        Integer[] dp = new Integer[nums.length];
        return recursionUtil(nums, 0, dp);
    }

    private int recursionUtil(int[] nums, int idx, Integer[] dp) {
        // if we reached the end of the array, we can not earn anymore, return 0
        if (idx == nums.length)
            return 0;

        if (dp[idx] != null) return dp[idx];
        // delete and earn this element
        int earned = nums[idx];
        int skip = idx + 1;

        // simply add all similar values of nums[idx] to earned at once
        while (skip < nums.length && nums[skip] == nums[idx]) {
            earned += nums[idx];
            skip++;
        }

        // skip all elements = nums[idx] + 1
        // this is instead of deleting the elements = nums[idx] + 1
        // which does not alter the array and make the solution work
        while (skip < nums.length && nums[skip] == nums[idx] + 1)
            skip++;

        // recurse
        earned += recursionUtil(nums, skip, dp);

        // skip deleting and earning this element
        int skipped = recursionUtil(nums, idx + 1, dp);

        // return the max of the 2 values
        dp[idx] = Math.max(earned, skipped);


        return dp[idx];
    }

    /**
     * for numbers from [1 - 10000], each has a total sum sums[i]; if you earn sums[i], you cannot earn sums[i-1] and sums[i+1]
     * kind of like house robbing. you cannot rob 2 connected houses.
     */

    public int deleteAndEarnBottomUp(int[] nums) {
        int n = 10001;
        int[] values = new int[n];
        for (int num : nums)
            values[num] += num;

        int take = 0, skip = 0;
        for (final int value : values) {

            final int temp = Math.max(skip + value, take);
            skip = take;
            take = temp;
        }
        return take;
    }
}
