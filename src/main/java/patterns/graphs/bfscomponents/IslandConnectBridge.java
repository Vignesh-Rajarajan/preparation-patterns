package patterns.graphs.bfscomponents;

import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/shortest-bridge/
/**
 * https://leetcode.com/problems/shortest-bridge/
 * Problem: Given a grid with exactly two islands, find the minimum number of 0s to flip to connect them.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find all cells of island A and island B with DFS/BFS.
 *  - For every pair (a in A, b in B) compute the Manhattan distance.
 *  - The answer is the minimum distance minus 1 (the number of 0s between them).
 * Time: O((m * n)^2), Space: O(m * n)
 * Why not enough: quadratic in the island sizes; BFS expanding from island A finds the answer in O(m * n)
 *
 * Approach 2: DFS + BFS
 * Algorithm:
 *  - Scan the grid for the first cell equal to 1 and call dfs() to mark the whole island as 2, adding its cells to queue q.
 *  - Run BFS from q level by level, expanding in 4 directions via direct[].
 *  - If a neighbor grid[nr][nc] == 1, the second island is reached, so return res.
 *  - If it is 0, mark it 2 and offer it to q.
 *  - Increment res after each level.
 * Time: O(N^2), Space: O(N^2)
 *
 * Follow-ups / Watch out:
 *  - Exactly two islands are guaranteed; ask what to do with more (BFS from one to the nearest other).
 *  - Islands are 4-directionally connected; diagonals do not join.
 *  - Mark the first island so BFS does not walk back into it.
 *  - Return the bridge cells? Keep parents during BFS.
 */
public class IslandConnectBridge {
    private int[][] direct = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int shortestBridge(int[][] grid) {
        int N = grid.length;
        Queue<int[]> q = new LinkedList<>();

        //The method starts by iterating through the grid to locate the first island.
        // Once a cell with a value of 1 is found, the dfs method is called to mark all cells of this island
        // as 2 and add their coordinates to a queue for further processing:
        outer:
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 1) {
                    dfs(grid, r, c, q);
                    break outer;
                }
            }
        }

        int res = 0;
        while (!q.isEmpty()) {
            for (int i = q.size(); i > 0; i--) {
                int[] cell = q.poll();
                int r = cell[0], c = cell[1];

                for (int[] d : direct) {
                    int nr = r + d[0], nc = c + d[1];

                    if (nr < 0 || nc < 0 || nr >= N || nc >= N) continue;
                    if (grid[nr][nc] == 1) return res;

                    if (grid[nr][nc] == 0) {
                        grid[nr][nc] = 2;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            res++;
        }
        return res;
    }

    private void dfs(int[][] grid, int r, int c, Queue<int[]> q) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid.length || grid[r][c] != 1)
            return;

        grid[r][c] = 2;
        q.offer(new int[]{r, c});
        for (int[] d : direct) {
            dfs(grid, r + d[0], c + d[1], q);
        }
    }
}
