package patterns.dp.gridpaths;

import java.util.Arrays;

/**
 * Freshworks interview question:
 *  Miner can start at any of the i,j in first column
 *  miner can move in right, right upper diagonal and right lower diagonal
 */
/**
 * Problem: Max gold a miner collects starting at any cell of the first column and moving right, right-up or right-down.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From each cell of the first column recursively move to the right, right-up or right-down neighbour.
 *  - Add the gold of each cell visited.
 *  - At the last column return the cell value; keep the maximum over all starting rows.
 * Time: O(m * 3^n), Space: O(n)
 * Why not enough: the best gold from a cell is recomputed through many paths.
 *
 * Approach 2: In-place Tabulation
 * Algorithm:
 *  - State: matrix[i][j] = max gold collected when the miner ends at cell (i, j).
 *  - Base: first column keeps its own values.
 *  - Transition: matrix[i][j] += max(left, leftUpperDiagonal, leftLowerDiagonal) from column j-1.
 *  - Answer: max value seen across all cells (tracked in result).
 * Time: O(m * n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The input matrix is modified in place; clone it if it must be preserved.
 *  - Follow-up: return the path by backtracking the max predecessor.
 *  - Pitfall: bounds checks for the top and bottom rows on diagonal moves.
 *  - Space optimise to two columns (O(m)).
 */
public class MaxGoldAMinerCanGet {

    public static int getMaxGoldMinerCanGet(int[][] matrix) {
        if (matrix.length == 0) return 0;

        int m = matrix.length;
        int n = matrix[0].length;
        int result = -1;
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < m; i++) {
                int left = matrix[i][j - 1];
                int leftUpperDiagonal = i - 1 >= 0 ? matrix[i - 1][j - 1] : 0;
                int leftLowerDiagonal = i + 1 < m ? matrix[i + 1][j - 1] : 0;

                matrix[i][j] = Math.max(left, Math.max(leftUpperDiagonal, leftLowerDiagonal)) + matrix[i][j];
                result = Math.max(result, matrix[i][j]);
            }
        }

        for (int[] ints : matrix) {
            System.out.println(Arrays.toString(ints));
        }

        return result;

    }

    public static void main(String[] args) {
        System.out.println(getMaxGoldMinerCanGet(new int[][]{{1, 3, 1, 5},
                {2, 2, 4, 1},
                {5, 0, 2, 3},
                {0, 6, 1, 2}}
        ));
        System.out.println(getMaxGoldMinerCanGet(new int[][]{{1, 3, 3},
                {2, 1, 4},
                {0, 6, 4}}
        ));
    }
}
