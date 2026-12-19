package patterns.backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * tricky substring
 * https://leetcode.com/problems/restore-ip-addresses/
 */

/**
 * https://leetcode.com/problems/restore-ip-addresses/
 * Problem: Return all valid IP addresses that can be formed by inserting dots into a digit string.
 *
 * Method: restoreIpAddresses()
 * Approach 1: Brute Force with Nested Loops
 * Algorithm:
 *  - Choose lengths i, j, k in 1..3 for the first three parts using three nested loops.
 *  - Build first, second, third and fourth = remaining substring.
 *  - Validate each part with isValid (length <= 3, no leading zero, value 0-255).
 *  - If all are valid, add them joined by "." to result.
 * Time: O(1) (at most 3^3 splits), Space: O(1)
 *
 * Method: restoreIpAddressesDFS()
 * Approach 2: Backtracking
 * Algorithm:
 *  - backtrack(s, start, current, result) adds String.join(".", current) when current.size() == 4 and start == s.length().
 *  - For len from 1 to 3, take segment = s.substring(start, start + len), stopping if out of range.
 *  - Skip segments with a leading zero or a value above 255.
 *  - Add the segment, recurse with start + len, then removeLast().
 * Time: O(1) (at most 3^4 splits), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Leading zeros: "0.1.0.1" is valid but "01" or "010" is not; a segment of exactly "0" is allowed.
 *  - Length shortcut: return empty immediately if s.length() < 4 or > 12.
 *  - Non-digit characters or overflow: validate input before calling Integer.parseInt.
 *  - Generalise to IPv6 (8 groups of hex) or a variable number of segments k: the DFS version scales, the nested-loop version does not.
 */
public class RestoreIpAddresses {
    public List<String> restoreIpAddresses(String s) {
        if (s == null)
            return Collections.emptyList();
        List<String> result = new ArrayList<>();

        for (int i = 1; i < 4 && i < s.length(); i++) {
            String first = s.substring(0, i);
            if (isValid(first)) {
                for (int j = 1; j < 4 && j + i < s.length(); j++) {
                    String second = s.substring(i, i + j);
                    if (isValid(second)) {
                        for (int k = 1; i + j + k < s.length() && k < 4; k++) {
                            String third = s.substring(i + j, i + j + k);
                            String fourth = s.substring(i + j + k);
                            if (isValid(third) && isValid(fourth)) {
                                result.add(first + "." + second + "." + third + "." + fourth);
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    public boolean isValid(String part) {
        if (part == null || part.length() > 3)
            return false;

        if (part.length() > 1 && part.charAt(0) == '0')
            return false;

        int address = Integer.parseInt(part);

        return address >= 0 && address <= 255;
    }

    public List<String> restoreIpAddressesDFS(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int start, List<String> current, List<String> result) {
        // Base case: If we have 4 parts and used all characters
        if (current.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", current));
            }
            return;
        }

        // Try segments of length 1, 2, and 3
        for (int len = 1; len <= 3; len++) {
            if (start + len > s.length()) break;

            String segment = s.substring(start, start + len);

            // Validation:
            // 1. No leading zeros (unless the segment is just "0")
            // 2. Value must be <= 255
            if ((segment.startsWith("0") && segment.length() > 1) ||
                    (len == 3 && Integer.parseInt(segment) > 255)) {
                continue;
            }

            current.add(segment);
            backtrack(s, start + len, current, result);
            current.removeLast(); // Backtrack
        }
    }
}