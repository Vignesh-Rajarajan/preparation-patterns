package patterns.graphs.bfscomponents;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/discuss/interview-question/347457/Amazon-or-OA-2019-or-Treasure-Island
 */
/**
 * https://leetcode.com/discuss/interview-question/347457/Amazon-or-OA-2019-or-Treasure-Island
 * Problem: Minimum steps from the top-left cell to the treasure 'X' in a grid where 'D' cells are blocked, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run DFS/backtracking from (0, 0) over cells that are not 'D' in 4 directions.
 *  - Keep a visited set for the current path and count steps.
 *  - Record the minimum steps whenever 'X' is reached.
 * Time: O(4^(m * n)), Space: O(m * n)
 * Why not enough: exponential; BFS gives the shortest path directly
 *
 * Approach 2: BFS
 * Algorithm:
 *  - Offer Point(0, 0, 0) into q and mark grid[0][0] = 'D' as visited.
 *  - Poll p and try the 4 DIRS to compute r, c.
 *  - If isSafe() and grid[r][c] == 'X', return p.steps + 1.
 *  - Otherwise mark grid[r][c] = 'D' and offer Point(r, c, p.steps + 1).
 *  - Return -1 if the queue empties.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - The start cell can itself be blocked: check it.
 *  - Mark visited when enqueuing to avoid duplicates.
 *  - Grid mutation is used for visited; copy it if the input must be preserved.
 *  - Multiple treasures: BFS returns the nearest.
 */
public class TreasureIsland {
    private static final int[][] DIRS = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };

    public static int minSteps(char[][] grid) {
        Queue<Point> q = new LinkedList<>();
        q.add(new Point(0, 0, 0));
        grid[0][0] = 'D';
        while (!q.isEmpty()) {
            Point p = q.poll();

            for (int[] dir : DIRS) {
                int r = p.r + dir[0];
                int c = p.c + dir[1];

                if (isSafe(grid, r, c)) {
                    if (grid[r][c] == 'X') {
                        return p.steps + 1;
                    }
                    grid[r][c] = 'D';
                    q.add(new Point(r, c, p.steps + 1));
                }
            }
        }
        return -1;
    }

    private static boolean isSafe(char[][] grid, int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] != 'D';
    }

    private static class Point {
        int r;
        int c;
        int steps;

        Point(int r, int c, int steps) {
            this.r = r;
            this.c = c;
            this.steps = steps;
        }

        public String toString() {
            return this.r + "-" + this.c;
        }
    }

    public static void main(String[] args) {

        char[][] grid = 
                {{'O', 'O', 'O', 'O'},
                {'D', 'O', 'D', 'O'},
                {'O', 'O', 'O', 'O'},
                {'X', 'D', 'D', 'O'}};


        System.out.println(minSteps(grid));
    }
}