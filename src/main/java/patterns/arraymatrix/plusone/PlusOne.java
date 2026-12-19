package patterns.arraymatrix.plusone;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/plus-one/
 * Problem: Add one to a number represented as an array of digits.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Convert the digits to a number (for example BigInteger).
 *  - Add one.
 *  - Convert the result back to a digit array.
 * Time: O(n), Space: O(n)
 * Why not enough: a long or int overflows for long inputs and BigInteger is heavyweight; digit carrying avoids it.
 *
 * Approach 2: Carry Propagation from the Right
 * Algorithm:
 *  - Iterate idx from n-1 down to 0.
 *  - If digits[idx] < 9, increment it and return digits.
 *  - Otherwise set digits[idx] = 0 and carry on to the left.
 *  - If all digits were 9, return a new array newDigits of size n + 1 with newDigits[0] = 1.
 * Time: O(n), Space: O(1) (O(n) only when all digits are 9)
 *
 * Follow-ups / Watch out:
 *  - Array of all 9s is the only case that grows (999 -> 1000).
 *  - Variant: add two arrays of digits, or add one to a linked list number (needs reversal or recursion).
 *  - Leading zeros are not expected in the input; empty array should be guarded.
 */
class PlusOne {

    public static int[] plusOne(int[] digits) {
        int n = digits.length;
        for (int idx = n - 1; idx >= 0; --idx) {
            if (digits[idx] < 9) {
                digits[idx]++;
                return digits;
            }
            digits[idx] = 0;
        }
        int[] newDigits = new int[n + 1];
        newDigits[0] = 1;
        return newDigits;
    }

    public static void main(String[] args) {
        int[] digits = {1, 2, 9};
        int[] endpointUrl = plusOne(digits);
        Arrays.stream(endpointUrl).forEach(System.out::println);
    }
}