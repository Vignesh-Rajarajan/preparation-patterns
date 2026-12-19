package patterns.stack.parentheses;

/**
 * tricky braces
 * https://leetcode.com/problems/valid-parenthesis-string/discuss/543521/Java-Count-Open-Parenthesis-O(n)-time-O(1)-space-Picture-Explain
 */
/**
 * https://leetcode.com/problems/valid-parenthesis-string/discuss/543521/Java-Count-Open-Parenthesis-O(n)-time-O(1)-space-Picture-Explain
 *
 * Problem: Check whether a string of (, ) and * (wildcard) can be a valid parentheses string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - At each "*" try three choices: "(", ")" or empty.
 *  - Recurse through the string tracking the open count.
 *  - Return true if any path ends with 0 open and never goes negative.
 *  - Memoize on (index, open) to cut repeated work.
 * Time: O(3^k) without memo (O(n^2) with memo), Space: O(n)
 * Why not enough: Exponential without memo; two greedy passes (or a min/max range) are linear.
 *
 * Approach 2: Greedy Counting (two passes)
 * Algorithm:
 *  - Left to right: treat * as "(", balance-- for ")" else balance++; return false if balance < 0.
 *  - If balance == 0 return true.
 *  - Right to left: treat * as ")", balance-- for "(" else balance++; return false if balance < 0.
 *  - If neither pass fails, return true.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The two-pass greedy needs both directions: * as "(" first, then * as ")" in reverse.
 *  - A single pass with a low/high range of open counts is an alternative.
 *  - The balance == 0 early return after the first pass is valid.
 *  - Empty string is valid.
 */
public class ValidParenthesesString {
    //A single pass treating * as ( or ) isn't enough. The two passes ensure:
    //We don't have too many ) at any point (left-to-right)
    //We don't have too many ( at any point (right-to-left)
    //First Pass (Left to Right)
    //Treat all * as (
    //Track balance (increment for ( or *, decrement for ))
    //If balance ever goes negative, it's invalid
    //Second Pass (Right to Left)
    //Treat all * as )
    //Track balance (increment for ) or *, decrement for ()
    //If balance ever goes negative, it's invalid
    //If both passes succeed, the string is valid.
    public boolean checkValidStringAnother(String s) {
        if (s.isEmpty()) return true;

        int balance = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') balance--;
            else balance++;

            if (balance < 0) return false;
        }

        if (balance == 0) return true;
        balance = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') balance--;
            else balance++;
            if (balance < 0) return false;

        }
        //After both passes succeed (didn't return false early),
        // we can be certain the string is valid regardless of the final balance value
        // since this * characters give us flexibility to adjust the balance as needed in positive way
        // What matters is that both passes never hit a negative balance (which would make it impossible to balance)
        //Consider s = "(*)":
        //First Pass (L→R, * as ():
        //'(': balance = 1
        //'*': balance = 2
        //')': balance = 1 → Final balance = 1 (not 0)
        //Second Pass (R→L, * as )):
        //')': balance = 1
        //'*': balance = 2
        //'(': balance = 1 → Final balance = 1 (not 0)
        //Yet this string is valid (we could treat * as empty). Both passes succeeded (never went negative), so we return true despite non-zero balances.
        return true;
    }
}
