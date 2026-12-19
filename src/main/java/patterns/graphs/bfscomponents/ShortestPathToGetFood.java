package patterns.graphs.bfscomponents;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/shortest-path-to-get-food/
 *
 * You can save memory by changing the grid - when visiting a point, set it to X, so that "being an obstacle" it will not be visited again.
 */
/**
 * https://leetcode.com/problems/shortest-path-to-get-food/
 * Problem: Shortest number of steps from the start '*' to any food cell '#' in a grid with obstacles 'X', or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the start '*' and run DFS/backtracking over non-'X' cells in 4 directions.
 *  - Track the number of steps on the current path with a path-visited set.
 *  - Record the minimum steps whenever a '#' is reached; -1 if never.
 * Time: O(4^(m * n)), Space: O(m * n)
 * Why not enough: exponential; BFS reaches the nearest food first
 *
 * Approach 2: BFS
 * Algorithm:
 *  - Use findStart() to locate '*' and offer it into q; keep visited[][] and step = 0.
 *  - For each level, poll pos; if grid[x][y] == '#', return step.
 *  - For each dir in dirs, compute newX, newY.
 *  - If isValid() (in bounds, not 'X') and not visited, mark visited and offer it.
 *  - Increment step after each level; return -1 if food is unreachable.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Multiple food cells: BFS stops at the first, which is the nearest.
 *  - Food is unreachable behind walls: return -1.
 *  - Mutating the grid saves memory but ask before changing input.
 *  - Weighted cells would require Dijkstra.
 */
public class ShortestPathToGetFood {

    int[][] dirs = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public int getFood(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        q.add(findStart(grid));

        boolean[][] visited = new boolean[m][n];

        int step = 0;
        while (!q.isEmpty()) {
            int len = q.size();
            for (int i = 0; i < len; i++) {
                int[] pos = q.poll();

                int x = pos[0];
                int y = pos[1];

                if (grid[x][y] == '#') return step;

                for (int[] dir : dirs) {
                    int newX = x + dir[0];
                    int newY = y + dir[1];

                    if (isValid(grid, newX, newY) && !visited[newX][newY]) {
                        visited[newX][newY] = true;
                        q.offer(new int[]{newX, newY});
                    }
                }
            }
            step++;
        }

        return -1;
    }

    private int[] findStart(char[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '*') {
                    return new int[]{i, j};
                }
            }
        }
        throw new RuntimeException();
    }

    private boolean isValid(char[][] grid, int i, int j) {
        return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length && grid[i][j] != 'X';
    }
}
