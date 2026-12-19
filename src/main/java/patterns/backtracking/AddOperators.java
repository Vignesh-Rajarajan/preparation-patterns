package patterns.backtracking;

import java.util.*;

/**
 * https://leetcode.com/problems/expression-add-operators/
 * Problem: Insert +, - or * between the digits of num so the expression evaluates to target; return all such expressions.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every choice for each of the n-1 gaps between digits: nothing, '+', '-' or '*'.
 *  - Reject any operand with a leading zero (e.g. 05).
 *  - Evaluate each complete expression from scratch, honouring '*' precedence (e.g. with a stack).
 *  - Add the expression to the result if its value equals target.
 * Time: O(4^n * n), Space: O(n)
 * Why not enough: the DFS keeps the running value and last operand, so it evaluates in O(1) per step and prunes leading-zero operands early instead of re-parsing every expression.
 *
 * Approach 2: Backtracking (DFS)
 * Algorithm:
 *  - dfs tracks the expression expr, running value calcVal, and last operand preNum at position pos.
 *  - For i from pos, take curNum = num.substring(pos, i + 1); break on leading zeros (i != pos and num.charAt(pos) == '0').
 *  - At pos == 0 just append curNum; otherwise try '+' (calcVal + curNum), '-' (calcVal - curNum) and '*' (calcVal - preNum + preNum * curNum).
 *  - After each recursion reset expr.setLength(len); at pos == num.length() add expr if calcVal == target.
 * Time: O(4^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Overflow: operands such as "2147483648" or products exceed int, so keep calcVal and preNum as long.
 *  - Leading zeros: "105" must yield 1*0+5 but never 1*05; "00" can only be 0+0, 0-0, 0*0.
 *  - Only the count of expressions needed? Memoize on (pos, value, lastOperand) is rarely helpful; plain DFS still dominates.
 *  - Empty num or a single digit: return [] unless the digit equals target (single digit with no operator is valid).
 */
public class AddOperators {

    /**
     * When we use dfs to do this question, the most tricky part is that how to deal with multiplication. For every
     * addition and subtraction, we're just directly adding or subtracting the new number. However, for multiplication,
     * we should multiply current number and previous number firstly, and then add previous number.
     * So we can use a variable preNum to record every previous number in each recursion step. If current recursive
     * call is trying multiplication, we should use previous calculation value subtract previous number, and then
     * adding multiplication result between previous number and current number.
     * */
    public List<String> addOperators(String num, int target) {
        if (num.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        dfs(result, num, target, new StringBuilder(), 0, 0, 0);
        return result;
    }

    /**
     * @param result: result list to store valid expressions
     * @param num: input num candidates
     * @param target: input target number
     * @param expr: current expression string
     * @param calcVal: current calculation value
     * @param preNum: previous number, in order to multiply current number if we want to put * between preNum and curNum
     * @param pos: current index in the input num array
     * */
    public void dfs(List<String> result, String num, int target, StringBuilder expr, long calcVal, long preNum, int pos) {
        if (pos == num.length()) {
            if (calcVal == target) {
                result.add(expr.toString());
            }
            return;
        }

        int len = expr.length();
        for (int i = pos; i < num.length(); i++) {
            //To avoid cases where we have 1 + 05 or 1 * 05 since 05 won't be a
            //valid operand.
            if (i != pos && num.charAt(pos) == '0') {
                break;
            }
            long curNum = Long.parseLong(num.substring(pos, i + 1));

            if (pos == 0) {
                expr.append(curNum);
                dfs(result, num, target, expr, curNum, curNum, i + 1);
                expr.setLength(len);
            } else {
                expr.append('+').append(curNum);
                dfs(result, num, target, expr, calcVal + curNum, curNum, i + 1);
                expr.setLength(len);

                expr.append('-').append(curNum);
                dfs(result, num, target, expr, calcVal - curNum, -curNum, i + 1);
                expr.setLength(len);

                expr.append('*').append(curNum);
                dfs(result, num, target, expr, calcVal - preNum + preNum * curNum, preNum * curNum, i + 1);
                expr.setLength(len);
            }
        }
    }
}
