package patterns.stack.expressionevaluation;

import java.util.ArrayDeque;

/**
 * https://leetcode.com/problems/evaluate-reverse-polish-notation
 */
/**
 * https://leetcode.com/problems/evaluate-reverse-polish-notation
 *
 * Problem: Evaluate an arithmetic expression in Reverse Polish Notation.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep the tokens in a list.
 *  - Scan for the first operator token that has two numbers before it.
 *  - Compute them, replace the three tokens with the result.
 *  - Repeat until a single token remains and parse it.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Removing from the middle of a list is O(n) each time; a stack handles it in one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - For a number token, push Integer.parseInt(token).
 *  - For an operator pop second, then first.
 *  - Push the result of first op second (+, -, *, /).
 *  - Return s.pop() at the end.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Operand order matters for - and /: pop the second operand first, then the first.
 *  - A token like "-11" is a number, not an operator; check the whole token.
 *  - Division truncates toward zero; division by zero should be considered.
 *  - Intermediate values may overflow int; use long if asked.
 */
public class EvaluateRPN {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> s = new ArrayDeque<>();

        for (String token : tokens) {
            if ("+-*/".contains(token)) {
                int second = s.pop();
                int first = s.pop();
                switch (token) {
                    case "+":
                        s.push(second + first);
                        break;
                    case "-":
                        s.push(first - second);
                        break;
                    case "*":
                        s.push(first * second);
                        break;
                    default:
                        s.push(first / second);
                        break;
                }

            } else {
                s.push(Integer.parseInt(token));
            }

        }

        return s.pop();


    }
}