package patterns.dp.gridpaths;

/**
 * https://leetcode.com/problems/minimum-path-sum/
 * <p>
 * tricky recursion part
 */
/**
 * Problem: Minimum sum path from top-left to bottom-right of a grid moving only right or down.
 * https://leetcode.com/problems/minimum-path-sum/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From (0, 0) recursively move right or down.
 *  - Add grid[i][j] at each cell.
 *  - At the bottom-right cell return its value; otherwise return cell + min(right, down).
 * Time: O(2^(m+n)), Space: O(m + n)
 * Why not enough: cells are reached through many paths, so overlapping subproblems should be cached.
 *
 * Method: minPathSum1()   (In-place Tabulation)
 * Algorithm:
 *  - State: grid[i][j] = min path sum to reach (i, j).
 *  - Base: accumulate the first row and first column.
 *  - Transition: grid[i][j] = grid[i][j] + min(grid[i-1][j], grid[i][j-1]).
 *  - Answer: grid[m-1][n-1].
 * Time: O(m * n), Space: O(1)
 *
 * Method: minPathSum()   (Memoization)
 * Algorithm:
 *  - State: dp[row][col] = min path sum from (0, 0) to (row, col).
 *  - Base: out of bounds returns MAX_VALUE; (0, 0) returns grid[0][0].
 *  - Transition: grid[row][col] + min(rec(row-1, col), rec(row, col-1)).
 *  - Answer: recursionUtil(grid, m-1, n-1, dp).
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - minPathSum1 mutates the input grid; mention it, or use a 1D array to avoid modifying the input (O(n) space).
 *  - Follow-up: reconstruct the path by backtracking from (m-1, n-1) using the smaller predecessor.
 *  - Pitfall: the memoised version returns Integer.MAX_VALUE out of bounds, so adding to it can overflow; it is safe only because min() filters it.
 *  - Variants: allow diagonal moves, or negative weights (then plain DP still works because the graph is a DAG).
 */
public class MinCostPath {

    public static void main(String args[]) {
        MinCostPath mcp = new MinCostPath();
        int[][] cost = {{1, 2, 3}, {4, 8, 2}, {1, 5, 3}, {6, 2, 9}};
        int result = mcp.minPathSum1(cost);
        System.out.println(result);
    }

    public int minPathSum1(int[][] grid) {

        for (int i = 1; i < grid.length; i++) {
            grid[i][0] += grid[i - 1][0];
        }

        for (int j = 1; j < grid[0].length; j++) {
            grid[0][j] += grid[0][j - 1];
        }
        for (int i = 1; i < grid.length; i++) {
            for (int j = 1; j < grid[0].length; j++) {
                grid[i][j] = Math.min(grid[i][j] + grid[i - 1][j], grid[i][j] + grid[i][j - 1]);
            }
        }
        return grid[grid.length - 1][grid[0].length - 1];
    }

    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        Integer[][] dp = new Integer[m][n];
        return recursionUtil(grid, m - 1, n - 1, dp);
    }

    private int recursionUtil(int[][] grid, int row, int col, Integer[][] dp) {
        if (row < 0 || col < 0) return Integer.MAX_VALUE;
        if (row == 0 && col == 0) return grid[0][0];
        if (dp[row][col] != null) return dp[row][col];

        int minSum = grid[row][col] + Math.min(
                recursionUtil(grid, row - 1, col, dp),
                recursionUtil(grid, row, col - 1, dp)
        );

        return dp[row][col] = minSum;
    }
}