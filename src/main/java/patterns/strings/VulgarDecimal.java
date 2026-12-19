package patterns.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/fraction-to-recurring-decimal
 * tricky
 */
/**
 * https://leetcode.com/problems/fraction-to-recurring-decimal
 * tricky
 * Problem: Convert a fraction to a decimal string, enclosing any repeating part in parentheses.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute the integer part with division.
 *  - Do long division digit by digit, appending each quotient digit.
 *  - Run a fixed number of digits (e.g. 10^4) and look for a repeating pattern in the output.
 *  - Wrap the repeating part in parentheses.
 * Time: O(limit^2) for pattern search, Space: O(limit)
 * Why not enough: guessing the pattern is unreliable; remembering remainders detects the cycle exactly in at most denominator steps.
 *
 * Approach 2: Long Division with Remainder Map
 * Algorithm:
 *  - Compute isNegative and work with long absolute values numeratorL and denominatorL.
 *  - Append the integer part; if the remainder is 0, return it, else append ".".
 *  - Store each remainder in map -> position in sb; loop: numeratorL *= 10, append numeratorL / denominatorL, numeratorL %= denominatorL.
 *  - If the remainder is already in map, insert "(" at that position, append ")" and break.
 *  - Stop when the remainder becomes 0.
 * Time: O(denominator), Space: O(denominator)
 *
 * Follow-ups / Watch out:
 *  - Convert to long before negating and before abs - Integer.MIN_VALUE overflows.
 *  - Sign: only negative when exactly one of numerator or denominator is negative; zero numerator gives "0".
 *  - Insert '(' at the position where the remainder first appeared.
 *  - Denominator zero should be rejected.
 */
public class VulgarDecimal {

    public String fractionToDecimal(int numerator, int denominator) {

        boolean isNegative = numerator < 0 && denominator > 0 || numerator > 0 && denominator < 0;

        StringBuilder sb = new StringBuilder();
        Map<Long, Integer> map = new HashMap<>();
        long numeratorL = Math.abs(numerator);
        long denominatorL = Math.abs(denominator);

        long rem = numeratorL / denominatorL;
        sb.append(rem);

        if (isNegative) sb.insert(0, '-');

        if (numeratorL % denominatorL > 0) {
            sb.append(".");
        } else {
            return sb.toString();
        }
        numeratorL %= denominatorL;
        map.put(numeratorL, sb.length());

        while (numeratorL > 0) {
            numeratorL *= 10;

            rem = numeratorL / denominatorL;
            sb.append(rem);
            numeratorL %= denominatorL;

            if (map.containsKey(numeratorL)) {
                int pos = map.get(numeratorL);
                sb.insert(pos, "(");
                sb.append(")");
                break;
            } else {
                map.put(numeratorL, sb.length());
            }

        }

        return sb.toString();
    }


}
