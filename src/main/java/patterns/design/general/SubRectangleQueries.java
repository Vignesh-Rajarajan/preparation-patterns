package patterns.design.general;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/subrectangle-queries/
 */
/**
 * https://leetcode.com/problems/subrectangle-queries/
 * Problem: Design a rectangle supporting updateSubrectangle and getValue.
 *
 * Approach 1: Brute Force - Update Every Cell (not implemented here)
 * Algorithm:
 *  - Keep the matrix.
 *  - updateSubrectangle: loop over rows row1..row2 and columns col1..col2 and assign newValue.
 *  - getValue(row, col): return rec[row][col].
 * Time: update O(rows * cols), getValue O(1), Space: O(1) extra
 * Why not enough: updates are expensive for big rectangles.
 *
 * Approach 2: Lazy Update Log
 * Algorithm:
 *  - Store the original rec and a list of updates [row1, col1, row2, col2, newValue].
 *  - updateSubrectangle(): just append the update array to list.
 *  - getValue(row, col): start with result = rec[row][col].
 *  - Scan list in insertion order; whenever (row, col) lies inside an update rectangle, set result = arr[4] so the latest update wins.
 * Time: update O(1), getValue O(u), Space: O(u)
 *
 * Follow-ups / Watch out:
 *  - Trade-off: lazy log is O(1) update/O(u) query; eager update is O(area)/O(1) query - choose by read/write ratio.
 *  - Scan the log from newest to oldest and stop at the first match to shorten queries.
 *  - Periodically compact the log (apply it to the matrix) when it grows large.
 *  - Rectangle bounds are inclusive.
 */
public class SubRectangleQueries {


    private int[][] rec = null;
    private List<int[]> list = null;

    public SubRectangleQueries(int[][] rectangle) {
        rec = rectangle;
        list = new ArrayList<>();

    }

    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        int[] arr = new int[]{row1, col1, row2, col2, newValue};
        list.add(arr);
    }

    public int getValue(int row, int col) {
        int result = rec[row][col];

        for (int[] arr : list) {
            if (row >= arr[0] && row <= arr[2] && col <= arr[3] && col >= arr[1]) {
                result = arr[4];
            }
        }

        return result;
    }
}
