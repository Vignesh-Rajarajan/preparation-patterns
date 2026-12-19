package patterns.stack.monotonicstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * https://leetcode.com/problems/remove-k-digits
 */

/**
 * https://leetcode.com/problems/remove-k-digits
 *
 * Problem: Remove k digits from a number string to make the smallest possible number.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat k times.
 *  - Scan from the left to find the first digit greater than its next digit (or the last digit).
 *  - Delete that digit.
 *  - Strip leading zeros and return "0" if empty.
 * Time: O(n * k), Space: O(n)
 * Why not enough: Rescanning for each removal is quadratic; a monotonic stack removes digits in one pass.
 *
 * Approach 2: Monotonic Stack (increasing)
 * Algorithm:
 *  - If k == num.length() return "0".
 *  - For each digit pop while k > 0 and stack.peek() > digit (k--), then push digit.
 *  - If k remains, pop k more from the top (largest digits).
 *  - Build the string in reverse order, strip leading zeros, return "0" if empty.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Leading zeros must be stripped but the result "0" must remain.
 *  - If k is left over after the scan, remove from the end.
 *  - k == length returns "0".
 *  - The number is a string because it may exceed long.
 */
public class RemoveKDigits {
    //Core Idea: Monotonically Increasing Stack
    // Notice that removing a larger digit that comes before a
    // smaller digit seems to reduce the number most effectively.
    //  num = "4321", k = 2 the smallest is "21."
    //  How did we get there? "By removing 4 and 3."
    // 14232191
    public static String removeKdigits(String num, int k) {
        if (k == num.length()) return "0"; // Edge case: remove all digits

        Deque<Character> stack = new ArrayDeque<>();

        for (char digit : num.toCharArray()) {
            while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }

        // Remove extra digits if k is still greater than 0
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }

        // Build the final number string
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        result.reverse();

        // Remove leading zeros
        while (result.length() > 1 && result.charAt(0) == '0') {
            result.deleteCharAt(0);
        }

        return result.length() == 0 ? "0" : result.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeKdigits("14232191", 3));
    }
}