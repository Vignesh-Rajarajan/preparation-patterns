package patterns.stack.expressionevaluation;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Convert a prefix expression to a fully parenthesised infix expression.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the expression as a list of tokens.
 *  - Find the rightmost operator that is followed by two operands.
 *  - Replace those three tokens with "(a op b)".
 *  - Repeat until one token remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Quadratic rewrites; a right-to-left stack pass is linear.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Scan preExp from right to left.
 *  - Push operands as strings onto the stack.
 *  - For an operator pop first, then second, and push "(" + first + ch + second + ")".
 *  - The final stack.peek() is the infix expression.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Scan from right to left; the first popped operand is the left one.
 *  - Redundant parentheses are produced on purpose.
 *  - Multi-character operands need tokenization.
 *  - Invalid prefix input causes stack underflow.
 */
public class PrefixToInfix {

    // Same as PostfixToInfix, just iterate from end to start
    static String preToInfix(String preExp) {
        if(preExp==null || preExp.isEmpty()) return preExp;

        Deque<String> stack = new ArrayDeque<>();
        for(int i=preExp.length()-1;i>=0;i--){
            char ch = preExp.charAt(i);

            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                stack.push(ch+"");
            }else{
                String first = stack.pop();
                String second = stack.pop();

                String exp = "("+first+ch+second+")";
                stack.push(exp);
            }
        }
        return stack.peek();
    }
}
