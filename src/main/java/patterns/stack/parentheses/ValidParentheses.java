package patterns.stack.parentheses;

import java.util.Stack;

/**
 * Problem: Check whether a string of brackets (), {} and [] is valid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat while the string changes.
 *  - Remove every occurrence of "()", "{}" and "[]".
 *  - If the string becomes empty it is valid.
 *  - Otherwise it is invalid.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Repeated replacement is quadratic; a stack does it in one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - For each opening bracket push its matching closing bracket.
 *  - For a closing bracket, return false if the stack is empty or stack.pop() != c.
 *  - Return stack.isEmpty() at the end.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Odd length can return false immediately.
 *  - Empty string is valid.
 *  - Other characters need a policy (ignore or invalid).
 *  - Pushing the expected closing bracket simplifies the match check.
 */
public class ValidParentheses {

    public static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(')
                stack.push(')');
            else if (c == '{')
                stack.push('}');
            else if (c == '[')
                stack.push(']');
            else if (stack.isEmpty() || stack.pop() != c)
                return false;
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("({[])}"));
    }
}
