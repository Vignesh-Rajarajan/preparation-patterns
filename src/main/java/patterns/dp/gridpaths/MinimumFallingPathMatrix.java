package patterns.dp.gridpaths;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/minimum-falling-path-sum/
 */
/**
 * Problem: Minimum sum of a falling path that picks one element per row, moving to the same or an adjacent column.
 * https://leetcode.com/problems/minimum-falling-path-sum/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - From each cell of the first row recursively move to the next row in column j-1, j or j+1.
 *  - Add the cell values along the way.
 *  - At the last row return the value; take the minimum over all starts and moves.
 * Time: O(3^m * n), Space: O(m)
 * Why not enough: the best suffix from (i, j) is recomputed along many paths.
 *
 * Method: minFallingPathSum()   (In-place Tabulation)
 * Algorithm:
 *  - State: matrix[i][j] = min falling path sum ending at (i, j).
 *  - Base: first row unchanged.
 *  - Transition: matrix[i][j] += min(matrix[i-1][j-1], matrix[i-1][j], matrix[i-1][j+1]) within bounds.
 *  - Answer: min of the last row.
 * Time: O(m * n), Space: O(1)
 *
 * Method: minFallingPathSumRecursion()   (Memoization)
 * Algorithm:
 *  - State: cache[i][j] = min falling path sum ending at (i, j).
 *  - Base: column out of bounds returns MAX_VALUE; i == 0 returns matrix[0][j].
 *  - Transition: matrix[i][j] + min(rec(i-1, j), rec(i-1, j-1), rec(i-1, j+1)).
 *  - Answer: min of recursionUtil(m-1, j) over all columns j.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: Falling Path Sum II (no two adjacent rows may use the same column) needs the min and second min of each row to stay O(n^2).
 *  - minFallingPathSum mutates the input matrix; copy it or use a rolling row if the caller needs the original.
 *  - Pitfall: Integer.MAX_VALUE as an out-of-bounds sentinel can overflow when added to the cell value.
 *  - Edge case: a 1 x 1 matrix, and a single row where the answer is the smallest element.
 */
public class MinimumFallingPathMatrix {

    public static int minFallingPathSum(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        for (int i = 1; i < m; i += 1) {
            for (int j = 0; j < n; j += 1) {
                int min = matrix[i - 1][j];
                if (j > 0) {
                    min = Math.min(min, matrix[i - 1][j - 1]);
                }

                if (j < n - 1) {
                    min = Math.min(min, matrix[i - 1][j + 1]);
                }

                matrix[i][j] += min;
            }
        }

        return Arrays.stream(matrix[m - 1]).min().orElse(0);
    }

    public static void main(String[] args) {
        minFallingPathSum(new int[][]{{2, 1, 3},
                {6, 5, 4},
                {7, 8, 9}});
    }

    public int minFallingPathSumRecursion(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        Integer[][] cache = new Integer[m][n];
        int result = Integer.MAX_VALUE;
        // for each column in the last row, we compute the minimum falling path sum
        for (int j = 0; j < n; j++) {
            result = Math.min(result, recursionUtil(matrix, m - 1, j, cache));
        }

        return result;

    }

    int recursionUtil(int[][] matrix, int i, int j, Integer[][] cache) {
        if (j >= matrix[0].length || j < 0) {
            return Integer.MAX_VALUE;
        }

        if (i == 0) {
            return matrix[0][j];
        }

        if (cache[i][j] != null) {
            return cache[i][j];
        }

        int one = recursionUtil(matrix, i - 1, j, cache);
        int tow = recursionUtil(matrix, i - 1, j - 1, cache);
        int three = recursionUtil(matrix, i - 1, j + 1, cache);

        return cache[i][j] = Math.min(one, Math.min(tow, three)) + matrix[i][j];
    }
}
