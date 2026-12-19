package patterns.strings;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/reorder-data-in-log-files/

You have an array of logs.  Each log is a space delimited string of words.

For each log, the first word in each log is an alphanumeric identifier.  Then, either:

Each word after the identifier will consist only of lowercase letters, or
Each word after the identifier will consist only of digits.
We will call these two varieties of logs letter-logs and digit-logs.  It is guaranteed that each log has at least one word after its identifier.

Reorder the logs so that all of the letter-logs come before any digit-log.
The letter-logs are ordered lexicographically ignoring identifier, with the identifier used in case of ties.
The digit-logs should be put in their original order.

Input: logs = ["dig1 8 1 5 1","let1 art can","dig2 3 6","let2 own kit dig","let3 art zero"]
Output: ["let1 art can","let3 art zero","let2 own kit dig","dig1 8 1 5 1","dig2 3 6"]
*/

/**
 * https://leetcode.com/problems/reorder-data-in-log-files/
 * Problem: Reorder logs so letter-logs come first (sorted by content, then identifier) and digit-logs keep original order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Separate logs into letter-logs and digit-logs in one pass.
 *  - Sort letter-logs with a simple comparator on content then identifier.
 *  - Keep digit-logs in original order.
 *  - Concatenate letter-logs followed by digit-logs.
 * Time: O(n log n * m), Space: O(n * m)
 * Why not enough: this is essentially the same cost; the single comparator avoids the extra lists.
 *
 * Approach 2: Custom Comparator Sort
 * Algorithm:
 *  - Sort logs with a comparator; split each log into identifier and content using split(" ", 2).
 *  - Determine isDigit1 / isDigit2 from the first character of the content.
 *  - If both are letter-logs, compare contents, and break ties with the identifiers.
 *  - If both are digit-logs, return 0 to keep their original (stable) order.
 *  - Otherwise place the letter-log before the digit-log (return 1 or -1).
 * Time: O(n log n * m), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - Digit-logs must stay stable - Arrays.sort on objects is stable, so returning 0 works.
 *  - Comparator must be consistent: a letter-log always before a digit-log.
 *  - Ties on content are broken by the identifier; splitting with a limit of 2 keeps the content intact.
 *  - Precompute the split once per log if comparisons dominate.
 */
class ReorderLogs {
    public static String[] reorderLogFiles(String[] logs) {
        Arrays.sort(logs, (s1, s2) -> {
            String[] split1 = s1.split(" ", 2); // splits arr in to 2 parts
            String[] split2 = s2.split(" ", 2);

            boolean isDigit1 = Character.isDigit(split1[1].charAt(0));
            boolean isDigit2 = Character.isDigit(split2[1].charAt(0));

            if (!isDigit1 && !isDigit2) {
                // both letter-logs.
                int comp = split1[1].compareTo(split2[1]);
                if (comp == 0)
                    return split1[0].compareTo(split2[0]);

                    return comp;
            } else if (isDigit1 && isDigit2) {
                // both digit-logs. So keep them in original order
                return 0;
            } else if (isDigit1) {
                // first is digit, second is letter. bring letter to forward.
                return 1;
            } else {
                // first is letter, second is digit. keep them in this order.
                return -1;
            }
        });
        return logs;
    }

    public static void main(String[] args) {
        String[] string = {"dig1 8 1 5 1", "yet1 art can", "dig2 3 6", "let2 own kit dig", "let3 art zero"};
        System.out.println(Arrays.toString(reorderLogFiles(string)));
    }
}