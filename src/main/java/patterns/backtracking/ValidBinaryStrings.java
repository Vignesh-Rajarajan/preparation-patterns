package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros

//If problem involves fixed size/length → Use state-based completion
//If problem can lead to invalid states → Use explicit termination
//Some problems need both:
/**
 * https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros
 * Problem: Generate all binary strings of length n that have no two adjacent zeros.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all 2^n binary strings of length n.
 *  - For each, scan adjacent characters.
 *  - Keep the string only if no "00" appears.
 *  - Add kept strings to the result.
 * Time: O(n * 2^n), Space: O(n * 2^n)
 * Why not enough: it generates and checks 2^n strings, whereas backtracking only produces valid ones; both are exponential but valid count is Fibonacci(n+2).
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - dfs(result, sb, n) adds sb.toString() to result when sb.length() == n.
 *  - Append "0" only if sb is empty or the last char is '1', recurse, then deleteCharAt the last char.
 *  - Always append "1", recurse, then deleteCharAt the last char.
 * Time: O(n * 2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Count only: dp[i] = dp[i-1] + dp[i-2], no enumeration needed.
 *  - Lexicographic order: trying '0' before '1' gives sorted output; swapping the order breaks it.
 *  - n == 1 returns "0" and "1" (both valid).
 *  - Generalise to no k adjacent zeros or no "11" by tracking the run length.
 */
public class ValidBinaryStrings {

    // every substring of length 2 contains at least one "1".
    //111 (allowed because 1's can be consecutive)
    //110 (allowed because 0 follows 1)
    //101 (allowed because 0 follows and is followed by 1)
    public List<String> validStrings(int n) {
        List<String> result = new ArrayList<>();
        dfs(result, new StringBuilder(), n);
        return result;
    }

    public void dfs(List<String> result, StringBuilder sb, int n) {
        if (n == sb.length()) {
            result.add(sb.toString());
            return;
        }

        if (sb.isEmpty() || sb.charAt(sb.length() - 1) == '1') {
            sb.append("0");  // We can only append 0 if previous char was 1
            dfs(result, sb, n);
            sb.deleteCharAt(sb.length() - 1);
        }

        sb.append("1");  // We can always append 1 regardless of previous char
        dfs(result, sb, n);
        sb.deleteCharAt(sb.length() - 1);

    }

}
