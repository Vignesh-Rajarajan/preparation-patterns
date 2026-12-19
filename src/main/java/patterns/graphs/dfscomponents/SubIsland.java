package patterns.graphs.dfscomponents;

//https://leetcode.com/problems/count-sub-islands/
//tricky
/**
 * https://leetcode.com/problems/count-sub-islands/
 * Problem: Count islands in grid2 that are entirely contained in land cells of grid1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find every island of grid2 as a list of cells with DFS/BFS.
 *  - For each island, check every one of its cells against grid1.
 *  - Count the island if all its cells are land in grid1.
 * Time: O(m*n), Space: O(m*n)
 * Why not enough: same complexity but needs two passes and cell storage; the single DFS with the &= flag here is leaner.
 *
 * Approach 2: DFS Flood Fill
 * Algorithm:
 *  - For each land cell in grid2 call dfs(grid2, i, j, grid1); increment result when it returns true.
 *  - In dfs, out of bounds or water returns true (no violation).
 *  - Set result = grid1[i][j] == 1 and sink the cell (grid2[i][j] = 0).
 *  - Visit 4 neighbours with result &= dfs(...), so one failing cell fails the island while the whole island is still sunk.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Do not short-circuit the recursion on the first failed cell (a && b stops early) - the rest of the island must still be sunk or it is counted again.
 *  - grid1 and grid2 have the same dimensions.
 *  - Grid2 is mutated; use a visited matrix if mutation is not allowed.
 *  - Large islands can overflow the recursive stack.
 */
public class SubIsland {
    int[][] dirs = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int result = 0;

        for (int i = 0; i < grid2.length; i++) {
            for (int j = 0; j < grid2[0].length; j++) {
                if (grid2[i][j] == 1) {
                    if (dfs(grid2, i, j, grid1)) {
                        result++;
                    }
                }
            }
        }

        return result;
    }

    public boolean dfs(int[][] grid2, int i, int j, int[][] grid1) {
        // Base case: out of bounds or water (0) → return true
        //If we're out of bounds or hit water (0), it doesn't hurt the sub-island condition.
        //So we return true — "this direction is fine".
        if (i < 0 || j < 0 || i >= grid2.length || j >= grid2[0].length || grid2[i][j] == 0) {
            return true;
        }

        // If grid1[i][j] is not 1, then this cell is NOT part of an island in grid1
        // So this island can't be a sub-island
        //So the whole island cannot be a sub-island → mark result = false.
        //But note: we don’t return immediately — we still need to flood-fill and mark visited to avoid revisiting this island later.
        boolean result = grid1[i][j] == 1;
        // Mark current cell as visited (set to 0)
        grid2[i][j] = 0;

        // Recursively check all 4 neighbors
        for (int[] d : dirs) {
            //Even if one cell in the island fails the sub-island condition (grid1[i][j] != 1), the whole island fails.
            //The &= (logical AND) propagates failure: one false makes the whole DFS return false.
            result &= dfs(grid2, i + d[0], j + d[1], grid1);
        }

        return result;
    }
}
