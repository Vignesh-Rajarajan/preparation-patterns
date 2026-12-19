package patterns.graphs.dfscomponents;

import java.util.HashSet;
import java.util.Set;

// https://leetcode.com/problems/number-of-distinct-islands/
//How many distinct (unique shape) islands are there?
/**
 * https://leetcode.com/problems/number-of-distinct-islands/
 * Problem: Count the islands that have a distinct shape (ignoring translation).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Collect every island as a set of absolute coordinates.
 *  - Compare each pair of islands: translate one so its top-left cell matches and test if cell sets are equal.
 *  - Count the islands that are not equal to any earlier island.
 * Time: O(k^2 * s) for k islands of size s, Space: O(m*n)
 * Why not enough: pairwise comparison is slow; hashing a normalised shape signature compares in O(1).
 *
 * Approach 2: DFS with shape signature
 * Algorithm:
 *  - Scan the grid for unvisited land cells (grid[i][j] == 1).
 *  - Run dfs from (i, j), appending the relative offset (r - startR, c - startC) of each cell to shape.
 *  - Recurse in 4 directions, marking visited.
 *  - Add shape.toString() to the distinctShapes set and return its size.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - Normalise by the starting cell offset, so the same shape in different places is equal.
 *  - Rotations/reflections are NOT the same here; the follow-up (Distinct Islands II) needs 8 canonical forms.
 *  - Path signature must record backtracking (or use relative offsets with a delimiter) - otherwise different shapes can produce the same string.
 *  - Order of DFS direction exploration must stay fixed for the signature to be consistent.
 */
public class NumberOfDistinctIsland {
    class Solution {
        public int numDistinctIslands(int[][] grid) {
            Set<String> distinctShapes = new HashSet<>();
            int m = grid.length;
            int n = grid[0].length;
            boolean[][] visited = new boolean[m][n];

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    // Found a new island
                    if (grid[i][j] == 1 && !visited[i][j]) {
                        StringBuilder shape = new StringBuilder();
                        // Pass the start coordinates (i, j) to calculate relative offsets
                        dfs(grid, i, j, i, j, visited, shape);
                        distinctShapes.add(shape.toString());
                    }
                }
            }
            return distinctShapes.size();
        }

        private void dfs(int[][] grid, int r, int c, int startR, int startC, boolean[][] visited, StringBuilder shape) {
            int m = grid.length;
            int n = grid[0].length;

            if (r < 0 || c < 0 || r >= m || c >= n || grid[r][c] == 0 || visited[r][c]) {
                return;
            }

            visited[r][c] = true;

            // Record relative position: "rowOffset,colOffset"
            // This makes the shape identical regardless of where it is on the map
            //Imagine an island at (10, 10) and another identical island at (50, 50).
            //Island 1: Starts at (10,10).
            //It has a block at (10,11). Relative pos: (10-10, 11-10) = (0, 1).
            //Island 2: Starts at (50,50).
            //It has a block at (50,51). Relative pos: (50-50, 51-50) = (0, 1).
            //The string signature for both will be identical (e.g., "0,0|0,1|..."), so the HashSet will only count them once.
            shape.append((r - startR) + "," + (c - startC) + "|");

            dfs(grid, r + 1, c, startR, startC, visited, shape);
            dfs(grid, r - 1, c, startR, startC, visited, shape);
            dfs(grid, r, c + 1, startR, startC, visited, shape);
            dfs(grid, r, c - 1, startR, startC, visited, shape);
        }
    }
}
