package patterns.dp.fibonacci;

/**
 * https://leetcode.com/problems/house-robber/
 * https://leetcode.com/problems/house-robber-ii/
 */
/**
 * Problem: Maximum money robbed from houses without robbing two adjacent ones (also circular variant).
 * https://leetcode.com/problems/house-robber/
 * https://leetcode.com/problems/house-robber-ii/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - At house i recursively choose to rob it (then move to i+2) or skip it (move to i+1).
 *  - Add nums[i] when robbing.
 *  - Return the maximum of the two choices; base is index past the end returns 0.
 * Time: O(2^n), Space: O(n)
 * Why not enough: the best loot from each suffix is recomputed along many paths.
 *
 * Method: rob()   (Space-Optimised DP)
 * Algorithm:
 *  - State: incl = best money if current house is robbed; excl = best if it is not.
 *  - Base: incl = nums[0], excl = 0.
 *  - Transition: temp = max(incl, excl + nums[i]); excl = incl; incl = temp.
 *  - Answer: incl.
 * Time: O(n), Space: O(1)
 *
 * Method: robCircular()
 * Algorithm:
 *  - Houses 0 and n-1 are adjacent, so they cannot both be robbed.
 *  - Run helperFn() (same incl/excl rolling DP) on range [0, n-2] and on [1, n-1].
 *  - Answer: max of the two results (n == 1 returns nums[0]).
 * Time: O(n), Space: O(1)
 *
 * Method: robBottomUp()   (Memoization)
 * Algorithm:
 *  - State: cache[index] = max money from index onward.
 *  - Base: index >= nums.length returns 0.
 *  - Transition: max(nums[index] + rec(index+2), rec(index+1)).
 *  - Answer: recursionHelper(nums, 0).
 * Time: O(n), Space: O(n)
 *
 * Method: robExtraSpace()   (Tabulation)
 * Algorithm:
 *  - State: dp[i] = max money from houses 0..i.
 *  - Base: dp[0] = nums[0], dp[1] = max(nums[0], nums[1]).
 *  - Transition: dp[i] = max(dp[i-2] + nums[i], dp[i-1]).
 *  - Answer: dp[n-1].
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Circular variant: run the DP twice, once excluding the first house and once excluding the last (robCircular).
 *  - Follow-up: return which houses were robbed by backtracking through dp.
 *  - Pitfall: n == 1 must be special-cased in the circular version, otherwise both ranges are empty.
 *  - Variation: House Robber III on a binary tree, or with a cooldown of k houses.
 */
public class HouseRobber {

    Integer[] cache;

    public static void main(String[] args) {
        int[] arr = {2, 7, 9, 3, 1};
        HouseRobber houseRobber = new HouseRobber();
        System.out.println(houseRobber.rob(arr));
    }

    public int rob(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int incl = nums[0]; // max money can get if rob current house
        int excl = 0; // max money can get if not rob current house
        for (int i = 1; i < nums.length; i++) {
            int temp = Math.max(incl, excl + nums[i]);
            excl = incl;
            incl = temp;

        }
        return incl;
    }

    public int robCircular(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        return Math.max(helperFn(nums, 0, nums.length - 2), helperFn(nums, 1, nums.length - 1));

    }

    public int helperFn(int[] nums, int start, int end) {
        int inclusive = nums[start];
        int exclusive = 0;
        for (int i = start + 1; i <= end; i++) {
            int temp = Math.max(exclusive + nums[i], inclusive);
            exclusive = inclusive;
            inclusive = temp;

        }
        return Math.max(inclusive, exclusive);
    }

    public int robBottomUp(int[] nums) {
        cache = new Integer[nums.length];
        return recursionHelper(nums, 0);
    }

    public int recursionHelper(int[] nums, int index) {
        if (index >= nums.length) return 0;
        if (cache[index] != null) return cache[index];
        int inclusive = recursionHelper(nums, index + 2) + nums[index];
        int exclusive = recursionHelper(nums, index + 1);

        return cache[index] = Math.max(inclusive, exclusive);
    }

    public int robExtraSpace(int[] nums) {
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(dp[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 1]);
        }

        return dp[nums.length - 1];
    }
}
