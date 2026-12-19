package patterns.stack.expressionevaluation;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

// https://leetcode.com/problems/parsing-a-boolean-expression/
/**
 * Problem: Evaluate a boolean expression made of t, f, !, & and | operators with nested brackets.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the first innermost operator expression like "&(t,f)" that contains no nested brackets.
 *  - Evaluate its operands directly.
 *  - Replace the whole substring with "t" or "f".
 *  - Repeat until one character remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Rebuilding the string every time is quadratic; a stack evaluates in one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Push every character except ',' onto stk.
 *  - On ")", pop operands into a set seen until "(" and pop the operator.
 *  - For "&" push 'f' if seen contains 'f' else 't'; for "|" push 't' if seen contains 't' else 'f'.
 *  - For "!" push the flipped value; the last stk.pop() == 't' is the answer.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - "!" has exactly one operand while "&" and "|" take one or more.
 *  - Commas are skipped when pushing.
 *  - A recursive-descent parser is an alternative; deep nesting risks stack overflow.
 *  - Short-circuit: "&" is false as soon as one operand is false.
 */
public class ParseBooleanExpression {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stk = new ArrayDeque<>();
        for (int i = 0; i < expression.length(); ++i) {
            char c = expression.charAt(i);
            if (c == ')') {
                Set<Character> seen = new HashSet<>();
                while (stk.peek() != '(')
                    seen.add(stk.pop());
                stk.pop();// pop out '('.
                char operator = stk.pop(); // get operator for current expression.
                if (operator == '&') {
                    stk.push(seen.contains('f') ? 'f' : 't'); // if there is any 'f', & expression results to 'f'
                } else if (operator == '|') {
                    stk.push(seen.contains('t') ? 't' : 'f'); // if there is any 't', | expression results to 't'
                } else { // ! expression.
                    stk.push(seen.contains('t') ? 'f' : 't'); // Logical NOT flips the expression.
                }
            } else if (c != ',') {
                stk.push(c);
            }
        }
        return stk.pop() == 't';
    }
}
