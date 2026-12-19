package patterns.dp.fibonacci;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Minimum total energy (sum of |cost[i] - cost[j]|) for a frog to reach the last stone jumping up to k stones.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From the current stone recursively try every jump of 1..k stones.
 *  - Add |cost[i] - cost[j]| for each jump.
 *  - Stop at the last stone and return the minimum total energy.
 * Time: O(k^n), Space: O(n)
 * Why not enough: the min energy from a stone is recomputed for each path reaching it.
 *
 * Method: minimizeCost()   (Memoization)
 * Algorithm:
 *  - State: cache[idx] = min energy to reach stone idx from stone 0.
 *  - Base: idx == 0 returns 0.
 *  - Transition: min over i in 1..k of minCostWithKStepsRecursion(idx-i) + |cost[idx-i] - cost[idx]|.
 *  - Answer: minCostWithKStepsRecursion(cost, k, n-1).
 * Time: O(n * k), Space: O(n)
 *
 * Method: minCostTabulation()   (Tabulation)
 * Algorithm:
 *  - State: dp[i] = min energy to reach stone i.
 *  - Base: dp[0] = 0.
 *  - Transition: dp[i] = min over j in 1..k (i-j >= 0) of dp[i-j] + |cost[i] - cost[i-j]|.
 *  - Answer: dp[n-1].
 * Time: O(n * k), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - For large k the O(n * k) inner loop is the bottleneck; mention it and ask about constraints (convex hull / segment tree style optimisations exist for special cost functions).
 *  - Follow-up: return the actual jump sequence using a parent array.
 *  - Pitfall: the cache is a field, so reusing one instance with different k or cost arrays returns stale values.
 *  - Edge case: a single stone returns 0; k larger than n-1 is capped by the idx - i >= 0 check.
 */
public class ClimbStairsWithKSteps {
    private Map<Integer, Integer> cache = new HashMap<>();

    /**
     * public int minimizeCost(int k, int cost[]) {
     * return minCostWithKStepsRecursion(cost, k, 0);
     * }
     * <p>
     * private int minCostWithKStepsRecursion(int[] cost, int k, int idx) {
     * if (idx >= cost.length-1) return 0;
     * if (cache.containsKey(idx)) return cache.get(idx);
     * int minCost = Integer.MAX_VALUE;
     * <p>
     * for (int i = 1; i <= k && idx + i < cost.length; i++) {
     * int nextCost = minCostWithKStepsRecursion(cost, k, idx + i) + Math.abs(cost[idx + i] - cost[idx]);
     * minCost = Math.min(minCost, nextCost);
     * }
     * cache.put(idx, minCost);
     * return minCost;
     * }
     */
    public int minimizeCost(int k, int[] cost) {
        return minCostWithKStepsRecursion(cost, k, cost.length - 1);
    }


    private int minCostWithKStepsRecursion(int[] cost, int k, int idx) {
        if (idx == 0) return 0;
        if (cache.containsKey(idx)) return cache.get(idx);
        int minCost = Integer.MAX_VALUE;

        for (int i = 1; i <= k && idx - i >= 0; i++) {
            int cost1 = minCostWithKStepsRecursion(cost, k, idx - i) + Math.abs(cost[idx - i] - cost[idx]);
            minCost = Math.min(minCost, cost1);
        }
        cache.put(idx, minCost);
        return minCost;
    }


    public int minCostTabulation(int[] cost, int k) {
        int n = cost.length;
        int[] dp = new int[n];
        for (int i = 1; i < n; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j <= k && i - j >= 0; j++) {
                dp[i] = Math.min(dp[i], dp[i - j] + Math.abs(cost[i] - cost[i - j]));
            }
        }
        return dp[n - 1];
    }
}
