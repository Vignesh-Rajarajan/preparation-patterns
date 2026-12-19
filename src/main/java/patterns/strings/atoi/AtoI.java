package patterns.strings.atoi;

// https://leetcode.com/problems/string-to-integer-atoi/
/**
 * https://leetcode.com/problems/string-to-integer-atoi/
 * Problem: Convert a string to a 32-bit signed integer following atoi rules.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Trim leading whitespace.
 *  - Read an optional sign.
 *  - Collect the following digit characters into a string.
 *  - Parse it with a wider type (long or BigInteger) and clamp to the int range.
 * Time: O(n), Space: O(n)
 * Why not enough: extra string and a wider type; checking overflow before each step needs only O(1) space.
 *
 * Approach 2: Linear Parse
 * Algorithm:
 *  - Skip leading spaces by advancing index.
 *  - Read an optional '+' or '-' sign into sign.
 *  - While the char at index is a digit, compute digit = s.charAt(index) - '0'.
 *  - Before result = result * 10 + digit, check for overflow and return Integer.MAX_VALUE / Integer.MIN_VALUE by sign.
 *  - Return sign * result.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Overflow check must happen before result * 10 + digit.
 *  - Rules: only spaces are skipped, a single sign is allowed, stop at the first non-digit, no digits means 0.
 *  - Integer.MIN_VALUE: the magnitude 2147483648 overflows int, handled by clamping to MIN_VALUE for negatives.
 *  - Other whitespace (tabs) is not skipped by this version - confirm the spec.
 */
public class AtoI {
    public int myAtoi(String s) {
        if (s == null || s.isEmpty()) return 0;

        int index = 0;
        int n = s.length();
        int sign = 1;
        int result = 0;

        // Skip leading whitespace
        while (index < n && s.charAt(index) == ' ') {
            index++;
        }

        // Handle sign
        if (index < n && (s.charAt(index) == '-' || s.charAt(index) == '+')) {
            sign = (s.charAt(index) == '-') ? -1 : 1;
            index++;
        }

        // Process digits
        while (index < n && Character.isDigit(s.charAt(index))) {
            int digit = s.charAt(index) - '0';

            // Check for overflow before actually multiplying and adding
            if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            index++;
        }

        return sign * result;
    }
}
