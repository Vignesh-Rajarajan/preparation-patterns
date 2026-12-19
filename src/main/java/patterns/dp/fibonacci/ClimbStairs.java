package patterns.dp.fibonacci;

import java.util.HashMap;

// https://leetcode.com/problems/climbing-stairs/
// https://leetcode.com/problems/min-cost-climbing-stairs/
/**
 * Problem: Minimum cost to reach the top of the stairs paying cost[i] when stepping on step i (1 or 2 steps at a time).
 * https://leetcode.com/problems/min-cost-climbing-stairs/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From step i recursively try climbing 1 or 2 steps.
 *  - Pay cost[i] when leaving step i.
 *  - When the index reaches or passes n return 0 and take the minimum of the two branches.
 * Time: O(2^n), Space: O(n)
 * Why not enough: step i is reached through many different paths, so subproblems overlap (Fibonacci tree).
 *
 * Method: minCostClimbingStairs()   (Tabulation)
 * Algorithm:
 *  - State: dp[i] = min cost to reach step i (including cost[i]).
 *  - Base: dp[0] = cost[0], dp[1] = cost[1].
 *  - Transition: dp[i] = min(dp[i-1], dp[i-2]) + cost[i].
 *  - Answer: min(dp[n-1], dp[n-2]).
 * Time: O(n), Space: O(n)
 *
 * Method: minCostClimbingStairsSpaceOptimised()   (Space-Optimised DP)
 * Algorithm:
 *  - Keep only twoStepBehind and oneStepBehind (init cost[0], cost[1]).
 *  - curr = cost[i] + min(twoStepBehind, oneStepBehind).
 *  - Slide window: twoStepBehind = oneStepBehind; oneStepBehind = curr.
 *  - Answer: min(twoStepBehind, oneStepBehind).
 * Time: O(n), Space: O(1)
 *
 * Method: minCostClimbingStairsRecursion()   (Memoization)
 * Algorithm:
 *  - State: cache[idx] = min cost to reach the top starting from step idx.
 *  - Base: idx >= cost.length returns 0.
 *  - Transition: cost[idx] + min(recursionHelper(idx+1), recursionHelper(idx+2)).
 *  - Answer: min(recursionHelper(0), recursionHelper(1)).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: you may start from step 0 or 1 and the top is one past the last index, so answer is min of the last two dp values.
 *  - Space optimise to O(1) (already done in the space-optimised method).
 *  - Generalise to up to k steps (then use a sliding window min).
 *  - recursionHelper2 is a differently-defined, unused variant; do not mix the two recurrences.
 */
public class ClimbStairs {
    private HashMap<Integer, Integer> cache = new HashMap<>();

    public int minCostClimbingStairs(int[] cost) {
        if (cost.length == 2) return Math.min(cost[0], cost[1]);
        int[] dp = new int[cost.length + 1];
        dp[0] = cost[0];
        dp[1] = cost[1];

        for (int i = 2; i < cost.length; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }

        return Math.min(dp[cost.length - 1], dp[cost.length - 2]);
    }

    public int minCostClimbingStairsSpaceOptimised(int[] cost) {
        int n = cost.length;
        int twoStepBehind = cost[0];
        int oneStepBehind = cost[1];
        if (n == 2)
            return Math.min(twoStepBehind, oneStepBehind);
        for (int i = 2; i < n; i++) {
            int curr = cost[i] + Math.min(twoStepBehind, oneStepBehind);
            //we're "sliding" our window forward:
            //What was the current step (stored in oneStepBehind) becomes the previous step (now stored in twoStepBehind).
            //The newly calculated cost for the next step (stored in curr)
            // becomes the current step (now stored in oneStepBehind).
            twoStepBehind = oneStepBehind;
            oneStepBehind = curr;
        }
        return Math.min(twoStepBehind, oneStepBehind);
    }

    public int minCostClimbingStairsRecursion(int[] cost) {
        if (cost.length == 2) {
            return Math.min(cost[0], cost[1]);
        }

        return Math.min(recursionHelper(cost, 0), recursionHelper(cost, 1));
    }

    public int recursionHelper(int[] cost, int idx) {
        //You pay the cost only when you land on a step, not when you reach the top.
        if (idx >= cost.length) {
            return 0;
        }
        if (cache.containsKey(idx)) {
            return cache.get(idx);
        }
        int cost1 = recursionHelper(cost, idx + 1) + cost[idx];
        int cost2 = recursionHelper(cost, idx + 2) + cost[idx];
        cache.put(idx, Math.min(cost1, cost2));
        return Math.min(cost1, cost2);
    }

    // this can be used if we call recursionHelper2(cost, cost.length)
    public int recursionHelper2(int[] cost, int idx) {
        if (idx == 0) return 0;

        int jump2 = Integer.MAX_VALUE;
        int jump1 = recursionHelper(cost, idx - 1) + Math.min(cost[idx - 1], cost[idx]);
        if (idx - 2 >= 0) {
            jump2 = recursionHelper(cost, idx - 2) + Math.min(cost[idx - 2], cost[idx]);
        }
        return Math.min(jump1, jump2);
    }
}
