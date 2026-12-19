package patterns.stack.parentheses;

// https://leetcode.com/problems/remove-outermost-parentheses/
/**
 * https://leetcode.com/problems/remove-outermost-parentheses/
 *
 * Problem: Remove the outermost parentheses of every primitive decomposition of a valid string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Split the string into primitive parts using a counter that returns to 0.
 *  - For each primitive, drop the first and last character.
 *  - Concatenate the inner parts.
 *  - Return the result.
 * Time: O(n), Space: O(n)
 * Why not enough: Already linear; the depth counter just avoids building intermediate pieces.
 *
 * Approach 2: Depth Counter
 * Algorithm:
 *  - Keep depth = 0 and a StringBuilder result.
 *  - For "(", append it only if depth > 0, then depth++.
 *  - For ")", depth-- first, then append it only if depth > 0.
 *  - Return result.toString().
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Input is guaranteed valid; invalid input needs validation first.
 *  - Adjust depth before or after appending depending on the bracket type.
 *  - Empty string returns an empty string.
 *  - A "()" primitive contributes nothing.
 */
public class RemoveOuterParentheses {

    public String removeOuterParentheses(String s) {
        int depth = 0;              // Tracks how many levels deep we are in parentheses
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == '(') {
                // Only add '(' if it's not the outermost one
                if (depth > 0) {
                    result.append(current);
                }
                depth++;  // Go one level deeper
            } else {
                depth--;  // Come one level up
                // Only add ')' if it's not the outermost one
                if (depth > 0) {
                    result.append(current);
                }
            }
        }

        //Example with "( ( ) ( ) )":
        //First ( - Outer layer (depth=0) → Don't keep
        //Second ( - Inner layer (depth=1) → Keep
        //First ) - Still inside (depth=1) → Keep
        //Third ( - Inner layer (depth=1) → Keep
        //Second ) - Still inside (depth=1) → Keep
        //Final ) - Outer layer (depth=0) → Don't keep
        return result.toString();
    }
}
