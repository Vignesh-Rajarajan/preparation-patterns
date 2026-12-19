package patterns.stack.simulation;

import java.util.*;

// https://leetcode.com/problems/number-of-atoms/
/**
 * https://leetcode.com/problems/number-of-atoms/
 *
 * Problem: Parse a chemical formula with parentheses and return element counts in sorted order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the innermost "(...)" group with its multiplier.
 *  - Expand it in the string by repeating its contents the multiplier number of times.
 *  - Repeat until no brackets remain.
 *  - Count each element in the expanded string and sort the names.
 * Time: Exponential in the worst case (string blow-up), Space: exponential
 * Why not enough: Expanding the text may explode in size; merging counts maps on ")" avoids it.
 *
 * Approach 2: Stack of HashMaps
 * Algorithm:
 *  - Push a new HashMap on "(" to start a nested group.
 *  - On ")", pop top, read the following number as multiplier (default 1), and add its counts times multiplier into the new top.
 *  - For an element name (uppercase plus lowercase letters) read its digits (default 1) and add to stack.peek().
 *  - Pop the final map, sort the keys and build the string, appending counts greater than 1.
 * Time: O(n^2) worst case, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Multi-digit counts and multipliers must be parsed.
 *  - Element names are an uppercase letter followed by lowercase letters.
 *  - Counts of 1 are omitted in the output.
 *  - Output must be sorted alphabetically.
 */
public class AtomCounts {
    public String countOfAtoms(String formula) {

        var stack = new Stack<HashMap<String, Integer>>();
        stack.push(new HashMap<>());
        int len = formula.length();
        for (int i = 0; i < formula.length();) {

            if (formula.charAt(i) == '(') {
                stack.push(new HashMap<>());
                i++;
                continue;
            }
            if (formula.charAt(i) == ')') {
                Map<String, Integer> top = stack.pop();
                i++;
                int number = 0;
                int start = i;
                while (i < len && Character.isDigit(formula.charAt(i))){
                    i++;
                }
                int multiplier = start < i ? Integer.parseInt(formula.substring(start, i)) : 1;
                for (String key : top.keySet()) {
                    stack.peek().put(key, stack.peek().getOrDefault(key, 0) + top.get(key) * multiplier);
                }
                continue;
            }
            int start = i;
            i++;
            while (i < len && Character.isLowerCase(formula.charAt(i)))
                i++;
            String element = formula.substring(start, i);
            start = i;
            while (i < len && Character.isDigit(formula.charAt(i))) {
                i++;
            }
            int count = start < i ? Integer.parseInt(formula.substring(start, i)) : 1;
            stack.peek().put(element, stack.peek().getOrDefault(element, 0) + count);
        }

        Map<String, Integer> result = stack.pop();
        List<String> elements = new ArrayList<>(result.keySet());
        Collections.sort(elements);
        StringBuilder sb = new StringBuilder();
        for (String element : elements) {
            sb.append(element);
            int count = result.get(element);
            if (count > 1)
                sb.append(count);
        }
        return sb.toString();
    }

}
