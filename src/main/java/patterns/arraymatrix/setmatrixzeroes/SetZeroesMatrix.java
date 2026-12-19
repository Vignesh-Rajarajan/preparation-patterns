package patterns.arraymatrix.setmatrixzeroes;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/set-matrix-zeroes
 */
/**
 * Problem: If a cell in an m x n matrix is 0, set its entire row and column to 0.
 * https://leetcode.com/problems/set-matrix-zeroes
 *
 * Brute Force (all methods, not implemented here):
 *  - Scan the matrix; for every 0 found, record its (i, j) in a list.
 *  - For each recorded (i, j), set the whole row i and whole column j to 0.
 *  - Do not zero while scanning, otherwise newly created zeros cascade.
 *  - Time: O(m*n*(m+n)) worst case, Space: O(m*n) for the list
 *  - Why not enough: heavy time and space; marker arrays or in-place markers avoid it.
 *
 * Method: setZeroes()
 * Approach 1: In-Place Markers in First Row/Column
 * Algorithm:
 *  - Scan matrix; on a 0 at (i, j), set matrix[0][j] = 0 and matrix[i][0] = 0, noting firstRow/firstCol flags.
 *  - For i, j from 1, set matrix[i][j] = 0 if matrix[0][j] == 0 or matrix[i][0] == 0.
 *  - If firstRow is true, zero the first column.
 *  - If firstCol is true, Arrays.fill(matrix[0], 0).
 * Time: O(m*n), Space: O(1)
 *
 * Method: setZeroesExtraSpace()
 * Approach 2: Row/Column Marker Arrays
 * Algorithm:
 *  - Create row[] and col[] flag arrays.
 *  - Scan matrix and set row[i] = 1 and col[j] = 1 where matrix[i][j] == 0.
 *  - Scan again and set matrix[i][j] = 0 if row[i] == 1 or col[j] == 1.
 * Time: O(m*n), Space: O(m+n)
 *
 * Follow-ups / Watch out:
 *  - Zeroing while scanning cascades and wipes the whole matrix; always mark first, then apply.
 *  - Ordering in the in-place version: process the interior first, then the first row/column last, or the markers get destroyed.
 *  - Not a bug: the flags are named confusingly but used consistently (firstRow here means column 0 contains a 0 and is cleared in the column loop; firstCol means row 0 contains a 0 and is cleared with Arrays.fill); they are easy to mix up, so test with a zero only in row 0 and only in column 0.
 *  - Single row or single column matrices, and a zero at (0, 0), are the usual edge cases.
 */
public class SetZeroesMatrix {

    public void setZeroes(int[][] matrix) {
        boolean firstRow = false;
        boolean firstCol = false;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    /**
                     *
                     // Use first row and first column as markers.
                     // if matrix[i][j] = 0, mark respected row and col marker = 0; indicating
                     that later this respective row and col must be marked 0;
                     // And because you are altering first row and column,
                     you need to  have two variables to track their own status.
                     // So, for ex, if any one of the first row is 0, fr = 0,
                     and at the end set all first row to 0;

                     */
                    if (i == 0) firstCol = true;
                    if (j == 0) firstRow = true;
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[0][j] == 0 || matrix[i][0] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRow) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }
        if (firstCol) {
            Arrays.fill(matrix[0], 0);
        }
    }

    public void setZeroesExtraSpace(int[][] matrix){
        int[] row = new int[matrix.length];
        int[] col = new int[matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0){
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (row[i] == 1 || col[j] == 1) {
                    matrix[i][j] = 0;
                }
            }
        }

    }
}
