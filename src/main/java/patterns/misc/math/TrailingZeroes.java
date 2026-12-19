package patterns.misc.math;

/*https://www.geeksforgeeks.org/count-trailing-zeroes-factorial-number/*/
/**
 * https://www.geeksforgeeks.org/count-trailing-zeroes-factorial-number/
 * Problem: Count the trailing zeroes in n!.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute n! by multiplying 1..n (BigInteger).
 *  - Count how many times the result is divisible by 10 (while fact % 10 == 0, count++, fact /= 10).
 *  - Return count.
 * Time: O(n^2) with big numbers, Space: O(n)
 * Why not enough: factorial is astronomically large; trailing zeros only depend on factors of 5.
 *
 * Approach 2: Count Factors of 5
 * Algorithm:
 *  - Initialize count = 0.
 *  - While n != 0, compute tmp = n / 5.
 *  - Add tmp to count (multiples of 5, 25, 125, ... are added across iterations).
 *  - Set n = tmp and return count.
 * Time: O(log5 n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Edge: n = 0 and n < 5 return 0; negative n is invalid.
 *  - Follow-up: trailing zeros of n! in another base b - factorise b and take the min of count of each prime / exponent.
 *  - Pitfall: counting only n / 5 misses 25, 125, ...; loop dividing by 5 repeatedly.
 */
class TrailingZeroes {
    public int trailingZeroes(int n) {
        int count = 0;
        while (n != 0) {
            int tmp = n / 5;
            count += tmp;
            n = tmp;
        }
        return count;
    }

    public static void main(String[] args) {
        TrailingZeroes solution = new TrailingZeroes();
        System.out.println(solution.trailingZeroes(30));
    }
}