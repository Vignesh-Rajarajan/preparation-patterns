package patterns.dp.gridpaths;

import java.util.Arrays;

//https://leetcode.com/problems/unique-paths-ii/
//https://leetcode.com/problems/unique-paths/
/**
 * Problem: Count unique paths from top-left to bottom-right moving right/down, with or without obstacles.
 * https://leetcode.com/problems/unique-paths/
 * https://leetcode.com/problems/unique-paths-ii/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From (0, 0) recursively move right or down.
 *  - A cell outside the grid or an obstacle contributes 0 paths.
 *  - Reaching the bottom-right cell contributes 1; sum the right and down counts.
 * Time: O(2^(m+n)), Space: O(m + n)
 * Why not enough: cells are reached via many paths; caching gives O(m * n).
 *
 * Method: uniquePathI()   (Tabulation)
 * Algorithm:
 *  - State: dp[i][j] = paths to (i, j); base: first row and column = 1.
 *  - Transition: dp[i][j] = dp[i-1][j] + dp[i][j-1].
 *  - Answer: dp[row-1][col-1].
 * Time: O(m * n), Space: O(m * n)
 *
 * Method: uniquePathII()   (Tabulation with obstacles)
 * Algorithm:
 *  - Base: first row/column are 1 until the first obstacle, 0 afterwards.
 *  - Transition: skip obstacle cells (stay 0); else dp[i][j] = dp[i-1][j] + dp[i][j-1].
 *  - Answer: dp[m-1][n-1].
 * Time: O(m * n), Space: O(m * n)
 *
 * Method: uniquePathSpaceOptimised() / uniquePathsWithObstaclesSpaceOptimised()   (Space-Optimised DP)
 * Algorithm:
 *  - Keep a single row dp[] (init 1, or dp[0] = 1 for obstacles).
 *  - Transition: dp[j] += dp[j-1]; with obstacles set dp[j] = 0 when row[j] == 1.
 *  - Answer: dp[n-1].
 * Time: O(m * n), Space: O(n)
 *
 * Method: uniquePathIRecursion() / uniquePathsWithObstaclesRecursion() / uniquePathsWithObstacles()   (Memoization)
 * Algorithm:
 *  - State: cache/dp[row][col] = paths to (or from) the cell.
 *  - Base: out of bounds or obstacle returns 0; target cell returns 1.
 *  - Transition: sum of the two neighbours (up + left, or right + down).
 *  - Answer: helper at the end cell (or start cell for the top-down variant).
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Without obstacles the answer is the combination C(m+n-2, m-1), O(min(m, n)) time and O(1) space.
 *  - Pitfall: if the start or end cell is an obstacle the answer is 0; initialising dp[0][0] = 1 blindly is wrong.
 *  - Watch int overflow for big grids (use long or modulo when the problem asks for it).
 *  - Follow-up: Unique Paths III (visit every cell exactly once) needs backtracking, not DP.
 */
public class UniquePath {
    Integer[][] cache;

    private static int uniquePathI(int row, int col) {
        int[][] dp = new int[row][col];
        for (int i = 0; i < col; i++) {
            dp[0][i] = 1;
        }
        for (int j = 0; j < row; j++) {
            dp[j][0] = 1;
        }
        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[row - 1][col - 1];
    }

    private static int uniquePathII(int[][] obstacleGrid) {
        if (obstacleGrid[0][0] == 1)
            return 0;
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            if (obstacleGrid[i][0] == 1) {
                dp[i][0] = 0;
                break;
            }
            dp[i][0] = 1;

        }

        for (int j = 0; j < n; j++) {
            if (obstacleGrid[0][j] == 1) {
                dp[0][j] = 0;
                break;
            }
            dp[0][j] = 1;

        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    continue;
                }
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];

    }

    int uniquePathSpaceOptimised(int m, int n) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (m == 1 || n == 1) {
            return 1;
        }
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }

    int uniquePathIRecursion(int row, int col) {
        Integer[][] cache = new Integer[row][col];
        return uniquePathIRecursionHelper(row - 1, col - 1, cache);
    }

    int uniquePathIRecursionHelper(int row, int col, Integer[][] cache) {
        if (row < 0 || col < 0) {
            return 0;
        }
        if (row == 0 || col == 0) {
            return 1;
        }

        if (cache[row][col] != null) {
            return cache[row][col];
        }
        int top = uniquePathIRecursionHelper(row - 1, col, cache);
        int left = uniquePathIRecursionHelper(row, col - 1, cache);
        cache[row][col] = top + left;
        return cache[row][col];

    }

    public int uniquePathsWithObstaclesRecursion(int[][] obstacleGrid) {
        if (obstacleGrid[0][0] == 1) return 0;
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        Integer[][] dp = new Integer[m][n];

        return recursionHelper(obstacleGrid, m - 1, n - 1, dp);
    }

    public int recursionHelper(int[][] obstacleGrid, int m, int n, Integer[][] dp) {
        if (m < 0 || n < 0 || obstacleGrid[m][n] == 1) return 0;
        if (m == 0 && n == 0) return 1; // only difference from uniquePathIRecursionHelper

        if (dp[m][n] != null) {
            return dp[m][n];
        }
        int up = recursionHelper(obstacleGrid, m - 1, n, dp);
        int left = recursionHelper(obstacleGrid, m, n - 1, dp);

        dp[m][n] = up + left;
        return up + left;
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        cache = new Integer[obstacleGrid.length][obstacleGrid[0].length];
        return recursionHelper(obstacleGrid, 0, 0);
    }

    public int recursionHelper(int[][] arr, int i, int j) {
        if (i < 0 || j < 0 || i >= arr.length || j >= arr[0].length || arr[i][j] == 1) return 0;
        if (i == arr.length - 1 && j == arr[0].length - 1) return 1;
        if (cache[i][j] != null) return cache[i][j];
        return cache[i][j] = recursionHelper(arr, i, j + 1) + recursionHelper(arr, i + 1, j);

    }

    public int uniquePathsWithObstaclesSpaceOptimised(int[][] obstacleGrid) {
        int width = obstacleGrid[0].length;
        int[] dp = new int[width];
        dp[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int j = 0; j < width; j++) {
                if (row[j] == 1)
                    dp[j] = 0;
                else if (j > 0)
                    dp[j] += dp[j - 1];
            }
        }
        return dp[width - 1];
    }
}
