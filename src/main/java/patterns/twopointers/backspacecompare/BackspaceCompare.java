package patterns.twopointers.backspacecompare;

/**
 * https://leetcode.com/problems/backspace-string-compare/
 */
/**
 * https://leetcode.com/problems/backspace-string-compare/
 * Problem: Check whether two strings are equal after processing '#' as a backspace.
 *
 * Approach 1: Brute Force - Stack (StringBuilder) Simulation
 * Algorithm:
 *  - For each string, call build(str) which iterates over every char c.
 *  - If c != '#', append it to the StringBuilder sb.
 *  - If c == '#' and sb is not empty, delete the last character.
 *  - Compare build(s).equals(build(t)).
 * Time: O(n + m), Space: O(n + m)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: solve in O(1) extra space by scanning both strings from the end with two pointers and a backspace counter.
 *  - Backspace on an empty text does nothing - do not throw.
 *  - Multiple consecutive '#' and strings that reduce to empty must compare equal.
 */
class BackspaceCompare {

    public boolean backspaceCompare(String s, String t) {
        return build(s).equals(build(t));
    }

    private String build(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c != '#') {
                sb.append(c);
            } else if (!sb.isEmpty()) {
                // If we see '#', remove the last character we added
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return sb.toString();
    }
}