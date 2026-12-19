package patterns.stack.parentheses;

/**
 * Problem: Minimum insertions needed to make a parentheses string valid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly remove every adjacent "()" pair from the string.
 *  - Stop when no pair is found.
 *  - The remaining characters are unmatched ")" followed by "(".
 *  - Return the length of what remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Repeated string rebuilds are quadratic; counters do it in one pass.
 *
 * Approach 2: Counting
 * Algorithm:
 *  - Keep open (unclosed "(") and close (unmatched ")") counters.
 *  - On "(", open++.
 *  - On ")", if open > 0 then open-- else close++.
 *  - Return open + close.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Return the fixed string instead of the count? Insert the missing brackets at the right positions.
 *  - Multiple bracket types need a stack, not counters.
 *  - Answer equals unmatched close plus unmatched open.
 *  - Empty string returns 0.
 */
public class MinAddToMakeValid {
    public int minAddToMakeValid(String S) {
        if (S == null || S.length() == 0) return 0;

        int open = 0; // counts unclosed '('
        int close = 0; // counts unmatched ')'

        for (int i = 0; i < S.length(); i++) {
            char c = S.charAt(i);
            if (c == '(') {
                open++;
            } else if (c == ')') {
                if (open > 0) {
                    open--; // matches with a previous '('
                } else {
                    close++; // no '(' to match with
                }
            }
        }

        return open + close;
    }
}
