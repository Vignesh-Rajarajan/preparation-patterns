package patterns.misc.math;

// https://leetcode.com/problems/powx-n/
/**
 * https://leetcode.com/problems/powx-n/
 * Problem: Compute x raised to the power n.
 *
 * Method: myPow() / recursion()
 * Brute Force (not implemented here):
 *  - Multiply x by itself n times (loop for |n|).
 *  - If n < 0, return 1 / result.
 * Time: O(|n|), Space: O(1)  (too slow for n up to 2^31)
 * Approach 1: Recursive Fast Power
 * Algorithm:
 *  - Handle n == 0 (return 1) and n == 1 (return x); if n < 0 set isNeg and n = Math.abs(n).
 *  - recursion(x, n) computes half = recursion(x, n / 2).
 *  - If n % 2 == 0 return half * half, else return half * half * x.
 *  - Return 1 / result when isNeg, else result.
 * Time: O(log n), Space: O(log n)
 *
 * Method: pow1()
 * Brute Force (not implemented here):
 *  - Same linear multiplication loop; the iterative binary form halves n each step.
 * Time: O(|n|) vs O(log n)
 * Approach 2: Iterative Fast Power
 * Algorithm:
 *  - Initialize result = 1.0 and loop i = n while i != 0, with i /= 2 and x *= x each step.
 *  - If i % 2 != 0, multiply result by x.
 *  - Return 1.0 / result when n < 0, else result.
 * Time: O(log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: n = Integer.MIN_VALUE - Math.abs(n) overflows; convert n to long first.
 *  - Edge: x = 0 with negative n (divide by zero), x = 1 / -1, n = 0 returns 1.
 *  - Follow-up: modular power or matrix power (same squaring idea).
 *  - Precision: repeated squaring of doubles can accumulate errors; interviewers may ask to compare with tolerance.
 */
public class Pow {
    public double myPow(double x, int n) {
        if (n == 0) return 1;
        if (n == 1) return x;
        boolean isNeg = false;

        if (n < 0) {
            isNeg = true;
            n = Math.abs(n);
        }

        double result = recursion(x, n);

        return isNeg ? (1 / result) : result;
    }

    // 2^10 = (2^5)^2
    //2^5 = ((2^2)^2) * 2
    //2^2 = (2^1)^2
    //2^1 = 2
    //
    //Then working back up:
    //2^1 = 2
    //2^2 = 4
    //2^5 = 32
    //2^10 = 1024
    //Instead of multiplying x, n times
    //We reduce the problem size by half each time (n/2)
    //This gives us logarithmic time complexity O(log n)
    public double recursion(double x, int n) {
        if (n == 0) {
            return 1;
        }

        double half = recursion(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }

    public double pow1(double x, int n) {
        double result = 1.0;
        for (int i = n; i != 0; i /= 2, x *= x) {
            if (i % 2 != 0) {
                result *= x;
            }
        }
        return n < 0 ? 1.0 / result : result;
    }

}