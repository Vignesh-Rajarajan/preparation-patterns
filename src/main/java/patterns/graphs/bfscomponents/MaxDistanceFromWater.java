package patterns.graphs.bfscomponents;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/as-far-from-land-as-possible
 */
/**
 * https://leetcode.com/problems/as-far-from-land-as-possible
 * Problem: Find the water cell whose distance to the nearest land is maximum, or -1 if no water/land.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each water cell (i, j), scan every land cell (x, y).
 *  - Compute |i - x| + |j - y| and keep the smallest value for that cell.
 *  - Return the largest of those smallest values; -1 if there is no water or no land.
 * Time: O((m * n)^2), Space: O(1)
 * Why not enough: pairs of cells are too slow; multi-source BFS is O(m * n)
 *
 * Approach 2: Multi-source BFS (in-place marking)
 * Algorithm:
 *  - Offer all cells with grid[i][j] == 1 into queue; return -1 if queue is empty or size == m * n.
 *  - Process the queue level by level, checking 4 neighbors using dirs.
 *  - If grid[x][y] == 0, set it to 1 (visited) and offer it.
 *  - Increment max after each level.
 *  - Return max - 1 since the last level adds no new cells.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - All land or all water returns -1.
 *  - The grid is overwritten in place; ask whether mutating the input is allowed, else use visited[][].
 *  - Distance is Manhattan, which equals 4-direction BFS levels.
 *  - The last BFS level adds nothing, hence max - 1.
 */
public class MaxDistanceFromWater {

    public int maxDistance(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) queue.offer(new int[]{i, j});
            }
        }
        if (queue.isEmpty() || queue.size() == m * n) return -1;
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int max = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] point = queue.poll();
                for (int[] dir : dirs) {
                    int x = point[0] + dir[0];
                    int y = point[1] + dir[1];
                    if (x >= 0 && y >= 0 && x < m && y < n && grid[x][y] == 0) {
                        grid[x][y] = 1;// convert to mark as visited
                        queue.offer(new int[]{x, y});
                    }
                }
            }
            max++;
        }
        return max - 1;
    }
}
