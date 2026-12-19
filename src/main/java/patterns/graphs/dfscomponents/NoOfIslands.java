package patterns.graphs.dfscomponents;

import java.util.ArrayDeque;
import java.util.Queue;
// https://leetcode.com/problems/number-of-islands/
/**
 * https://leetcode.com/problems/number-of-islands/
 * Problem: Count the number of islands ('1' groups connected 4-directionally) in a grid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a visited matrix and count variable.
 *  - For every unvisited land cell, increment count and repeatedly scan the grid, marking land cells adjacent to marked cells until no change.
 *  - Return count.
 * Time: O((m*n)^2) worst case, Space: O(m*n)
 * Why not enough: repeated rescans; a BFS/DFS flood fill visits each cell once.
 *
 * Approach 2: BFS Flood Fill
 * Algorithm:
 *  - Scan every cell; when grid[i][j] == '1' call bfsUtil and increment result.
 *  - bfsUtil marks the start cell '0' and offers a Pair to the queue.
 *  - Poll a Pair and for each of the 4 directions check isvalid(); valid cells are set to '0' and enqueued.
 *  - Repeat until the queue is empty, which sinks the whole island.
 * Time: O(m*n), Space: O(min(m, n)) for the queue
 *
 * Follow-ups / Watch out:
 *  - This version mutates the input grid (sinks land to '0'); ask whether the input may be modified, otherwise use a visited array.
 *  - Only 4-directional connectivity; with diagonals use 8 directions.
 *  - For a stream of land additions (Islands II) switch to Union Find.
 *  - Empty grid or grid with a single row/column must be handled.
 */
class NoOfIslands {
    private class Pair {
        int x;
        int y;

        Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public int numIslands(char[][] grid) {
        int result = 0;
        //i-1,j  i+1,j  i,j-1  j,j+1
        int[][] directions = new int[][] { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    bfsUtil(grid, i, j, directions);
                    result++;
                }

            }
        }
        return result;
    }

    public void bfsUtil(char[][] grid, int i, int j, int[][] directions) {
        grid[i][j] = '0';
        Pair root = new Pair(i, j);

        Queue<Pair> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            Pair temp = queue.poll();
            for (int[] dir : directions) {

                int x = temp.x + dir[0];
                int y = temp.y + dir[1];
                if (isvalid(grid, x, y)) {
                    grid[x][y] = '0';
                    queue.offer(new Pair(x, y));
                }
            }
        }
    }

    public boolean isvalid(char[][] grid, int x, int y) {
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length || grid[x][y] == '0') {
            return false;
        }
        return true;
    }
}