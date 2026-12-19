package patterns.arraymatrix;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/pascals-triangle/
 * <p>
 * Input: 5
 * Output:
 * [
 * [1],
 * [1,1],
 * [1,2,1],
 * [1,3,3,1],
 * [1,4,6,4,1]
 * ]
 */
/**
 * https://leetcode.com/problems/pascals-triangle/
 * Method: generate(int numRows)
 * Problem: Return the first numRows rows of Pascal's triangle.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each row i and column j, compute C(i, j) independently using factorials or a multiplicative loop.
 *  - Add each value into the row list.
 * Time: O(numRows^3) with the naive nCr, Space: O(numRows^2)
 * Why not enough: recomputes values that the previous row already contains.
 *
 * Approach 2: Build from Previous Row
 * Algorithm:
 *  - For each row i, start with 1.
 *  - For j from 1 to i-1, add triangle.get(i-1).get(j-1) + triangle.get(i-1).get(j).
 *  - If i > 0, append a closing 1, then add row to triangle.
 * Time: O(numRows^2), Space: O(numRows^2)
 *
 * Method: getRow(int rowIndex)
 * Problem: Return only the row at rowIndex.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build the full triangle up to rowIndex using generate(rowIndex + 1).
 *  - Return the last row.
 * Time: O(rowIndex^2), Space: O(rowIndex^2)
 * Why not enough: keeps every row when only the last is needed.
 *
 * Approach 2: Iteratively Build Row from Previous Row
 * Algorithm:
 *  - Start with row = [1].
 *  - For each i from 1 to rowIndex, create newRow starting with 1.
 *  - For j from 1 to row.size()-1, add row.get(j-1) + row.get(j), then append a final 1.
 *  - Replace row with newRow and return row at the end.
 * Time: O(rowIndex^2), Space: O(rowIndex)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: getRow in O(rowIndex) space by updating one list in place from right to left.
 *  - Overflow: values grow like 2^n; int overflows around row 34, use long or BigInteger for larger rows.
 *  - Edge cases: numRows = 0 returns an empty list; rowIndex is 0-indexed (row 0 is [1]).
 */
public class PascalsTriangle {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            row.add(1); // First element is always 1

            // Fill middle elements (if any)
            for (int j = 1; j < i; j++) {
                int prevVal = triangle.get(i - 1).get(j - 1);
                int nextVal = triangle.get(i - 1).get(j);
                row.add(prevVal + nextVal);
            }

            if (i > 0) {
                row.add(1);
            }

            triangle.add(row);
        }

        return triangle;
    }

    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);
            for (int j = 1; j < row.size(); j++) {
                newRow.add(row.get(j - 1) + row.get(j));
            }
            newRow.add(1);

            row = new ArrayList<>(newRow);
        }

        return row;
    }
}