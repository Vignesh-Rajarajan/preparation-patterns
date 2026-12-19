package patterns.misc.math;

import java.util.Arrays;

/**
 * https://www.youtube.com/watch?v=QAcH8qD9Pe0
 * https://cses.fi/problemset/task/2431
 *
 * too complex, debug to understand
 */
/**
 * Problem: In the infinite sequence 123456789101112..., return the digit at position index.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build the string by appending 1, 2, 3, ... until its length reaches index.
 *  - Return the digit at position index - 1 of the string.
 * Time: O(index), Space: O(index)
 * Why not enough: index can be up to 10^18, so building the sequence is impossible.
 *
 * Approach 2: Digit Block Search + Binary Search
 * Algorithm:
 *  - Precompute powerOfTen[0..18].
 *  - For j from 1 to 18, block size is distance = powerOfTen[j] * powerOfTen[j - 1] * j; accumulate in digitsSoFar until digitsSoFar >= index, giving numberOfDigits.
 *  - Binary search mid in [10^(numberOfDigits-1), 10^numberOfDigits - 1] for the last number whose startPostOfActual <= index.
 *  - Compute res = index - bestValueStartPos.
 *  - Return the digit String.valueOf(bestValue).charAt(res).
 * Time: O(log(index)) per query, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Overflow: use long everywhere (block sizes reach 9 * 10^17 * 18).
 *  - Pitfall: index is 1-based; mixing 0-based and 1-based gives off-by-one digits.
 *  - Edge: index within single digits, and index exactly at the end of a block (9, 189, 2889...).
 *  - Follow-up: many queries (q up to 10^3+) - the per-query cost is O(log) so it scales.
 */
public class DigitQueries {

    public static String solve(long[] arr) {
        long[] powerOfTen = new long[19];
        Arrays.fill(powerOfTen, 1);

        for (int i = 1; i < powerOfTen.length; i++) {
            powerOfTen[i] = powerOfTen[i - 1] * 10;

        }

        for (long index : arr) {

            long digitsSoFar = 0;
            long digitsBeforeActualBlock = 0;
            int numberOfDigits = 0;

            for (int j = 1; j <= 18; j++) {
                long distance = (powerOfTen[j] * powerOfTen[j - 1]) * j;

                digitsSoFar += distance;

                if (digitsSoFar >= index) {
                    numberOfDigits = j;
                    break;
                }
                digitsBeforeActualBlock += distance;
            }

            long smallestValue = powerOfTen[numberOfDigits - 1];
            long largestValue = powerOfTen[numberOfDigits] - 1;
            long bestValue = 0;
            long bestValueStartPos = 0;

            while (smallestValue <= largestValue) {
                long mid = (smallestValue + largestValue) / 2;
                long startPostOfActual = digitsBeforeActualBlock + 1 + (mid - powerOfTen[numberOfDigits - 1]) * numberOfDigits;
                if (startPostOfActual <= index) {
                    if (mid > bestValue) {
                        bestValue = mid;
                        bestValueStartPos = startPostOfActual;
                    }
                    smallestValue = mid + 1;
                } else {
                    largestValue = mid - 1;
                }
            }
            int res = (int) ((int) index - bestValueStartPos);
            return String.valueOf(String.valueOf(bestValue).charAt(res));
        }
        return "";
    }

    public static void main(String[] args) {
        solve(new long[]{107});
    }
}
