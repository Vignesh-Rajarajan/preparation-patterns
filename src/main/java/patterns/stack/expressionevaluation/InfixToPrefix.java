package patterns.stack.expressionevaluation;

/**
 * Problem: Convert an infix expression to prefix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Fully parenthesise the expression by precedence.
 *  - Repeatedly pick the leftmost highest-precedence operator with its two adjacent operands.
 *  - Rewrite them as "op a b" and treat the result as one operand.
 *  - Repeat until one operand remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Quadratic rewriting; reverse plus postfix conversion is linear.
 *
 * Approach 2: Reverse + Infix-to-Postfix (Stack)
 * Algorithm:
 *  - Reverse the infix string.
 *  - Swap every "(" with ")" and vice versa in chars.
 *  - Convert the result using InfixToPostFix.infixToPostfix().
 *  - Reverse that postfix string to get the prefix expression.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - After reversing, "(" and ")" must be swapped, which is easy to forget.
 *  - Associativity flips: for "^" the pop condition differs from the postfix version.
 *  - Multi-character operands break the character-level reverse trick.
 *  - Depends on InfixToPostFix being correct.
 */
public class InfixToPrefix {
    public static void main(String[] args) {
        System.out.println(infixToPrefix("(a-b/c)*(a/k-l)"));
    }
    //Reverse the Input String: The input string is reversed to process it from right to left.
    //
    //Swap Parentheses: ( and ) are swapped because the order of parentheses is reversed.
    //
    //Convert to Postfix: The reversed string is converted to postfix using the same logic as before.
    //
    //Reverse the Result: The postfix result is reversed to get the prefix expression.
    public static String infixToPrefix(String s) {
        if (s == null || s.isEmpty()) return s;

        String  infix = new StringBuilder(s).reverse().toString();
        char[] chars = infix.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '(') {
                chars[i] = ')';
            } else if (chars[i] == ')') {
                chars[i] = '(';
            }
        }
        String postfix = InfixToPostFix.infixToPostfix(new String(chars));
        return new StringBuilder(postfix).reverse().toString();
    }
}
