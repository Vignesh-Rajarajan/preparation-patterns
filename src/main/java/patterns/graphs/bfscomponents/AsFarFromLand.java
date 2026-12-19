package patterns.graphs.bfscomponents;

import java.util.*;

// https://leetcode.com/problems/as-far-from-land-as-possible/
/**
 * https://leetcode.com/problems/as-far-from-land-as-possible/
 * Problem: In an n x n grid of land (1) and water (0), find the water cell farthest (Manhattan) from any land, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each water cell (i, j), scan every land cell (x, y) in the grid.
 *  - Compute the Manhattan distance |i - x| + |j - y| and keep the minimum for that water cell.
 *  - Track the maximum of these minimums over all water cells.
 *  - Return -1 if there is no water or no land.
 * Time: O(n^4), Space: O(1)
 * Why not enough: quadratic pairs of cells; multi-source BFS needs only O(n^2)
 *
 * Approach 2: Multi-source BFS
 * Algorithm:
 *  - Offer every land cell into queue and mark it in visited[][].
 *  - Return -1 if queue is empty or queue.size() == n * n (no water / no land).
 *  - Process the queue level by level, expanding each cell in 4 directions to unvisited cells.
 *  - Mark each new cell visited and offer it; increment distance after each level.
 *  - The last level's distance (starting at -1) is the answer.
 * Time: O(n^2), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - All water or all land must return -1.
 *  - Distance is Manhattan (4-direction BFS gives the same result), not Euclidean.
 *  - Seed the queue with all land at once; a BFS per land cell is too slow.
 *  - Need the farthest cell's coordinates? Remember the last polled cell.
 */
public class AsFarFromLand {

    public int maxDistance(int[][] grid) {
        int n = grid.length;
        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        // Add all land cells to queue
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;
                }
            }
        }

        // If no land or all land, return -1
        if (queue.isEmpty() || queue.size() == n * n) {
            return -1;
        }

        int distance = -1;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int r = cell[0], c = cell[1];
                for (int[] dir : directions) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if (nr >= 0 && nc >= 0 && nr < n && nc < n && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            distance++;
        }

        return distance; // This is the correct maximum distance
    }
}
