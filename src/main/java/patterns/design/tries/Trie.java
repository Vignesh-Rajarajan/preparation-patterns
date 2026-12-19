package patterns.design.tries;

/**
 * Problem: Implement a Trie (prefix tree) with insert, search and startsWith.
 *
 * Approach 1: Brute Force - HashSet of Words + Linear Prefix Scan (not implemented here)
 * Algorithm:
 *  - Keep a HashSet of inserted words.
 *  - insert: add word to the set.
 *  - search: set.contains(word).
 *  - startsWith(prefix): iterate over every word and check startsWith.
 * Time: insert/search O(L), startsWith O(n * L), Space: O(total chars)
 * Why not enough: prefix queries scan all words.
 *
 * Approach 2: Trie with 26-Children Array
 * Algorithm:
 *  - insert(word): walk from root, creating children[ch - 'a'] when null, then set isEndOfWord = true on the last node.
 *  - findNode(str): walk the characters of str and return null if a child is missing, else the final node.
 *  - search(word): findNode(word) is non-null and its isEndOfWord is true.
 *  - startsWith(prefix): findNode(prefix) is non-null.
 * Time: O(L) per operation, Space: O(total chars * 26)
 *
 * Follow-ups / Watch out:
 *  - Array of 26 children vs a HashMap: arrays are faster but use more memory, maps support Unicode.
 *  - search needs isEnd, startsWith does not.
 *  - Delete: unmark isEnd and prune nodes with no children.
 *  - Thread safety and persistence (serialise as a compressed radix tree).
 */
class Trie {
    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode(' '); // Root with empty character
    }

    /**
     * Inserts a word into the trie.
     */
    public void insert(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode(ch);
            }
            current = current.children[index];
        }
        current.isEndOfWord = true;
    }

    /**
     * Returns true if the word is in the trie.
     */
    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    /**
     * Returns true if there is any word in the trie that starts with the prefix.
     */
    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    /**
     * Helper method to find the node corresponding to a string.
     */
    private TrieNode findNode(String str) {
        TrieNode current = root;

        for (char ch : str.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                return null;
            }
            current = current.children[index];
        }
        return current;
    }

    private static class TrieNode {
        char value;
        TrieNode[] children;
        boolean isEndOfWord;

        TrieNode(char value) {
            this.value = value;
            this.children = new TrieNode[26]; // For English lowercase letters
            this.isEndOfWord = false;
        }
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */