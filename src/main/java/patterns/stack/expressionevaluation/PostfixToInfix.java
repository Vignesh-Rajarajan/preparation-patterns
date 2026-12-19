package patterns.stack.expressionevaluation;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Convert a postfix expression to a fully parenthesised infix expression.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the expression as a list of tokens.
 *  - Find the first operator that has two operands before it.
 *  - Replace those three tokens with "(a op b)".
 *  - Repeat until one token remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Mid-list replacement costs O(n) each time; a stack is one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Scan the expression from left to right.
 *  - Push operands as strings onto the stack.
 *  - For an operator pop second, then first, and push "(" + first + ch + second + ")".
 *  - The final stack.peek() is the infix expression.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Always parenthesising gives redundant brackets; minimal brackets need precedence comparison.
 *  - Operand order: second popped is the left operand.
 *  - Multi-character operands need tokenization.
 *  - Invalid postfix input causes stack underflow; check for it.
 */
public class PostfixToInfix {
    // Add operands (characters) to stack
    // When an operator is encountered, pop two operands from stack
    // Create a string by concatenating the two operands and the operator between them.
    // string = (operand1 + operator + operand2)
    // And push the resultant string back to stack
    // Top of stack will contain infix expression.
    static String postToInfix(String preExp) {
        if(preExp==null || preExp.isEmpty()) return preExp;

        Deque<String> stack = new ArrayDeque<>();
        for(int i=0;i<preExp.length();i++){
            char ch = preExp.charAt(i);

            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                stack.push(ch+"");
            }else{
                String second = stack.pop();
                String first = stack.pop();

                String exp = "("+first+ch+second+")";
                stack.push(exp);
            }
        }
        return stack.peek();
    }
}
