package patterns.twopointers.converging;

/**
 * https://leetcode.com/problems/sum-of-square-numbers/
 *
 * Given a non-negative integer c, decide whether there're two integers a and b such that a2 + b2 = c.
 */
/**
 * https://leetcode.com/problems/sum-of-square-numbers/
 * Problem: Decide whether a non-negative integer c can be written as a^2 + b^2.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Loop a from 0 while a * a <= c.
 *  - Loop b from 0 while b * b <= c.
 *  - Check whether a * a + b * b == c.
 * Time: O(c), Space: O(1)
 * Why not enough: two nested loops are too slow; two pointers on [0, sqrt(c)] are O(sqrt(c)).
 *
 * Approach 2: Two Pointers
 * Algorithm:
 *  - Set l = 0 and r = (long) Math.sqrt(c).
 *  - While l <= r, compute sum = l * l + r * r.
 *  - If sum == c return true.
 *  - If sum < c do l++; otherwise do r--.
 *  - Return false when pointers cross.
 * Time: O(sqrt(c)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Use long for the squares to avoid int overflow.
 *  - c = 0 is true (0 + 0).
 *  - Alternative: loop a up to sqrt(c) and check whether c - a*a is a perfect square, or use Fermat's two-square theorem.
 */
public class SumOfSquares {
    public boolean judgeSquareSum(int c) {
        long l = 0, r = (long) Math.sqrt(c);
        while (l <= r) {   // this <= other than <
            long sum = l * l + r * r;
            if (sum == c) return true;
            if (sum < c) l++;
            else r--;
        }
        return false;
    }
}
