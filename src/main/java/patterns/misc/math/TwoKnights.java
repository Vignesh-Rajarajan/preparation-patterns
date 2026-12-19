package patterns.misc.math;

/**
 * https://cses.fi/problemset/task/1072
 * <p>
 * https://www.youtube.com/watch?v=nKVubpav6Uk
 */
/**
 * https://cses.fi/problemset/task/1072
 * Problem: Count the ways to place two knights on an n x n board so they do not attack each other.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every k from 1 to n.
 *  - Treat the board as k x k and loop over all pairs of squares.
 *  - Check whether the two squares are a knight move apart (dx,dy) = (1,2) or (2,1).
 *  - Count non-attacking pairs for each k.
 * Time: O(n^5) overall, Space: O(1)
 * Why not enough: n up to 10^4 makes pair enumeration impossible; the formula is O(1) per k.
 *
 * Approach 2: Combinatorial Formula
 * Algorithm:
 *  - Compute numberOfAllPossibilities = ((n*n) * (n*n) - 1) / 2, the ways to place two knights.
 *  - Compute noOfRect = 4 * (n - 1) * (n - 2), the attacking placements (2x3 and 3x2 rectangles, 2 each).
 *  - Return numberOfAllPossibilities - noOfRect.
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Overflow: n*n*(n*n-1)/2 needs long for large n (n up to 10^4).
 *  - Edge: k = 1 gives 0, k = 2 gives 6, k = 3 gives 28 - validate the 4*(k-1)*(k-2) term for small k.
 *  - Follow-up: generalise to other pieces (bishops, queens) or three knights, which has no simple closed form.
 */
public class TwoKnights {

    public int getNumberOfWays(int n) {

        // number af all possibilities to place 2 knights on n*n board
        // binomial formula
        int numberOfAllPossibilities = (((n * n) * (n * n) - 1) / 2);

        //number Of rectangles Where two knights can attack each other
        int noOfRect = 4 * (n - 1) * (n - 2);

        // this return no of ways the two knights cannot attack each other
        return numberOfAllPossibilities - noOfRect;
    }
}
