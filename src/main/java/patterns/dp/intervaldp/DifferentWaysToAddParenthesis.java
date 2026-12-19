package patterns.dp.intervaldp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//https://leetcode.com/problems/different-ways-to-add-parentheses/
/**
 * Problem: Return all possible results of computing an expression by adding parentheses in different ways.
 * https://leetcode.com/problems/different-ways-to-add-parentheses/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Scan the expression for each operator.
 *  - Split into left and right sub-expressions at that operator and recursively compute all results of each side.
 *  - Combine every (left, right) pair using that operator and collect the results.
 * Time: O(Catalan(n)), Space: O(Catalan(n))
 * Why not enough: the same sub-expressions get solved repeatedly, which the memo map avoids.
 *
 * Approach 2: Divide and Conquer + Memoization
 * Algorithm:
 *  - State: memo[expression] = list of all possible results for that expression.
 *  - Base: no operator found -> the expression is a number, results = [Integer.parseInt(expression)].
 *  - Transition: for each operator at index i, solve left = substring(0, i) and right = substring(i+1), combine every (l, r) pair using +, - or *.
 *  - Answer: diffWaysToCompute(expression).
 * Time: O(Catalan(n)) (reduced by memoization), Space: O(Catalan(n))
 *
 * Follow-ups / Watch out:
 *  - The output size is Catalan-bound, so memoisation helps but cannot make the worst case polynomial.
 *  - Pitfall: numbers can have multiple digits; split only on operators and parse with Integer.parseInt.
 *  - Duplicates in the result list are expected (different parenthesisations can give equal values).
 *  - Follow-up: count the ways instead of listing them, or return the parenthesised strings.
 */
public class DifferentWaysToAddParenthesis {
    // Memoization map to store results of previously calculated expressions
    private Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        // If we've seen this expression before, return the cached result
        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // If the character is an operator, split and solve recursively
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int l : left) {
                    for (int r : right) {
                        if (c == '+') results.add(l + r);
                        else if (c == '-') results.add(l - r);
                        else results.add(l * r);
                    }
                }
            }
        }

        // Base case: If no operators were found, the expression is just a number
        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }

        // Cache the result before returning
        memo.put(expression, results);
        return results;
    }
}