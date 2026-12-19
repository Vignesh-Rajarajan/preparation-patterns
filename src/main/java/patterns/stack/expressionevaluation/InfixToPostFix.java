package patterns.stack.expressionevaluation;

import java.util.*;

/**
 * Problem: Convert an infix expression to postfix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Fully parenthesise the expression by precedence and associativity.
 *  - Repeatedly pick the leftmost highest-precedence operator with its two adjacent operands.
 *  - Rewrite them as "a b op" and treat the result as one operand.
 *  - Repeat until one operand remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Repeated rewriting is quadratic; Shunting Yard handles precedence with a single stack pass.
 *
 * Approach 2: Stack (Shunting Yard)
 * Algorithm:
 *  - priorityMap gives precedence: ^ > * and / > + and -.
 *  - Append operands directly to sb; push "(" on the stack.
 *  - On ")" pop to sb until "(" is found, then pop "(".
 *  - For an operator pop while the top has priority >= ch, then push ch; finally pop the rest into sb.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - "^" is right associative: pop while priority > ch for it, not >=.
 *  - Multi-digit or multi-letter operands need tokenization.
 *  - Unbalanced parentheses should be detected (stack not empty or missing "(").
 *  - Unary minus requires special handling.
 */
public class InfixToPostFix {
    public static String infixToPostfix(String s) {
        if(s==null || s.isEmpty()) return s;

        Map<Character,Integer> priorityMap = new HashMap<>();
        priorityMap.put('^',3);
        priorityMap.put('*',2);
        priorityMap.put('/',2);
        priorityMap.put('+',1);
        priorityMap.put('-',1);
        priorityMap.put('(',-1);
        priorityMap.put(')',-1);

        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);

            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                sb.append(ch);
            }else if(ch == '('){
                stack.push(ch);
            }else if(ch==')'){
                while(!stack.isEmpty() && stack.peek()!='('){
                    sb.append(stack.pop());
                }
                stack.pop();
            }else{
                while (!stack.isEmpty() && priorityMap.get(stack.peek()) >= priorityMap.get(ch)) {
                    sb.append(stack.pop());
                }
                stack.push(ch);
            }

        }

        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }

        return sb.toString();


    }
}
