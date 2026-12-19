package patterns.graphs.dfscomponents;

/**
 * https://leetcode.com/problems/number-of-closed-islands/
 */
/**
 * Problem: Count islands of land (0) that are completely surrounded by water (1) and do not touch the grid boundary.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every unvisited land cell, run a DFS/BFS to collect the whole island.
 *  - While exploring, check whether any cell of the island lies on the grid boundary.
 *  - Count the island only if none of its cells touch the boundary.
 * Time: O(m*n), Space: O(m*n)
 * Why not enough: not slower asymptotically, but needs per-island state; sinking border islands first is simpler and avoids the boundary flag.
 *
 * Approach 2: DFS Flood Fill
 * Algorithm:
 *  - Loop over the border cells; for each land cell (0) run dfs to mark it and its connected land as VISITED (2).
 *  - After this, any remaining 0 belongs to a closed island.
 *  - Scan the whole grid; at every cell with 0, run dfs to mark the island and increment result.
 *  - dfs stops on out-of-bounds, water (1) or VISITED cells and recurses in 4 directions.
 * Time: O(m*n), Space: O(m*n) recursion stack
 *
 * Follow-ups / Watch out:
 *  - Note land is 0 and water is 1 here (opposite of Number of Islands).
 *  - An island touching the border is never closed, even if it is surrounded on 3 sides.
 *  - A grid with fewer than 3 rows or columns has no closed island.
 *  - Recursive DFS can hit stack depth limits on big grids - mention an iterative stack or BFS.
 */
public class ClosedIsland {

    public int closedIsland(int[][] grid) {

        int VISITED = 2;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (i == 0 || j == 0 || i == grid.length - 1 || j == grid[0].length - 1) {
                    if (grid[i][j] == 0) {
                        dfs(grid, i, j, VISITED);
                    }
                }
            }
        }

        int result = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 0) {
                    dfs(grid, i, j, VISITED);
                    result++;
                }
            }
        }

        return result;
    }

    public void dfs(int[][] grid, int i, int j, int VISITED) {
        if (i < 0 || j < 0 || j >= grid[0].length || i >= grid.length) return;

        if (grid[i][j] == 1 || grid[i][j] == VISITED) return;

        grid[i][j] = VISITED;

        dfs(grid, i + 1, j, VISITED);
        dfs(grid, i, j + 1, VISITED);
        dfs(grid, i - 1, j, VISITED);
        dfs(grid, i, j - 1, VISITED);
    }
}
