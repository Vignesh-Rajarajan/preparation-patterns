package patterns.strings.multiplystrings;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/multiply-strings/
 *
 * `num1[i] * num2[j]` will be placed at indices `[i + j`, `i + j + 1]`
 */
/**
 * https://leetcode.com/problems/multiply-strings/
 * Problem: Multiply two non-negative numbers given as strings and return the product as a string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Convert both strings to integers (BigInteger).
 *  - Multiply them.
 *  - Convert the product back to a string.
 * Time: depends on BigInteger, Space: O(m + n)
 * Why not enough: not allowed by the problem (no big integer libraries) and hides the algorithm.
 *
 * Approach 2: Grade-School Multiplication
 * Algorithm:
 *  - Create pos = new int[m + n] to hold digits of the product.
 *  - Loop i from m-1 to 0 and j from n-1 to 0, computing multipliedVal = a * b.
 *  - Add pos[i + j + 1] to it as sum, then set pos[i + j + 1] = sum % 10 and pos[i + j] += sum / 10.
 *  - Append all pos digits to a StringBuilder and strip leading zeros.
 *  - Return "0" if nothing remains.
 * Time: O(m * n), Space: O(m + n)
 *
 * Follow-ups / Watch out:
 *  - Check for zero input early: "0" times anything is "0", and strip leading zeros of the result.
 *  - The digit product num1[i]*num2[j] lands in positions i+j and i+j+1.
 *  - Follow-up: Karatsuba or FFT for very long numbers.
 *  - The debugging System.out.println calls would hurt performance in a real submission.
 */
public class MultiplyTwoNumbers {

    public static String multiply(String num1, String num2) {
        int m = num1.length(), n = num2.length();
        int[] pos = new int[m + n];

        /**

         121 X
         23
         ------------
         363
         242
         ------

         */
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int a = (num1.charAt(i) - '0');
                int b = (num2.charAt(j) - '0');
                int multipliedVal = a * b;
                int valuePlace = i + j;
                int carryOverPlace = i + j + 1;

                // add carryover to the multiplied value
                int sum = multipliedVal + pos[carryOverPlace]; // pos[carryOverPlace] will act as reminder also

                pos[valuePlace] += sum / 10;
                pos[carryOverPlace] = (sum) % 10;
                System.out.println("a : " + a + " b: " + b + " valuePlace :" + valuePlace + " carryOverPlace " + carryOverPlace);
                System.out.println("At end of j " + j + " arr vals are  " + Arrays.toString(pos));
                System.out.println();
            }
            System.out.println();
            System.out.println("At end of i " + i + " arr vals are  " + Arrays.toString(pos));
            System.out.println();
        }

        StringBuilder sb = new StringBuilder();
        for (int p : pos) sb.append(p);

        while (sb.length() != 0 && sb.charAt(0) == '0') sb.deleteCharAt(0);
        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(multiply("123", "62"));
    }

}
