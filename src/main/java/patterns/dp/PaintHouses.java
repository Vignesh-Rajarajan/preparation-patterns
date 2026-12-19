package patterns.dp;

/**
 * TODO
 * https://leetcode.com/problems/paint-house/
 */
/**
 * Problem: Minimum cost to paint all houses with 3 colours so no two adjacent houses share a colour.
 * https://leetcode.com/problems/paint-house/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively paint house 0 with each of the 3 colours.
 *  - For each next house try only the colours different from the previous house.
 *  - Add the cost and return the minimum total over all valid colourings.
 * Time: O(3 * 2^(n-1)), Space: O(n)
 * Why not enough: only (house index, previous colour) matters, so the same subproblems repeat.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: dp[i][c] = min cost to paint houses 0..i with house i painted colour c.
 *  - Base: dp[0][c] = costs[0][c].
 *  - Transition: dp[i][c] = costs[i][c] + min(dp[i-1][other two colours]).
 *  - Answer: min(dp[n-1][0], dp[n-1][1], dp[n-1][2]).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Space optimise: keep three rolling variables for the previous house (O(1) space).
 *  - Follow-up: Paint House II with k colours; use the min and second min of the previous row to stay O(n * k).
 *  - Follow-up: reconstruct the colour for each house by backtracking.
 *  - Edge cases: empty array returns 0; the code mutates nothing but assumes exactly 3 colours.
 */
public class PaintHouses {

    public int minCost(int[][] costs) {
        if (costs == null || costs.length == 0) return 0;
        // Assume all costs are positive
        int n = costs.length; // number of houses
        int[][] dp = new int[n][3];
        // Init
        dp[0][0] = costs[0][0];
        dp[0][1] = costs[0][1];
        dp[0][2] = costs[0][2];
        // DP
        for (int i = 1; i < n; ++i) {
            dp[i][0] = Math.min(dp[i - 1][1], dp[i - 1][2]) + costs[i][0];
            dp[i][1] = Math.min(dp[i - 1][0], dp[i - 1][2]) + costs[i][1];
            dp[i][2] = Math.min(dp[i - 1][0], dp[i - 1][1]) + costs[i][2];
        }
        return Math.min(dp[n - 1][0], Math.min(dp[n - 1][1], dp[n - 1][2]));
    }

}
