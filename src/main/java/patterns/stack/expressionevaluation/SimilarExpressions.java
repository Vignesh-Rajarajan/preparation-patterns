package patterns.stack.expressionevaluation;

/**
 * https://www.geeksforgeeks.org/check-two-expressions-brackets/
 */
//unresolved
/**
 * https://www.geeksforgeeks.org/check-two-expressions-brackets/
 *
 * Problem: Check whether two expressions with brackets are equivalent by expanding the signs inside brackets.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each variable occurrence, find all enclosing bracket pairs.
 *  - Multiply the sign of every enclosing bracket (the sign just before "(") to get its net sign.
 *  - Accumulate net signs per variable in a map for both expressions.
 *  - Expressions are similar if all coefficients match.
 * Time: O(n * d) where d is nesting depth, up to O(n^2), Space: O(n)
 * Why not enough: Recomputing signs per character is wasteful; a single scan with a sign stack is enough.
 *
 * Approach 2: Bracket Sign Scan
 * Algorithm:
 *  - Scan query; on "(" remember the preceding sign as symbol and startIndex = i + 1.
 *  - On ")" set endIndex = i - 1 and call solve(symbol, startIndex, endIndex, query).
 *  - solve() walks the bracket contents and flips signs when symbol is negative.
 *  - Print the expanded expression for comparison with the response.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Nested brackets multiply signs, not just flip once.
 *  - Same variable can appear several times and cancel (a - a), so compare counts not presence.
 *  - Spaces and unmatched brackets need validation.
 *  - Only + and - are supported, no multiplication.
 */
public class SimilarExpressions {

    public static void main(String[] args) {

        System.out.println('+' * '-');

        String query = "-(a+b+c)";
        String response = "-a-b-c";

        checkExpression(query.toCharArray(), response.toCharArray());
    }

    private static void checkExpression(char[] query, char[] response) {

        char symbol = 0;
        int startIndex = 0;
        int endIndex = 0;
        for (int i = 0; i < query.length; i++) {
            if (query[i] == '(') {
                symbol = query[i - 1];
                startIndex = i + 1;
            } else if (query[i] == ')') {
                endIndex = i - 1;
                solve(symbol, startIndex, endIndex, query);

            }
        }
    }

    private static void solve(char symbol, int startIndex, int endIndex, char[] query) {

        for (int i = startIndex; i <= endIndex; i++) {
            char temp = 0;
            if (query[startIndex] == '-') {
                temp = '-' * '+';
                query[i] = temp;
            } else if (symbol == '+') {
                temp = '-';
                query[i] = temp;
            } else if (Character.isLetter(query[startIndex])) {
                if (startIndex == i) {
                    query[startIndex - 1] = temp;
                }
                System.out.print(query[startIndex]);
            }
            System.out.print(temp);
        }
    }
}