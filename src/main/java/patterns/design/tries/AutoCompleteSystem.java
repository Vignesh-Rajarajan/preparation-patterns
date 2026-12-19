package patterns.design.tries;

import java.util.*;

/**
 * tricky trie
 * https://cheonhyangzhang.gitbooks.io/leetcode-solutions/content/642-design-search-autocomplete-system.html
 */
/**
 * Problem: Design a search autocomplete system returning the top 3 hot sentences for each typed prefix.
 *
 * Approach 1: Brute Force - HashMap + Scan with Prefix (not implemented here)
 * Algorithm:
 *  - Keep a HashMap sentence -> count.
 *  - On each typed char append it to the current prefix.
 *  - Scan all sentences, keeping those that start with the prefix.
 *  - Sort by count descending then lexicographically and return the first 3.
 * Time: O(n * L + n log n) per input, Space: O(n * L)
 * Why not enough: every keystroke re-scans and sorts all sentences.
 *
 * Approach 2: Trie with per-node frequency map
 * Algorithm:
 *  - add(s, count): walk/create TrieNode children for each char of s and update curr.counts[s] += count at every node on the path.
 *  - input(c): if c == '#', add(prefix, 1), reset prefix and return an empty list.
 *  - Otherwise append c to prefix and walk the trie from root along prefix; return empty list if a char is missing.
 *  - Push every entry of the reached node's counts into a size-3 PriorityQueue (min-heap by count, ties by reverse lexicographic order).
 *  - Pop the heap into the result, inserting at index 0 so the best sentence comes first.
 * Time: O(L) to add, O(L + m log 3) per input (m = sentences under prefix), Space: O(total chars * sentences)
 *
 * Follow-ups / Watch out:
 *  - '#' ends the sentence: save it (increment count) and reset the prefix.
 *  - Ties are broken by ASCII order - sort comparator must match exactly.
 *  - Once the prefix has no match, remember a dead node so subsequent chars stay empty cheaply.
 *  - Memory: storing counts at every trie node is heavy - store top-k lists per node or sentence ids instead; scale via sharding by prefix.
 */
class AutoCompleteSystem {

   static class TrieNode {
       Map<Character, TrieNode> children;
       Map<String, Integer> counts;
       boolean isWord;

       public TrieNode() {
           children = new HashMap<>();
           counts = new HashMap<>();
           isWord = false;
       }
   }

   TrieNode root; // points to the root of the trie to be initialised
   String prefix; // concat and stores the input char sequence from main function

   public AutoCompleteSystem(String[] sentences, int[] times) {
       root = new TrieNode();
       prefix = "";
        // for the given word and freq value we proceed to add it to trie
       for (int i = 0; i < sentences.length; i++) {
           add(sentences[i], times[i]);
       }
   }

   private void add(String s, int count) {
       TrieNode curr = root;
       for (char c : s.toCharArray()) {
           curr.children.putIfAbsent(c, new TrieNode());
           curr = curr.children.get(c);
           // for every node in the trie(which has one char val)
           //the counts map will store the original word along with it's freq value
           // for the given input 'i love leetcode' and 'i love you'
           // the trie    Node(i) => Map(i love leetcode -> 2, i love you->5, island->3, ironman->2)
           //              /
           //           Node(' ') => Map(i love leetcode -> 2, i love you->5)

           // the trie    Node(i) => Map(i love leetcode -> 2, i love you->5, island->3, ironman->2)
           //               \
           //           Node('s') => Map(island->3)
           curr.counts.put(s, curr.counts.getOrDefault(s, 0) + count);
       }
       curr.isWord = true;
   }

   public List<String> input(char c) {
       if (c == '#') {
           add(prefix, 1);
           prefix = "";
           return new ArrayList<>();
       }
       prefix = prefix + c;

       TrieNode curr = root;

       for (char ch : prefix.toCharArray()) {
           if (!curr.children.containsKey(ch)) {
               return new ArrayList<>();
           }
           curr = curr.children.get(ch);
       }

       Comparator<Map.Entry<String, Integer>> cmp = (a, b) -> a.getValue().equals(b.getValue()) ?
               b.getKey().compareTo(a.getKey()) :
               a.getValue() - b.getValue();
       PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(cmp);
       int k = 3;
       for (Map.Entry<String, Integer> entry : curr.counts.entrySet()) {
           pq.offer(entry);
           while (!pq.isEmpty() && pq.size() > k) {
               pq.poll();
           }
       }

       ArrayList<String> res = new ArrayList<>();
       while (!pq.isEmpty()) {
           res.add(0, pq.poll().getKey());
       }
       return res;
   }

   public static void main(String[] args) {
       String[] sentences = { "i love you", "island", "ironman", "i love leetcode" };
       int[] times = { 5, 3, 2, 2 };
       AutoCompleteSystem autoCompleteSystem = new AutoCompleteSystem(sentences, times);
       System.out.println(autoCompleteSystem.input('i'));
       System.out.println(autoCompleteSystem.input(' '));
   }
}