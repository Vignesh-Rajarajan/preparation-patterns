package patterns.stack.simulation;

import java.util.ArrayDeque;
import java.util.Deque;

// s = "3[a2[c]]", return "accaccacc".
// s = "2[abc]3[cd]ef", return "abcabccdcdcdef".
/**
 * Problem: Decode strings of the form k[encoded_string], including nested ones.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the first "]" and its matching "[" before it.
 *  - Read the number before "[" and the string inside.
 *  - Replace "k[str]" with str repeated k times.
 *  - Repeat until no brackets remain.
 * Time: O(n * output), Space: O(output)
 * Why not enough: Repeated string rebuilds are expensive; stacks decode in one pass.
 *
 * Approach 2: Stack (count stack + string stack)
 * Algorithm:
 *  - On a digit, build num and push it to countStack.
 *  - On "[", push the current result to characterStack and start a fresh StringBuilder.
 *  - On "]", pop the previous string and tempCount; result = previous + result repeated tempCount times.
 *  - On a letter, append it to result; return result at the end.
 * Time: O(output length), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Counts may have multiple digits, e.g. "12[a]".
 *  - Nested patterns like "3[a2[c]]" need a stack or recursion.
 *  - Letters appear outside of brackets as well.
 *  - Output length can be large.
 */
public class DecodeString {
    public static String decodeString(String s) {
        if (s == null)
            return "";

        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<String> characterStack = new ArrayDeque<>();
        int start = 0;
        StringBuilder result = new StringBuilder();
        while (start < s.length()) {
            // whenever we see number, we push to countStack
            if (Character.isDigit(s.charAt(start))) {
                int num = 0;
                while (Character.isDigit(s.charAt(start))) {
                    num = num * 10 + s.charAt(start) - '0';
                    start++;
                }
                countStack.push(num);
            } else if (s.charAt(start) == '[') {
                // whenever we see a open brace we push the string we have to characterStack
                characterStack.push(result.toString());
                result = new StringBuilder();
                start++;
            } else if (s.charAt(start) == ']') {
                // whenever a closing brace comes, we pop the last seen countStack and last seen string
                // and replicate that string and stores in temp characterStack
                StringBuilder sb = new StringBuilder(characterStack.pop());
                int tempCount = countStack.pop();
                sb.append(result.toString().repeat(tempCount));
                result = sb;
                start++;
            } else {
                // whenever we see a char, we push to characterStack string
                result.append(s.charAt(start++));
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(decodeString("3[a2[c]]"));
    }
}