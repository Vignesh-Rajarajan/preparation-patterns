package patterns.design.tries;

/**
 * Design a data structure that supports the following two operations:
 * void addWord(word)
 * bool search(word)
 * search(word) can search a literal word or
 * a regular expression string containing only letters a-z or .. A .
 * means it can represent any one letter.
 * addWord("bad")
 * addWord("dad")
 * addWord("mad")
 * search("pad") -> false
 * search("bad") -> true
 * search(".ad") -> true
 * search("b..") -> true
 */
/**
 * Problem: Design a dictionary supporting addWord(word) and search(word) where '.' matches any single letter.
 *
 * Approach 1: Brute Force - List of Words + Pattern Match (not implemented here)
 * Algorithm:
 *  - Keep a list of words.
 *  - addWord: append to the list.
 *  - search(pattern): for each word of the same length compare char by char, treating '.' as a wildcard.
 *  - Return true on the first match.
 * Time: add O(1), search O(n * L), Space: O(total chars)
 * Why not enough: every search checks every word.
 *
 * Approach 2: Trie + DFS for Wildcards
 * Algorithm:
 *  - addWord(word): walk from root creating children[c - 'a'] as needed and mark the last node isWord = true.
 *  - search(word): call searchUtil(words, 0, root) recursively over the characters.
 *  - If start == words.length, return root.isWord.
 *  - If words[start] == '.', try all 26 non-null children recursively and return true if any matches.
 *  - Otherwise follow children[words[start] - 'a'] if it exists, else return false.
 * Time: addWord O(L), search O(26^L) worst case, Space: O(total chars)
 *
 * Follow-ups / Watch out:
 *  - Worst case: many '.' chars cause fan-out up to 26^k - limit by grouping words by length, or prune with isWord.
 *  - '.' matches exactly one character, not an empty string.
 *  - Reaching a node does not mean a word - check isWord.
 *  - Pattern longer than any word returns false quickly.
 */
public class WordDictionary {
    TrieNode root;

    public WordDictionary() {
        this.root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode head = root;
        for (int i = 0; i < word.length(); i++) {
            if (head.children[word.charAt(i) - 'a'] == null) head.children[word.charAt(i) - 'a'] = new TrieNode();
            head = head.children[word.charAt(i) - 'a'];
        }

        head.isWord = true;

    }

    public boolean search(String word) {

        return searchUtil(word.toCharArray(), 0, root);
    }

    public boolean searchUtil(char[] words, int start, TrieNode root) {
        if (start == words.length) return root.isWord;

        if (words[start] == '.') {
            for (int i = 0; i < 26; i++) {
                if (root.children[i] != null && searchUtil(words, start + 1, root.children[i])) {
                    return true;
                }
            }
        } else {
            return root.children[words[start] - 'a'] != null && searchUtil(words, start + 1, root.children[words[start] - 'a']);
        }

        return false;
    }

    static class TrieNode {
        boolean isWord;
        TrieNode[] children;

        public TrieNode() {
            isWord = false;
            children = new TrieNode[26];
        }
    }
}

