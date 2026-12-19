package patterns.graphs.bfscomponents;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 */
/**
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 * Problem: Length of the shortest 8-directional clear path from top-left to bottom-right of a binary grid, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run DFS/backtracking from (0, 0) in all 8 directions over cells equal to 0.
 *  - Track the path length and keep a visited set for the current path.
 *  - Record the minimum length whenever (m - 1, n - 1) is reached.
 * Time: O(8^(m * n)), Space: O(m * n)
 * Why not enough: exponential; BFS finds the shortest path the first time the target is reached
 *
 * Approach 2: Level-order BFS
 * Algorithm:
 *  - Return -1 if grid[0][0] or grid[m - 1][n - 1] is 1.
 *  - Offer {0, 0} into queue and mark visited[0][0]; steps = 0.
 *  - Poll temp per level; if it is the bottom-right cell, return steps + 1.
 *  - For each of the 8 dirs, skip out-of-bounds, visited or blocked cells; else mark visited and offer.
 *  - Increment steps after each level; return -1 if the queue empties.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Length counts cells, not edges (hence steps + 1).
 *  - Blocked start or end returns -1 immediately.
 *  - A* with a Chebyshev heuristic helps on very large grids.
 *  - Return the path itself? Store a parent per cell.
 */
public class ShortestPathBinaryMatrix {
    public int shortestPathBinaryMatrix(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        if (grid[0][0] == 1 || grid[m - 1][n - 1] == 1) {
            return -1;
        }
        int[][] dirs = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0});
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        visited[0][0] = true;
        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int[] temp = queue.poll();
                if (temp[0] == grid.length - 1 && temp[1] == grid[0].length - 1) return steps + 1;
                for (int[] dir : dirs) {

                    int newX = temp[0] + dir[0];
                    int newY = temp[1] + dir[1];

                    if (newX < 0 || newY < 0 || newX >= grid.length || newY >= grid[0].length || visited[newX][newY] || grid[newX][newY] == 1) {
                        continue;
                    }

                    visited[newX][newY] = true;

                    queue.offer(new int[]{newX, newY});
                }
            }

            steps++;
        }

        return -1;
    }
}
