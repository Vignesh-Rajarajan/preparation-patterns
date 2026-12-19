package patterns.backtracking;

import java.util.Arrays;

//https://leetcode.com/problems/matchsticks-to-square/
/**
 * https://leetcode.com/problems/matchsticks-to-square/
 * Problem: Decide whether all matchsticks can form a square using each stick exactly once.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat each matchstick as having 4 choices: side 0, 1, 2 or 3.
 *  - Enumerate all 4^n assignments of sticks to sides (n = number of sticks).
 *  - For each full assignment compute the 4 side sums.
 *  - Return true if all four sums are equal.
 * Time: O(4^n * n), Space: O(n)
 * Why not enough: it explores every assignment, even symmetric ones and ones that already overflow a side; sorting descending, the sum % 4 check, and identical-side skipping cut most of that.
 *
 * Approach 2: Backtracking into 4 sides
 * Algorithm:
 *  - Return false if fewer than 4 sticks or sum % 4 != 0; sort matchsticks descending.
 *  - dfs(matchsticks, sums, index, target) assigns matchsticks[index] to one of the 4 sides in sums[].
 *  - Skip a side if sums[i] == sums[i-1] (same state) or if sums[i] + matchsticks[index] > target.
 *  - Add to sums[i], recurse with index + 1, and subtract on failure; at the end all sums must equal target.
 * Time: O(4^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Sum not divisible by 4, fewer than 4 sticks, or any stick longer than sum / 4: answer is false immediately.
 *  - Why sort descending: big sticks fail fast, so dead branches are pruned early.
 *  - Generalisation to k sides is PartitionArrayToK; a bitmask DP over used sticks gives O(n * 2^n).
 *  - Sorting mutates the caller's array; copy it if the input must be preserved.
 */
public class ArrangeMatchstick {
    public boolean makesquare(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4)
            return false;
        int sum = 0;
        for (int m : matchsticks)
            sum += m;
        if (sum % 4 != 0)
            return false;

        // 1. Sort descending
        Arrays.sort(matchsticks);
        reverse(matchsticks); // Helper to flip the sorted array

        return dfs(matchsticks, new int[4], 0, sum / 4);
    }

    public boolean dfs(int[] matchsticks, int[] sums, int index, int target) {
        if (index == matchsticks.length) {
            if (sums[0] == target && sums[1] == target && sums[2] == target && sums[3] == target) {
                return true;
            }
            return false;
        }

        //For every matchstick (at the current index),
        //the loop tries to "ask" each of the four sides of the square: "Can you hold this matchstick?"

        for (int i = 0; i < 4; i++) {
            // 2. Optimization: skip identical bucket sums
            //Imagine you have two empty sides: Side A = 0 and Side B = 0.
            //If you try putting a matchstick in Side A and it fails to lead to a solution,
            //there is zero reason to try putting that same matchstick in Side B.
            if (i > 0 && sums[i] == sums[i - 1])
                continue;

            if (sums[i] + matchsticks[index] > target) {
                continue;
            }
            sums[i] += matchsticks[index];
            if (dfs(matchsticks, sums, index + 1, target))
                return true;
            sums[i] -= matchsticks[index];

        }

        return false;
    }

    private void reverse(int[] matchsticks) {
        for (int i = 0, j = matchsticks.length - 1; i < j; i++, j--) {
            int temp = matchsticks[i];
            matchsticks[i] = matchsticks[j];
            matchsticks[j] = temp;
        }
    }
}
