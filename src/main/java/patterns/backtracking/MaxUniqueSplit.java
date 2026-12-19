package patterns.backtracking;

import java.util.HashSet;
import java.util.Set;

//https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/
/**
 * https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/
 * Problem: Split a string into the maximum number of unique non-empty substrings.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every way to cut the string: each of the n-1 gaps is either a cut or not (2^(n-1) splits).
 *  - For each split put the pieces in a set.
 *  - If all pieces are distinct, record the number of pieces.
 *  - Return the maximum count seen.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: it fully builds every split; the pruning (set.size() + remaining chars <= max) abandons hopeless branches early.
 *
 * Approach 2: Backtracking with Pruning
 * Algorithm:
 *  - dfs(s, index, set) prunes when set.size() + (s.length() - index) <= max.
 *  - When index >= s.length(), update max = Math.max(max, set.size()).
 *  - For i from index, take sub = s.substring(index, i + 1) and skip it if it is already in set.
 *  - Add sub, recurse with i + 1, then remove sub.
 * Time: O(2^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Constraint n <= 16 hints at exponential search; this is NP-hard in general, so no polynomial solution is expected.
 *  - Substrings must be non-empty and the pieces must cover the whole string with no overlaps.
 *  - Duplicate work with SplitUniqueSubstring; the only difference here is the extra pruning.
 *  - Reset the instance field max if the object is reused across test cases.
 */
public class MaxUniqueSplit {
    int max = 0;

    public int maxUniqueSplit(String s) {
        max = 0; // Reset for multiple test cases
        Set<String> set = new HashSet<>();
        dfs(s, 0, set);
        return max;
    }

    public void dfs(String s, int index, Set<String> set) {
        // --- PRUNING ---
        // If the current set size + remaining characters can't beat 'max', stop.
        if (set.size() + (s.length() - index) <= max) {
            return;
        }

        if (index >= s.length()) {
            max = Math.max(max, set.size());
            return;
        }

        for (int i = index; i < s.length(); i++) {
            String sub = s.substring(index, i + 1);
            if (!set.contains(sub)) {
                set.add(sub);
                dfs(s, i + 1, set);
                set.remove(sub);
            }
        }
    }
}
