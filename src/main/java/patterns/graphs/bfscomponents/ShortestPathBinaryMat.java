package patterns.graphs.bfscomponents;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

//https://leetcode.com/problems/shortest-path-in-binary-matrix/
/**
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 * Problem: Length of the shortest 8-directional clear path from top-left to bottom-right of a binary grid, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run DFS/backtracking from (0, 0) in all 8 directions over cells equal to 0.
 *  - Track the path length and visit each cell only on the current path.
 *  - Record the minimum length whenever (m - 1, n - 1) is reached.
 * Time: O(8^(m * n)), Space: O(m * n)
 * Why not enough: exponential; BFS finds the shortest path the first time the target is reached
 *
 * Approach 2: BFS with distance in queue
 * Algorithm:
 *  - Return -1 if grid is empty or grid[0][0] == 1; return 1 for a 1x1 grid.
 *  - Offer {0, 0, 1} into queue (x, y, weight).
 *  - Poll curNode and try the 8 directions in dirs; skip out-of-bounds or non-zero cells.
 *  - If the neighbor is (m - 1, n - 1), return weight + 1.
 *  - Otherwise mark grid[newX][newY] = -1 as visited and offer {newX, newY, weight + 1}.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Both start and end must be 0, else -1.
 *  - A 1x1 grid with 0 returns 1 (length counts cells).
 *  - Mark visited when enqueuing, not when polling, to avoid duplicates.
 *  - Weighted cells would need Dijkstra instead of BFS.
 */
public class ShortestPathBinaryMat {

    public int shortestPathBinaryMatrix(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0 || grid[0][0] == 1) {
            return -1;
        }

        int m = grid.length;
        int n = grid[0].length;
        if (m == 1 && n == 1) {
            return 1;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, 1});
        int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};
        while (!queue.isEmpty()) {
            int[] curNode = queue.poll();
            int x = curNode[0];
            int y = curNode[1];
            int weight = curNode[2];
            for (int[] dir : dirs) {
                int newX = x + dir[0];
                int newY = y + dir[1];

                if (newX < 0 || newX >= m || newY < 0 || newY >= n || grid[newX][newY] != 0) {
                    continue;
                }
                if (newX == m - 1 && newY == n - 1 && grid[newX][newY] == 0) {
                    return weight + 1;
                }
                grid[newX][newY] = -1;
                queue.offer(new int[]{newX, newY, weight + 1});
            }
        }

        return -1;
    }
}
