package patterns.arraymatrix.spiraltraversal;

/**
 * https://cses.fi/problemset/task/1071
 * https://www.youtube.com/watch?v=pNN35ZdX77Y
 * <p>
 * tricky complex
 */
/**
 * Problem: Find the number at row i, column j in an infinite number spiral.
 * https://cses.fi/problemset/task/1071
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Allocate a grid of size max(i, j) x max(i, j).
 *  - Simulate the spiral, writing 1, 2, 3, ... cell by cell with direction changes at the borders.
 *  - Return the value stored at (i, j).
 * Time: O(max(i, j)^2), Space: O(max(i, j)^2)
 * Why not enough: i and j go up to 10^9, so the grid cannot be built or walked.
 *
 * Approach 2: Layer Math with Parity
 * Algorithm:
 *  - Let max = Math.max(i, j) identify the layer, whose corner (max, max) holds a computed value.
 *  - If max is even: j == 1 returns max * max; i < max returns getValueAtIndex(max, max) - (max - i); else max * max - (j - 1).
 *  - If max is odd: i == 1 returns max * max; j < max returns getValueAtIndex(max, max) - (max - j); else max * max - (i - 1).
 *  - Direction of the spiral flips with the parity of max.
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Use long (not int) for max * max: coordinates up to 10^9 overflow int.
 *  - The recursion on (max, max) is only one level deep, but the (max, max) corner must hit a branch that returns, otherwise the method falls through to -1.
 *  - Direction alternates by layer parity, so verify with the 1..5 grid for both an even and an odd layer.
 *  - Variation: given a value, find its (row, col) by taking the ceiling of sqrt(value) as the layer.
 */
public class NumberFromSpiral {

    public int getValueAtIndex(int i, int j) {

        int max = Math.max(i, j);

        if ((max & 1) == 0) {
            if (j == 1) {
                return max * max;
            }

            if (i < max) {
                return getValueAtIndex(max, max) - (max - i);
            } else if (i == max) {
                return max * max - (j - 1);
            }
        } else {
            if (i == 1) {
                return max * max;
            }

            if (j < max) {
                return getValueAtIndex(max, max) - (max - j);
            } else {
                return max * max - (i - 1);
            }
        }
        return -1;
    }

}
