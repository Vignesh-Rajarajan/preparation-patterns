package patterns.stack.parentheses;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Idea :
 * <p>
 * Idea is similar to other Balance Parentheses related problems. i.e we check the balance of ( and ) brackets.
 * <p>
 * And whenever number of ) exceeds number of ( , we can say that it is unbalanced from start.
 * <p>
 * And whenever number of ( exceeds number of ) , we can say that it is unbalanced from end ( this one is trivial).
 * <p>
 * This can be done by incrementing when we see opening ( bracket and decrementing vice versa.
 */
/**
 * Problem: Compute the score of a balanced parentheses string: "()" = 1, "AB" = A + B, "(A)" = 2 * A.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Split the string into primitives at points where the balance returns to 0.
 *  - For each primitive, if it is "()" the score is 1.
 *  - Otherwise the score is 2 times the score of the inner string.
 *  - Sum the scores of the primitives.
 * Time: O(n^2) worst case, Space: O(n)
 * Why not enough: Recursion repeatedly rescans substrings; a stack or depth counter is linear.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Keep cur (score at this level) and result (last finished score).
 *  - On "(", push cur and reset cur = 0.
 *  - On ")", cur = stack.pop(); if previous char is "(" then cur += 1, else cur += result * 2.
 *  - Set result = cur and return it at the end.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - O(1) space trick: add 1 << depth whenever "()" is seen.
 *  - Depth up to 30 may overflow int in the shifting trick.
 *  - Input is assumed balanced.
 *  - Be careful with the previous-character check that detects "()".
 */
public class ScoreOfParentheses {
    public int scoreOfParentheses(String s) {
        int cur = 0, result = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                //cur is local variable. This line stores cur so that it could be retrieved later
                stack.push(cur);
                //From here a new function call starts. So reset cur
                cur = 0;
            } else if (c == ')') {
                //Retrieve cur
                cur = stack.pop();
                //calculate result based on result
                if (s.charAt(i - 1) == '(') {
                    cur += 1;
                } else {
                    cur += result * 2;
                }
                //store intermediate result
                result = cur;
            }
        }
        return result;
    }
}
