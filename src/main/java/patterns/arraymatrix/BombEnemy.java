package patterns.arraymatrix;

/**
 * https://leetcode.com/problems/bomb-enemy/
 * Problem: Place one bomb on an empty cell ('0') of a grid so it kills the most enemies ('E') in its row and column until a wall ('W') blocks it.
 *
 * Approach 1: Brute Force (scan in 4 directions from every empty cell)
 * Algorithm:
 *  - Iterate over every cell (i, j) of the grid and only consider cells where grid[i][j] == '0'.
 *  - For each of the 4 directions in dirs, step x, y outward from (i, j) while inside the grid and grid[x][y] != 'W'.
 *  - Increment count whenever grid[x][y] == 'E'.
 *  - Keep the best count in max = Math.max(max, count) and return max.
 * Time: O(row * col * (row + col)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Optimised variant: keep running rowHits and colHits[] counts, recomputed only after a wall, giving O(row * col).
 *  - Bomb can only go on an empty cell: a 'E' or 'W' cell must never be chosen, and an all-wall or no-empty grid returns 0.
 *  - Empty grid or empty first row: guard grid[0].length; note the code treats the zero character '0' as empty, not the digit value.
 */
public class BombEnemy {

    private int row;
    private int col;
    private int max = 0;
    private int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};


    public int maxKilledEnemies(char[][] grid) {
        if (grid == null || grid.length == 0)
            return 0;
        row = grid.length;
        col = grid[0].length;
        for (int i = 0; i < row; i++)
            for (int j = 0; j < col; j++)
                if (grid[i][j] == '0')
                    max = Math.max(max, bfs(grid, i, j));
        return max;
    }

    private int bfs(char[][] grid, int i, int j) {
        int count = 0;
        for (int[] dir : dirs) {
            int x = i + dir[0];
            int y = j + dir[1];

            while (x < row && y < col && x >= 0 && y >= 0 && grid[x][y] != 'W') {
                if (grid[x][y] == 'E')
                    count++;
                x = x + dir[0];
                y = y + dir[1];
            }
        }
        return count;

    }
}
