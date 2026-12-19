package patterns.strings.romanconversion;

import java.util.Map;
// https://leetcode.com/problems/roman-to-integer/

/**
 * https://leetcode.com/problems/roman-to-integer/
 * Problem: Convert between Roman numerals and integers.
 *
 * Method: romanToInt()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Greedily match the longest symbol at the current position (two-letter first).
 *  - Add its value and advance by its length.
 * Time: O(n), Space: O(1)
 * Why not enough: right-to-left or lookahead with subtraction is simpler, no string matching needed.
 * Approach 1: Left to Right with Subtraction Rule
 * Algorithm:
 *  - Store symbol values in the map values (I=1, V=5, ... M=1000).
 *  - For each index i, read current = values.get(roman.charAt(i)).
 *  - If current is less than the value of the next character, subtract it from total.
 *  - Otherwise add current to total.
 *  - Return total.
 * Time: O(n), Space: O(1)
 *
 * Method: intToRoman()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Peel off digit by digit (thousands, hundreds, tens, ones).
 *  - Look up the Roman string for each digit in precomputed tables.
 * Time: O(1), Space: O(1)
 * Why not enough: greedy on a value table is equally fast and easier to extend.
 * Approach 2: Greedy with Value Table
 * Algorithm:
 *  - Keep parallel arrays keys (M, CM, D, ...) and values (1000, 900, 500, ...) in descending order.
 *  - For each i, while num - values[i] >= 0, append keys[i] to sb.
 *  - Subtract values[i] from num each time.
 *  - Return sb.toString().
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Input validity: should invalid numerals ("IIII", "VX") be rejected?
 *  - Range is 1..3999; clarify behavior outside.
 *  - Subtraction pairs: IV, IX, XL, XC, CD, CM - the table must include them in intToRoman.
 */
public class RomanToInteger {
    public static void main(String[] args) {
        new RomanToInteger().romanToInt("LIX");
    }

    public int romanToInt(String roman) {
        // Map to store Roman numeral values
        Map<Character, Integer> values = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );

        int total = 0;

        for (int i = 0; i < roman.length(); i++) {
            int current = values.get(roman.charAt(i));

            // If the next value is greater, subtract current value (special cases like IV, IX, etc.)
            //If current (e.g., 'I' = 1) is less than the next numeral (e.g., 'V' = 5),
            // then we subtract the current value (1) from the total.
            //Example: "IV" → 1 < 5 → total = 0 - 1 = -1 → then add 5 → total = 4.
            if (i < roman.length() - 1 && current < values.get(roman.charAt(i + 1))) {
                total -= current;
            } else {
                total += current;
            }
        }

        return total;
    }

    public String intToRoman(int num) {

        String[] keys = new String[]{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int[] values = new int[]{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < keys.length; i++) {
            if (num - values[i] >= 0) {
                while (num - values[i] >= 0) {
                    sb.append(keys[i]);
                    num -= values[i];
                }
            }
        }

        return sb.toString();
    }

}