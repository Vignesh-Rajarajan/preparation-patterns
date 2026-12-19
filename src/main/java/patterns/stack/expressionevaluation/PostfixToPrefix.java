package patterns.stack.expressionevaluation;

import java.util.*;

/**
 * Problem: Convert a postfix expression to prefix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the expression as a list of tokens.
 *  - Find the first operator that has two operands before it.
 *  - Replace those three tokens with "op a b".
 *  - Repeat until one token remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Quadratic list rewrites; a stack is one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Scan postExp from left to right.
 *  - Push operands as strings onto the stack.
 *  - For an operator pop second, then first, and push ch + first + second.
 *  - The final stack.peek() is the prefix expression.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Operand order: pop second first, then first, and build op + first + second.
 *  - Multi-character operands need tokenization.
 *  - Invalid expressions cause stack underflow.
 *  - Result is a string concatenation; use StringBuilder for large inputs.
 */
public class PostfixToPrefix {
    // Same as PostfixToInfix, just iterate from end to start
    // add operands to stack
    // when operator is encountered, pop two operands from stack
    // create a string by concatenating the operator and two operands
    // push the resultant string back to stack
    // top of stack will contain prefix expression
    static String postToPre(String postExp) {
        if(postExp==null || postExp.isEmpty()) return postExp;
        Deque<String> stack = new ArrayDeque<>();
        for(int i=0;i<postExp.length();i++){
            char ch = postExp.charAt(i);
            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                stack.push(ch+"");
            }else{
                String second = stack.pop();
                String first = stack.pop();
                String exp = ch+first+second;
                stack.push(exp);
            }
        }

        return stack.peek();
    }
}
