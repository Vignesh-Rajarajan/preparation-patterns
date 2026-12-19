package patterns.binarysearch.sortedarray;

import java.util.List;

/**
 * A binary matrix means that all elements are 0 or 1. For each individual row of the matrix, this row is sorted in non-decreasing order.
 * <p>
 * Given a row-sorted binary matrix binaryMatrix, return leftmost column index(0-indexed) with at least a 1 in it. If such index doesn’t exist, return -1.
 * <p>
 * You can’t access the Binary Matrix directly.  You may only access the matrix using a BinaryMatrix interface:
 * <p>
 * BinaryMatrix.get(row, col) returns the element of the matrix at index (row, col) (0-indexed).
 * BinaryMatrix.dimensions() returns a list of 2 elements [rows, cols], which means the matrix is rows * cols.
 * Submissions making more than 1000 calls to BinaryMatrix.get will be judged Wrong Answer.
 * Also, any solutions that attempt to circumvent the judge will result in disqualification
 */
interface BinaryMatrix {
    public int get(int row, int col);

    public List<Integer> dimensions();
}

/**
 * Problem: In a row-sorted binary matrix, find the leftmost column containing a 1, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each column from 0 to m-1, scan every row from 0 to n-1.
 *  - Call binaryMatrix.get(row, col) for each cell.
 *  - Return the first column that contains a 1.
 *  - If no column has a 1, return -1.
 * Time: O(n * m), Space: O(1)
 * Why not enough: it makes up to n * m get() calls, above the 1000-call judge limit.
 *
 * Approach 2: Staircase Walk (Two Pointers)
 * Algorithm:
 *  - Read n rows and m columns from dimensions(); start at i = 0, j = m - 1.
 *  - If get(i, j) == 0, move down with i++.
 *  - Otherwise record leftMostOne = j and move left with j--.
 *  - Stop when i == n or j < 0; return leftMostOne.
 * Time: O(n + m), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Alternative: binary search each row for its first 1 and take the minimum column, O(n log m) calls; compare with the O(n + m) staircase.
 *  - Cases: no 1 in the matrix returns -1, a single row or column, an all-ones matrix returns 0.
 *  - Keep the number of get() calls within the limit; avoid calling get twice for the same cell.
 */
public class LeftMostColumnWithOne {

    /**
     * tricky binary search
     *
     */
    public int leftMostColumnWithOne(BinaryMatrix binaryMatrix) {
        List<Integer> dimension = binaryMatrix.dimensions();
        int n = dimension.get(0);
        int m = dimension.get(1);

        int i = 0, j = m - 1, leftMostOne = -1; // start from 0th row and last column

        while (i < n && j >= 0) {
            int result = binaryMatrix.get(i, j);
            if (result == 0)
                i++;
            else {
                leftMostOne = j;
                j--;
            }
        }
        return leftMostOne;
    }
}
