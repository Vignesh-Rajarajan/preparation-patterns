package patterns.dp.gridpaths;

// https://leetcode.com/problems/count-square-submatrices-with-all-ones/
/**
 * Problem: Count all square submatrices that contain only 1s.
 * https://leetcode.com/problems/count-square-submatrices-with-all-ones/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every cell and every side length k check whether the k x k block starting there is all 1s.
 *  - Each valid (cell, k) is one square.
 *  - Sum the count over all cells.
 * Time: O(m * n * min(m, n)^3) naive check, Space: O(1)
 * Why not enough: dp[i][j] already equals the number of squares ending at (i, j), removing the repeated checks.
 *
 * Approach 2: Tabulation
 * Algorithm:
 *  - State: dp[i][j] = side of the largest all-1 square ending at (i, j) (= number of squares ending there).
 *  - Base: first row and column dp = matrix value; add them to ans.
 *  - Transition: if matrix[i][j] == 1, dp[i][j] = 1 + min(dp[i][j-1], dp[i-1][j], dp[i-1][j-1]).
 *  - Answer: ans = sum of all dp[i][j].
 * Time: O(n * m), Space: O(n * m)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: the answer is the SUM of all dp values, unlike Maximal Square where only the maximum counts.
 *  - Uses an extra dp table of the same size; the input is not modified.
 *  - Space optimise to one row plus a diagonal variable.
 *  - Edge case: empty matrix.
 */
public class CountSquares {
    public int countSquares(int[][] matrix) {
        // Get dimensions of the matrix
        int n = matrix.length;    // number of rows
        int m = matrix[0].length; // number of columns

        // Create a DP table with same dimensions as matrix
        int[][] dp = new int[n][m];

        // Variable to store total count of squares
        int ans = 0;

        // Initialize first column of DP table
        for (int i = 0; i < n; i++) {
            dp[i][0] = matrix[i][0];
            ans += dp[i][0];
        }

        // Initialize first row of DP table
        for (int j = 1; j < m; j++) {
            dp[0][j] = matrix[0][j];
            ans += dp[0][j];
        }

        // Fill the DP table for remaining cells
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (matrix[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(Math.min(dp[i][j - 1], dp[i - 1][j]), dp[i - 1][j - 1]);
                }
                ans += dp[i][j];
            }
        }

        return ans;
    }
}
