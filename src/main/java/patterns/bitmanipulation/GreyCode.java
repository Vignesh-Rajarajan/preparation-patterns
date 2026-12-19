package patterns.bitmanipulation;


import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/**
 * https://www.youtube.com/watch?v=KOD2BFauQbA
 * A Gray code is a list of all 2n
 * bit strings of length n
 * , where any two successive strings differ in exactly one bit (i.e., their Hamming distance is one).
 * Your task is to create a Gray code for a given length n
 * <p>
 * <p>
 * Input:
 * 2
 * <p>
 * Output:
 * 00 -|
 * 01 -| - difference 1
 * 11
 * 10
 */
/**
 * Problem: Generate an n-bit Gray code sequence where successive strings differ by exactly one bit.
 *
 * Method: greyCode()
 * Brute Force (not implemented here):
 *  - Generate all 2^n bit strings.
 *  - Backtrack to build a path where each next string differs by exactly one bit from the previous.
 *  - Start from 0...0 and use a visited set; stop when all 2^n strings are used.
 * Time: O(2^n * n) with heavy backtracking, Space: O(2^n * n)
 * Approach 1: Recursive Reflection
 * Algorithm:
 *  - Base cases: n == 0 returns empty list, n == 1 returns ["0", "1"].
 *  - Recursively get intermediateResult = greyCode(n - 1).
 *  - Add "0" + s for each s in intermediateResult into finalResult.
 *  - Iterate intermediateResult in reverse (i from size-1 to 0) adding "1" + intermediateResult.get(i).
 * Time: O(2^n * n), Space: O(2^n * n)
 *
 * Method: greyCode1()
 * Brute Force (not implemented here):
 *  - Same search as above; the formula i ^ (i >> 1) avoids search entirely.
 * Time: exponential search vs O(2^n * n)
 * Approach 2: Formula (i ^ (i >> 1))
 * Algorithm:
 *  - Iterate i from 0 to (1 << n) - 1.
 *  - Compute val = i ^ (i >> 1).
 *  - Convert to an n-bit string via Integer.toBinaryString((1 << n) | val).substring(1).
 *  - Add the string to finalResult.
 * Time: O(2^n * n), Space: O(2^n * n)
 *
 * Follow-ups / Watch out:
 *  - Edge: n = 0 returns [""] in some definitions (here an empty list) and n = 1 returns [0, 1].
 *  - Follow-up: return integers instead of strings (LeetCode 89) and make the sequence cyclic (last and first differ by one bit - true for this construction).
 *  - Variation: convert Gray code back to binary (prefix XOR of bits) or find the k-th Gray code in O(1).
 */
public class GreyCode {

    public static List<String> greyCode(int n) {

        if (n == 0) return new ArrayList<>();
        if (n == 1) {
            List<String> baseRes = new ArrayList<>();
            baseRes.add("0");
            baseRes.add("1");
            return baseRes;
        }

        List<String> intermediateResult = greyCode(n - 1);
        List<String> finalResult = new ArrayList<>();
        for (String s : intermediateResult) {
            finalResult.add("0" + s);
        }

        for (int i = intermediateResult.size() - 1; i >= 0; i--) {
            finalResult.add("1" + intermediateResult.get(i));
        }
        return finalResult;

    }

    public static List<String> greyCode1(int n) {
        List<String> finalResult = new ArrayList<>();
        for (int i = 0; i < 1 << n; i++) {
            int val = i ^ (i >> 1);

            // If len = 4 and val = 1,
            // Integer.toBinaryString( (1 << len) | val ) => returns the string "10001", then
            // "10001".substring( 1 )  discards the very first character. So we obtain what we want:
            // "0001"
            finalResult.add(Integer.toBinaryString((1 << n) | val).substring(1));
        }
        return finalResult;
    }

    public static void main(String[] args) {
        BitSet b = new BitSet();
        greyCode(3).forEach(System.out::println);
        System.out.println();
        greyCode1(3).forEach(System.out::println);
    }
}
