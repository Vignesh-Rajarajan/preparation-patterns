package patterns.stack.expressionevaluation;

import java.util.*;

/**
 * Problem: Convert a prefix expression to postfix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the expression as a list of tokens.
 *  - Find the rightmost operator that is followed by two operands.
 *  - Replace those three tokens with "a b op".
 *  - Repeat until one token remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Quadratic rewrites; a right-to-left stack pass is linear.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Scan preExp from right to left.
 *  - Push operands as strings onto the stack.
 *  - For an operator pop first, then second, and push first + second + ch.
 *  - The final stack.peek() is the postfix expression.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Scan from right to left; first popped is the first operand.
 *  - Multi-character operands need tokenization.
 *  - Invalid prefix input causes stack underflow.
 *  - String concatenation cost grows with nesting depth; use StringBuilder if large.
 */
public class PrefixToPostfix {
    // Same as PostfixToPrefix, just iterate from end to start
    // add operands to stack
    // when operator is encountered, pop two operands from stack
    // create a string by concatenating the two operands and the operator at last.
    // push the resultant string back to stack
    // top of stack will contain postfix expression
    static String preToPost(String preExp) {
        if(preExp==null || preExp.isEmpty()) return preExp;
        Deque<String> stack = new ArrayDeque<>();
        for(int i=preExp.length()-1;i>=0;i--){
            char ch = preExp.charAt(i);
            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                stack.push(ch+"");
            }else{
                String first = stack.pop();
                String second = stack.pop();
                String exp = first+second+ch;
                stack.push(exp);
            }
        }
        return stack.peek();
    }
}
