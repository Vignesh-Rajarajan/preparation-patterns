package patterns.backtracking;

//https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
// same as ArrangeMatchStick
/**
 * https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 * Problem: Decide whether nums can be partitioned into k subsets with equal sum.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat each number as choosing one of k buckets: k^n assignments.
 *  - For each complete assignment compute the k bucket sums.
 *  - Return true if all bucket sums equal sum / k.
 *  - Otherwise continue with the next assignment.
 * Time: O(k^n * n), Space: O(n)
 * Why not enough: it never prunes overfull buckets or equivalent empty buckets; the sums[i] == sums[i-1] and empty-bucket break cuts most symmetric states.
 *
 * Approach 2: Backtracking into k buckets
 * Algorithm:
 *  - Return false if sum % k != 0; set target = sum / k and create sums = new int[k].
 *  - dfs(nums, index, sums, target) returns true when index == nums.length.
 *  - For each bucket i, skip it if sums[i] == sums[i-1]; if sums[i] + nums[index] <= target, add it and recurse with index + 1.
 *  - Subtract on failure, and break if the bucket is empty (sums[i] == 0).
 * Time: O(k^n), Space: O(n + k)
 *
 * Follow-ups / Watch out:
 *  - Not sorting here: sorting descending would prune faster (big numbers placed first).
 *  - k > nums.length or an element larger than target must return false; this code relies on the bucket check to reject it.
 *  - Zeros in nums are harmless but add branching; sums[i] == 0 break handles equal empty buckets.
 *  - For n <= 16 a bitmask DP is O(n * 2^n).
 */
public class PartitionArrayToK {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }

        if (sum % k != 0)
            return false;

        return dfs(nums, 0, new int[k], sum / k);
    }

    public boolean dfs(int[] nums, int index, int[] sums, int target) {
        // Base case: all numbers have been assigned to a bucket
        if (index == nums.length)
            return true;

        //for (int i = 0; i < k; i++): Walking to the back of the truck and checking every crate starting from the first one.
        //sums[i] += matchsticks[index]: Placing the package in the crate.
        //dfs(index + 1): Picking up the next package on the clipboard and walking back to the first crate.
        //sums[i] -= matchsticks[index]: Taking the package back out because you hit a dead end later on.
        for (int i = 0; i < sums.length; i++) {
            //You try putting the 9kg in Crate 0. You spend an hour trying to fit the rest of the surrounding packages,
            // but you realize it’s impossible to balance. You take the 9kg out.
            //Now, the loop moves to i = 1. You try putting that same 9kg in Crate 1.
            //Wait! Crate 1 is exactly the same as Crate 0 was. If the 9kg package didn't work in the first empty crate,
            //it's definitely not going to work in the second empty crate.
            if (i > 0 && sums[i] == sums[i - 1])
                continue;

            // Optimization: Don't overflow the bucket
            if (sums[i] + nums[index] <= target) {
                sums[i] += nums[index]; // Action
                if (dfs(nums, index + 1, sums, target))
                    return true; // Recurse
                sums[i] -= nums[index]; // Backtrack
            }

            // Another optimization: If the bucket is empty, and we couldn't
            // fit the number, no point trying other empty buckets.
            if (sums[i] == 0)
                break;
        }
        return false;
    }
}
