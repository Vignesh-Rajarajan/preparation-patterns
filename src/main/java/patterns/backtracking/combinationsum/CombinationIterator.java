package patterns.backtracking.combinationsum;

// CombinationIterator iterator = new CombinationIterator("abc", 2); // creates the iterator.

import java.util.ArrayDeque;
import java.util.Deque;

// iterator.next(); // returns "ab"
// iterator.hasNext(); // returns true
// iterator.next(); // returns "ac"
// iterator.hasNext(); // returns true
// iterator.next(); // returns "bc"
// iterator.hasNext(); // returns false
/**
 * https://leetcode.com/problems/iterator-for-combination/
 * Problem: Design an iterator that returns the lexicographically ordered combinations of a given length of a sorted string.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate all 2^n subsets of the characters.
 *  - Keep only subsets whose length equals combinationLength.
 *  - Sort them lexicographically (they are already in order if built left to right).
 *  - Serve them from a list with an index.
 * Time: O(2^n * n), Space: O(C(n, k) * k)
 * Why not enough: it enumerates every subset size; backtracking only builds length-k ones. Even so, precomputing all combinations is wasteful when only a few next() calls are made.
 *
 * Approach 2: Precompute with Backtracking
 * Algorithm:
 *  - In the constructor, call generateCombinations to fill a deque with all combinations.
 *  - generateCombinations appends characters.charAt(i) to sb for i from start, recursing with i + 1.
 *  - When sb.length() == limit, offer sb.toString() to the deque; then deleteCharAt the last char.
 *  - next() polls the deque (or returns "") and hasNext() checks !deque.isEmpty().
 * Time: O(C(n, k) * k) for construction, O(1) per call, Space: O(C(n, k) * k)
 *
 * Follow-ups / Watch out:
 *  - Constant-memory iterator: keep a bitmask or index array of k positions and advance it like an odometer; O(k) per next().
 *  - Characters are assumed distinct and sorted; if not, sort them first and decide how to treat duplicates.
 *  - next() without hasNext() should be handled; here it returns "" instead of throwing.
 *  - combinationLength > characters.length yields no combinations (hasNext false).
 */
public class CombinationIterator {
    Deque<String> deque;
    boolean[] visited;

    public CombinationIterator(String characters, int combinationLength) {
        deque = new ArrayDeque<>();
        visited = new boolean[characters.length()];
        generateCombinations(characters, deque, new StringBuilder(), combinationLength, 0);
    }

    public String next() {
        if (hasNext()) return deque.poll();

        return "";
    }

    public boolean hasNext() {
        return !deque.isEmpty();
    }

    public void generateCombinations(String characters, Deque<String> deque, StringBuilder sb, int limit, int start) {

        if (sb.length() == limit) {
            deque.offer(sb.toString());
            return;
        }

        for (int i = start; i < characters.length(); i++) {
            sb.append(characters.charAt(i));
            generateCombinations(characters, deque, sb, limit, i + 1);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        CombinationIterator cb = new CombinationIterator("abc", 2);
        System.out.println(cb.next());
        System.out.println(cb.next());
        System.out.println(cb.next());
    }
}