package patterns.arraymatrix.prefixsum;

/**
 * Problem: Shift the first i+1 letters of s by shifts[i] (cyclic a-z) for every i and return the result.
 *
 * Brute Force (all methods, not implemented here):
 *  - Iterate through shifts with an index i from 0 to n-1.
 *  - For each i, shift characters 0..i by shifts[i] (mod 26) with an inner loop.
 *  - Return the final string after all shifts are applied.
 *  - Time: O(n^2), Space: O(n) for the char array
 *  - Why not enough: each character is shifted by the suffix sum of shifts, which one backward pass computes.
 *
 * Method: shiftingLetters()
 * Approach 1: Suffix Sum Array
 * Algorithm:
 *  - Reduce shifts[last] modulo 26.
 *  - Walk i from length-2 down to 0: shifts[i] += shifts[i + 1], then shifts[i] %= 26.
 *  - For each character, compute (s.charAt(i) - 'a' + shifts[i]) % 26.
 *  - Append the shifted char to sb and return it.
 * Time: O(n), Space: O(n)
 *
 * Method: shiftingLettersEffective()
 * Approach 2: Running Suffix Sum
 * Algorithm:
 *  - Convert S to char[] arr and keep a running sum.
 *  - Iterate i from the end, adding shifts[i] % 26 to sum.
 *  - Set arr[i] = 'a' + (arr[i] - 'a' + sum) % 26.
 *  - Return the new String.
 * Time: O(n), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - shifts[i] can be up to 10^9, so summing without taking % 26 overflows int; reduce each term (or use long).
 *  - Keep the running sum reduced mod 26 too, otherwise it grows unbounded.
 *  - Variation: shift a range [l, r] instead of a prefix (use a difference array).
 *  - The first method mutates the input shifts array; the second does not.
 */
public class ShiftingLetters {
    public String shiftingLetters(String s, int[] shifts) {
        int total = 0;
        shifts[shifts.length - 1] %= 26;
        for (int i = shifts.length - 2; i >= 0; i--) {
            shifts[i] += shifts[i + 1];
            shifts[i] %= 26;
        }

        //System.out.println(Arrays.toString(shifts));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int temp = s.charAt(i) - 'a';
            temp = (temp + shifts[i]) % 26;
            char val = (char) (temp + 'a');
            sb.append("" + val);
        }

        return sb.toString();
    }

    public String shiftingLettersEffective(String S, int[] shifts) {
        char[] arr = S.toCharArray();
        int sum = 0;
        for (int i = shifts.length - 1; i >= 0; i--) {
            int cur = arr[i] - 'a';
            sum += shifts[i] % 26;
            cur += sum;
            arr[i] = (char) ('a' + cur % 26);
        }

        return new String(arr);
    }
}
