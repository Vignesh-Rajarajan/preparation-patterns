package patterns.stack.expressionevaluation;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * tricky sign maintenance
 */
/**
 * Problem: Evaluate an expression with +, -, * and / (no brackets).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Scan the string for the first "*" or "/" and read its left and right operands.
 *  - Compute the result and replace the three-part expression with that number.
 *  - Repeat until no "*" or "/" remains.
 *  - Then evaluate the remaining "+" and "-" left to right.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Rewriting the string each time is quadratic; a stack of deferred terms does it in one pass.
 *
 * Approach 2: Stack (deferred sign)
 * Algorithm:
 *  - Build num from digits and remember the previous operator in sign.
 *  - On an operator or the last character, apply the previous sign: push num or -num for + and -.
 *  - For * and / pop the top and push top * num or top / num.
 *  - Reset num and set sign to the current character; sum the stack at the end.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Division truncates toward zero, so use integer division and not floor.
 *  - The last number must be flushed (hence the "or last character" check).
 *  - Spaces are ignored; there are no brackets or unary minus in this version.
 *  - Space can be reduced to O(1) by keeping only the last term instead of the whole stack.
 */
public class BasicCalculatorII {
    public static int calculate(String s) {
        if (s == null || s.length() == 0) return 0;

        Deque<Integer> stack = new ArrayDeque<>();
        int num = 0;
        char sign = '+';
        int len = s.length();
        for (int i = 0; i < len; i++) {
            if (Character.isDigit(s.charAt(i))) {
                num = num * 10 + s.charAt(i) - '0';
            }
            if ((!Character.isDigit(s.charAt(i)) && ' ' != s.charAt(i)) || i == len - 1) {
                if (sign == '-') {
                    stack.push(-num);
                }
                if (sign == '+') {
                    stack.push(num);
                }
                if (sign == '*') {
                    stack.push(stack.pop() * num);
                }
                if (sign == '/') {
                    stack.push(stack.pop() / num);
                }
                sign = s.charAt(i);
                num = 0;
            }
        }

        int re = 0;
        for (int i : stack) {
            re += i;
        }
        return re;
    }

    public static void main(String[] args) {
        System.out.println(calculate("10-4+3*2+10/5"));
    }
}
