package patterns.design.tries;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Return all words that are a substring of another word in the array.
 *
 * Approach 1: Brute Force - Compare Every Pair of Words (not implemented here)
 * Algorithm:
 *  - For each word i, iterate through every other word j (j != i).
 *  - Check whether words[j].contains(words[i]).
 *  - If true, add words[i] to the result and stop checking this word.
 * Time: O(n^2 * L^2) worst case, Space: O(1) extra
 * Why not enough: pairwise contains() is slow; a suffix trie shares work.
 *
 * Approach 2: Suffix Trie with Counts
 * Algorithm:
 *  - For each word, insertSuffixes(word) inserts every suffix starting at i into the trie, incrementing node.cnt along the path.
 *  - Thus node.cnt counts how many times that substring occurs across all words.
 *  - For each word, search(word) walks the trie along its characters to the final node.
 *  - If node.cnt > 1, the word occurs more than once (inside another word), so add it to res.
 * Time: O(n * L^2), Space: O(n * L^2)
 *
 * Follow-ups / Watch out:
 *  - Duplicate words: two identical words contain each other - clarify whether that counts.
 *  - Count > 1 means the substring appears at least twice across all suffixes - careful when a word contains itself twice.
 *  - Aho-Corasick over all words is more memory-efficient for larger inputs.
 *  - Return order and duplicates in the result.
 */
public class SubstringMatch {
    public List<String> stringMatching(String[] words) {
        List<String> res = new ArrayList<>();
        Trie trie = new Trie();

        for (String word : words) {
            trie.insertSuffixes(word);
        }

        for (String word : words) {
            if (trie.search(word)) {
                res.add(word);
            }
        }

        return res;
    }

    static class TrieNode {
        TrieNode[] children;
        int cnt;

        TrieNode() {
            children = new TrieNode[26];
            cnt = 0;
        }
    }

    class Trie {
        TrieNode root;

        Trie() {
            root = new TrieNode();
        }

        void insertSuffixes(String word) {
            for (int i = 0; i < word.length(); i++) {
                TrieNode node = root;
                for (int j = i; j < word.length(); j++) {
                    int idx = word.charAt(j) - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new TrieNode();
                    }

                    node = node.children[idx];
                    node.cnt++;
                }
            }
        }

        boolean search(String word) {
            TrieNode node = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                node = node.children[idx];
            }
            return node.cnt > 1;
        }
    }

}
