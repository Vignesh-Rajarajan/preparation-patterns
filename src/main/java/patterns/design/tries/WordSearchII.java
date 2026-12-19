package patterns.design.tries;

import java.util.ArrayList;
import java.util.List;

/**
 * TODO- revision
 * https://leetcode.com/problems/word-search-ii/
 */
/**
 * https://leetcode.com/problems/word-search-ii/
 * Problem: Find all words from a list that can be formed on a board by adjacent letters (each cell used once per word).
 *
 * Approach 1: Brute Force - Search Each Word Independently (not implemented here)
 * Algorithm:
 *  - For each word in the list run a separate DFS over the board (word search I).
 *  - For each starting cell, try to match the word letter by letter via 4-direction moves.
 *  - Mark visited cells and unmark on backtrack.
 *  - Collect the word if a path exists.
 * Time: O(W * m * n * 4^L), Space: O(L) recursion
 * Why not enough: repeats the same board exploration for every word instead of sharing prefixes in a trie.
 *
 * Approach 2: Trie + Backtracking DFS
 * Algorithm:
 *  - buildTrie(words) inserts every word and stores the full word in the node.word of its last node.
 *  - For every cell (i, j) of the board, start dfs(board, i, j, root, res).
 *  - In dfs, return if the cell is '#' or p.children[c - 'a'] is null; otherwise move p to that child.
 *  - If p.word != null, add it to res and set p.word = null to de-duplicate.
 *  - Mark board[i][j] = '#', recurse in 4 directions, then restore board[i][j] = c (backtrack).
 * Time: O(m * n * 4^L), Space: O(total chars in words)
 *
 * Follow-ups / Watch out:
 *  - Deduplicate results - set node.word = null after finding it.
 *  - Prune dead trie branches after matching to speed up later searches.
 *  - Cell cannot be reused within one word path; restore it on backtrack.
 *  - Large boards/word lists: trie memory and recursion depth need care.
 */
public class WordSearchII {
    public List<String> findWords(char[][] board, String[] words) {
        List<String> res = new ArrayList<>();
        TrieNode root = buildTrie(words);
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, res);
            }
        }
        return res;
    }

    public void dfs(char[][] board, int i, int j, TrieNode p, List<String> res) {
        char c = board[i][j];
        if (c == '#' || p.children[c - 'a'] == null) return;
        p = p.children[c - 'a'];
        if (p.word != null) {   // found one
            res.add(p.word);
            p.word = null;     // de-duplicate
        }

        board[i][j] = '#';
        if (i > 0) dfs(board, i - 1, j, p, res);
        if (j > 0) dfs(board, i, j - 1, p, res);
        if (i < board.length - 1) dfs(board, i + 1, j, p, res);
        if (j < board[0].length - 1) dfs(board, i, j + 1, p, res);
        board[i][j] = c;
    }

    public TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode p = root;
            for (char c : w.toCharArray()) {
                int i = c - 'a';
                if (p.children[i] == null) p.children[i] = new TrieNode();
                p = p.children[i];
            }
            p.word = w;
        }
        return root;
    }

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }
}
