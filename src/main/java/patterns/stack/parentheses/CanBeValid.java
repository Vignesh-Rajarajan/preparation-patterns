package patterns.stack.parentheses;

/**
 * https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid
 * Idea :
 *     Idea is similar to other Balance Parentheses related problems. i.e we check the balance of ( and ) brackets.
 *     And whenever number of ) exceeds number of ( , we can say that it is unbalanced from start.
 *     And whenever number of ( exceeds number of ) , we can say that it is unbalanced from end ( this one is trivial).
 *     This can be done by incrementing when we see opening ( bracket and decrementing vice versa.
 */
/**
 * https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid
 *
 * Problem: Check whether a parentheses string with locked/unlocked positions can be made valid.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - List all unlocked positions.
 *  - Try each of the 2^u assignments of "(" or ")".
 *  - Validate each assignment with a balance counter.
 *  - Return true if any is valid.
 * Time: O(2^u * n), Space: O(n)
 * Why not enough: Exponential; greedy counting over two passes checks feasibility directly.
 *
 * Approach 2: Greedy Counting (two passes)
 * Algorithm:
 *  - If n is odd, return false.
 *  - Left to right: if locked.charAt(i) == '0' or s.charAt(i) == '(' then open++, else close++; return false if close > open.
 *  - Right to left: if unlocked or s.charAt(i) == ')' then close++, else open++; return false if open > close.
 *  - Return true if both passes succeed.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Odd length is never valid.
 *  - Locked positions cannot change; unlocked ones are wildcards.
 *  - Both passes are required: left to right catches excess ")", right to left excess "(".
 *  - Asked for the minimum number of changes it becomes a different problem.
 */
public class CanBeValid {

    public boolean canBeValid(String s, String locked) {
        int n = s.length();
        if (n % 2 != 0) return false;

        int open = 0;
        int close = 0;

        // First check balance from left to right
        // For opening '(' brackets
        for (int i = 0; i < n; i++) {

            // If either char is ( or it is unlocked,
            // We can increment open balance
            if (locked.charAt(i) == '0' || s.charAt(i) == '(') open++;
            else close++; // otherwise, decrement balance, since it is ) and also locked

            // Since balance is negative, we have more ')'.
            // And there is no unlocked char available
            // SO, it is invalid string for sure
            if (close > open) return false;
        }

        open = 0;
        close = 0;
        // Then also check balance from right to left
        // For closing ')' brackets
        for (int i = n - 1; i >= 0; i--) {

            // If either char is ) or it is unlocked,
            // We can increment balance
            if (locked.charAt(i) == '0' || s.charAt(i) == ')') close++;
            else open++;

            // Since balance is negative, we have more '('.
            // And there is no unlocked char available
            // SO, it is invalid string for sure

            if (open > close) return false;
        }

        return true;
    }
}
