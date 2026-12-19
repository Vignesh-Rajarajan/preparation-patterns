package patterns.bitmanipulation;

// https://leetcode.com/problems/add-binary/
/**
 * Problem: Add two binary strings and return their sum as a binary string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Convert both binary strings to integers (Integer.parseInt(s, 2) or BigInteger).
 *  - Add the two numbers.
 *  - Convert the sum back to binary with toBinaryString.
 *  - Return the string.
 * Time: O(m + n), Space: O(1) extra for small values
 * Why not enough: overflows for long strings (more than 31/63 bits) and is usually disallowed; BigInteger hides the real work.
 *
 * Approach 2: Carry Simulation
 * Algorithm:
 *  - Set pointers i = a.length()-1, j = b.length()-1 and carry = 0.
 *  - While i >= 0 || j >= 0 || carry == 1, add a.charAt(i--) and b.charAt(j--) digits to carry.
 *  - Append carry % 2 to sb.
 *  - Set carry /= 2.
 *  - Reverse sb and return it.
 * Time: O(max(m, n)), Space: O(max(m, n))
 *
 * Follow-ups / Watch out:
 *  - Follow-up: add without using + (XOR for sum, AND << 1 for carry) - on strings use BigInteger or repeat until carry is 0.
 *  - Edge: different lengths, leading zeros in inputs, "0" + "0" must return "0" and a final carry adds an extra digit.
 *  - Variation: add k binary strings or other bases - generalise carry to sum / base.
 */
public class AddNumbers {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length()-1;
        int j = b.length()-1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry == 1) {
            if (i >= 0) {
                carry += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                carry += b.charAt(j--) - '0';
            }
            sb.append(carry % 2);
            carry /= 2;
        }

        return sb.reverse().toString();
    }

}
