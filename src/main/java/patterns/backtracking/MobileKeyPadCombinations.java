package patterns.backtracking;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 */
/**
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 * Problem: Return all letter combinations a phone-number digit string could represent.
 *
 * Method: letterCombinations()
 * Approach 1: Brute Force: nested loops (not implemented here)
 * Algorithm:
 *  - Nested loops: one loop per digit, each iterating over that digit's letters.
 *  - Append the chosen letter from each loop level to build one combination.
 *  - Add it to the result when the innermost loop is reached.
 *  - Only works if the number of digits is fixed and known at compile time.
 * Time: O(4^n * n), Space: O(n)
 * Why not enough: the loop nesting depth cannot depend on input length, so recursion or a queue is needed for arbitrary n.
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - Return an empty list if digits is empty; use the keypad array mapping digits to letters.
 *  - generateCombinations adds sb to result when startIndex == len.
 *  - For each ch in keypad[digits.charAt(startIndex) - '0'], append it and recurse with startIndex + 1.
 *  - deleteCharAt the last char to backtrack.
 * Time: O(4^n * n), Space: O(n)
 *
 * Method: letterCombinationsIterative()
 * Approach 3: Iterative BFS with Queue
 * Algorithm:
 *  - Start with ans containing "".
 *  - For each digit i, while the head of ans has length i, remove it as t.
 *  - Append t + s to ans for every letter s in mapping[x].
 *  - After all digits, ans holds all combinations.
 * Time: O(4^n * n), Space: O(4^n * n)
 *
 * Follow-ups / Watch out:
 *  - Empty or null digits: return an empty list, not [""].
 *  - Digits 0 and 1 map to no letters; decide whether to reject them or skip them.
 *  - Output size is the product of letters per digit (up to 4^n), so only print or stream when n is large.
 *  - Iterative (queue) vs recursive: the queue version avoids recursion depth and keeps BFS order.
 */
public class MobileKeyPadCombinations {

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        // 0 and 1 are not mapped to any characters, so we can ignore them
        String[] keypad = { "--", "00", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

        generateCombinations(digits, keypad, digits.length(), 0, new StringBuilder(), result);
        return result;
    }

    public void generateCombinations(String digits, String[] keypad, int len, int startIndex, StringBuilder sb,
            List<String> result) {
        if (startIndex == len) {
            result.add(sb.toString());
            return;
        }

        for (char ch : keypad[digits.charAt(startIndex) - '0'].toCharArray()) {
            sb.append(ch);
            generateCombinations(digits, keypad, len, startIndex + 1, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        new MobileKeyPadCombinations().letterCombinations("23").forEach(System.out::println);
    }

    public List<String> letterCombinationsIterative(String digits) {
        LinkedList<String> ans = new LinkedList<>();
        if (digits.isEmpty()) {
            return ans;
        }
        String[] mapping = { "0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
        ans.add("");
        for (int i = 0; i < digits.length(); i++) {
            int x = Character.getNumericValue(digits.charAt(i));
            while (ans.peek().length() == i) {
                String t = ans.remove();
                for (char s : mapping[x].toCharArray())
                    ans.add(t + s);
            }
        }
        return ans;
    }
}