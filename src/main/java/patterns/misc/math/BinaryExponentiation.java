package patterns.misc.math;

/**
 * Problem: Compute a^b quickly for a non-negative integer exponent.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Initialize result = 1.
 *  - Loop i from 1 to b.
 *  - Multiply result by a each time.
 *  - Return result.
 * Time: O(b), Space: O(1)
 * Why not enough: b up to 10^9 or more makes linear time infeasible; squaring halves the exponent.
 *
 * Approach 2: Iterative Binary Exponentiation
 * Algorithm:
 *  - Initialize result = 1.
 *  - While b > 0, if b == 1 multiply result by a (last remaining bit).
 *  - Square the base with a *= a.
 *  - Halve the exponent with b /= 2 and return result.
 * Time: O(log b), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: modular exponentiation - take % mod after each multiply (use long to avoid overflow).
 *  - Pitfall: a *= a overflows int quickly; the result can too.
 *  - Edge: b = 0 should return 1 (including 0^0 convention); negative exponent is not handled here.
 */
public class BinaryExponentiation {

    /**
     * Fast method to compute exponent values a^b
     * https://www.youtube.com/watch?v=L-Wzglnm4dM
     */
    public int power(int a, int b) {

        int result = 1;

        while (b > 0) {
            if (b == 1) result *= a;
            a *= a;
            b /= 2;
        }
        return result;
    }
}
