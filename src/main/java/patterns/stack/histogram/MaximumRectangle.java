package patterns.stack.histogram;


import java.util.Arrays;

import static patterns.stack.histogram.MaxHistogram.largestRectangleArea;

/**
 * At every row the height and area of rectangle varies, if the last row(base) is having a zero value
 * then that portion have to be avoided, this is the reason we take maxHistogram after every row
 * <p>
 * matrix
 * 0 0 0 1 0 0 0
 * 0 0 1 1 1 0 0
 * 0 1 1 1 1 1 0
 * <p>
 * height
 * 0 0 0 1 0 0 0
 * 0 0 1 2 1 0 0
 * 0 1 2 3 2 1 0
 */
/**
 * https://www.youtube.com/watch?v=-FgseNO-6Gk
 *
 * Problem: Largest rectangle of 1s in a binary matrix.
 *
 * Method: maximalRectangleBruteForce()
 * Approach 1: Brute Force
 * Algorithm:
 *  - For every cell (row, col) holding '1', set rightMostCol = colLength - 1.
 *  - For each r1 from row down, scan c1 from col to rightMostCol.
 *  - On a '0', set rightMostCol = c1 - 1 and break.
 *  - Otherwise maxA = Math.max(maxA, (r1 - row + 1) * (c1 - col + 1)).
 * Time: O(m^2 * n^2), Space: O(1)
 *
 * Method: maximalRectangle()
 * Approach 2: Histogram per Row + Monotonic Stack
 * Algorithm:
 *  - Build hist[i][j]: consecutive 1s ending at row i (0 if matrix[i][j] is not '1').
 *  - Treat each row of hist as a histogram.
 *  - Compute largestRectangleArea(hist[i]) for each row.
 *  - Keep the maximum as result.
 * Time: O(m * n), Space: O(m * n)
 *
 * Follow-ups / Watch out:
 *  - Matrix contains chars "0" and "1", not ints; comparing with 1 is a common bug.
 *  - Empty matrix or empty row returns 0.
 *  - The histogram can be reused row by row in O(n) space.
 *  - Maximal square is a different problem (DP on min of three neighbours).
 */
public class MaximumRectangle {

    public static int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] hist = new int[m][n];
        int result = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == '1') {
                    // If the current cell is '1', add to the height from the previous row
                    hist[i][j] = (i == 0) ? 1 : hist[i - 1][j] + 1;
                } else {
                    // If the current cell is '0', reset the height to 0
                    hist[i][j] = 0;
                }
            }
            result = Math.max(result,largestRectangleArea(hist[i]));
        }

        return result;
    }

    public static void main(String[] args) {
        maximalRectangle(new char[][]{{'1', '0', '1', '0', '0'},
                {'1', '0', '1', '1', '1'},
                {'1', '1', '1', '1', '1'},
                {'1', '0', '0', '1', '0'}});
    }

    /**
     * https://www.youtube.com/watch?v=-FgseNO-6Gk
     */
    public int maximalRectangleBruteForce(char[][] matrix) {
        int rowLength = matrix.length;
        if (rowLength == 0) return 0;
        int colLength = matrix[0].length;
        if (colLength == 0) return 0;

        int maxA = Integer.MIN_VALUE;

        for (int row = 0; row < rowLength; row++) {
            for (int col = 0; col < colLength; col++) {
                if (matrix[row][col] == '0') continue;
                // consider the rectangle whose upper left corner is at [r, c]:

                int rightMostCol = colLength - 1;// the right most column that we should check, initially it's w-1

                // iterate from i,j till row and col end
                for (int r1 = row; r1 < rowLength; r1++) {
                    for (int c1 = col; c1 <= rightMostCol; c1++) {

                        if (matrix[r1][c1] == '0') {
                            rightMostCol = c1 - 1; // update the rightMostCol when we encounter '0', no use in proceeding after
                            break; // go to next row
                        }
                        // r1 - row + 1, c1 - col + 1 are rectangle size relative to i,j where the inner loop started
                        maxA = Math.max(maxA, (r1 - row + 1) * (c1 - col + 1)); //
                    }
                }
            }
        }

        return Math.max(maxA, 0);
    }

}
