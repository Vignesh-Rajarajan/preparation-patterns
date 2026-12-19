package patterns.strings;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/zigzag-conversion/
 * Problem: Write s in a zigzag pattern over numRows rows and read it row by row.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build a 2D grid of numRows by n characters.
 *  - Walk down the first column placing characters, then diagonally up.
 *  - Repeat until all characters are placed.
 *  - Read the grid row by row skipping empty cells.
 * Time: O(n * numRows), Space: O(n * numRows)
 * Why not enough: the grid wastes space; row builders or a direct index formula use O(n).
 *
 * Approach 2: Row Simulation
 * Algorithm:
 *  - Return s if numRows == 1 or s.length() <= numRows.
 *  - Create a list grid of numRows StringBuilders.
 *  - For each char c, append to grid.get(row), flip goingDown when row is 0 or numRows-1.
 *  - Move row += goingDown ? 1 : -1.
 *  - Concatenate all StringBuilders in grid and return.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - numRows == 1 (and numRows >= n) must return s unchanged to avoid the cycle length 2*numRows-2 being zero.
 *  - Alternative: compute indices directly with cycle = 2 * numRows - 2.
 *  - Inverse problem: decode a zigzag string back to the original.
 */
public class ZigZag {

    public String convert(String s, int numRows) {
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        List<StringBuilder> grid = new ArrayList<>(numRows);
        for (int i = 0; i < numRows; i++) {
            grid.add(new StringBuilder());
        }

        int row = 0;
        boolean goingDown = false;

        for (char c : s.toCharArray()) {
            grid.get(row).append(c);
            if (row == 0 || row == numRows - 1) {
                goingDown = !goingDown;
            }
            row += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder sb : grid) {
            result.append(sb);
        }
        return result.toString();
    }
}
