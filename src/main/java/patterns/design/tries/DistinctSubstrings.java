package patterns.design.tries;

/**
 * Problem: Count the number of distinct substrings of a lowercase string s (including the empty one).
 *
 * Approach 1: Brute Force - HashSet of All Substrings (not implemented here)
 * Algorithm:
 *  - Create a HashSet of strings.
 *  - For i from 0 to n-1 and j from i+1 to n, add s.substring(i, j) to the set.
 *  - Return set.size() + 1 (for the empty substring).
 * Time: O(n^3) (substring creation and hashing), Space: O(n^3)
 * Why not enough: stores every substring explicitly.
 *
 * Approach 2: Trie of All Suffixes
 * Algorithm:
 *  - For each start index i, walk the trie from root and insert chars s[i..n-1] one by one.
 *  - Each time children[ch - 'a'] is null, create the node and increment distinctCount (a new unique substring).
 *  - Move currentNode down to the child and continue to the end of the string.
 *  - Return distinctCount + 1 to include the empty substring.
 * Time: O(n^2), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Whether the empty substring counts is explicit in the problem (+1 here).
 *  - A suffix automaton or suffix array + LCP counts in O(n) / O(n log n) instead of the O(n^2) trie.
 *  - Alphabet beyond lowercase letters needs a map-based trie instead of a 26-array.
 *  - Memory O(n^2) nodes can be large for long strings.
 */
public class DistinctSubstrings {

    public int distinctSubstrings(String s) {
        TrieNode root = new TrieNode();
        int distinctCount = 0;

        for (int i = 0; i < s.length(); i++) {
            TrieNode currentNode = root;
            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);
                if (currentNode.children[ch - 'a'] == null) {
                    currentNode.children[ch - 'a'] = new TrieNode();
                    distinctCount++;
                }
                currentNode = currentNode.children[ch - 'a'];
            }
        }

        return distinctCount + 1; // +1 for the empty substring
    }

    static class TrieNode {
        TrieNode[] children;
        int count;

        TrieNode() {
            children = new TrieNode[26];
            count = 0;
        }
    }
}
