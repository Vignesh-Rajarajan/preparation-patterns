package patterns.arraymatrix.frequencymap;

//https://leetcode.com/problems/count-servers-that-communicate
/**
 * https://leetcode.com/problems/count-servers-that-communicate
 * Problem: Count servers (cells with 1) that share a row or column with at least one other server.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every cell with a server, scan its entire row for another 1.
 *  - If none, scan its entire column.
 *  - Count the server if either scan finds another.
 * Time: O(rows * cols * (rows + cols)), Space: O(1)
 * Why not enough: repeats row/column scans for every server; precomputed counts avoid it.
 *
 * Approach 2: Row and Column Counts
 * Algorithm:
 *  - Iterate the grid and for every grid[i][j] == 1 do rowCount[i]++ and colCount[j]++.
 *  - Iterate the grid again.
 *  - Increment result for each server where rowCount[i] > 1 or colCount[j] > 1.
 *  - Return result.
 * Time: O(rows * cols), Space: O(rows + cols)
 *
 * Follow-ups / Watch out:
 *  - Alternative: union find or DFS if communicating is transitive (connected components) instead of direct.
 *  - A lone server (row count 1 and column count 1) must not be counted.
 *  - Empty grid and grid with 0 servers return 0.
 */
public class CommunicatingServers {
    public int countServers(int[][] grid) {
        int result = 0;
        int[] rowCount = new int[grid.length];
        int[] colCount = new int[grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    rowCount[i]++;
                    colCount[j]++;
                }
            }
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && (rowCount[i] > 1 || colCount[j] > 1)) {
                    result++;
                }
            }
        }

        return result;

    }
}
