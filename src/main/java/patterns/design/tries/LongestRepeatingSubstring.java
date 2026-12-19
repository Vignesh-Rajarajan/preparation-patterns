package patterns.design.tries;

/**
 * https://leetcode.com/problems/longest-repeating-substring
 * // revise tricky
 */
/**
 * https://leetcode.com/problems/longest-repeating-substring
 * Problem: Return the length of the longest substring that occurs at least twice in S.
 *
 * Approach 1: Brute Force - Compare All Substrings (not implemented here)
 * Algorithm:
 *  - For every length L from n-1 down to 1.
 *  - Put every substring of that length into a HashSet.
 *  - If a duplicate is found, return L.
 *  - Return 0 if none.
 * Time: O(n^3), Space: O(n^2)
 * Why not enough: creating and hashing substrings is cubic.
 *
 * Approach 2: Trie of All Suffixes
 * Algorithm:
 *  - For each start index i, walk the trie from root along S[i..n-1] using cur.next[A[j] - 'a'].
 *  - If the child node is missing, create it (this substring is seen for the first time) and move to it.
 *  - If the child already exists, the substring S[i..j] was seen before, so update res = max(res, j - i + 1).
 *  - Move cur to the existing child and continue; return res at the end.
 * Time: O(n^2), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Substrings may overlap (e.g. "aaaaa" -> 4).
 *  - Binary search on length + rolling hash (Rabin-Karp) gives O(n log n) average, but beware hash collisions.
 *  - Suffix array with LCP gives the exact answer in O(n log n).
 *  - Binary search is valid because if length L repeats, every shorter length also repeats.
 */
public class LongestRepeatingSubstring {


    public int longestRepeatingSubstring(String S) {
        char[] A = S.toCharArray();
        int res = 0;
        TrieNode root = new TrieNode();
        for (int i = 0; i < S.length(); i++) {
            TrieNode cur = root;
            for (int j = i; j < S.length(); j++) {
                if (cur.next[A[j] - 'a'] == null) {
                    TrieNode newNode = new TrieNode();
                    cur.next[A[j] - 'a'] = newNode;
                    cur = newNode;
                } else {
                    res = Math.max(res, j - i + 1);
                    cur = cur.next[A[j] - 'a'];
                }
            }
        }
        return res;
    }

    class TrieNode {
        TrieNode[] next;

        public TrieNode() {
            next = new TrieNode[26];
        }
    }
}
