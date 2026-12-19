package patterns.heap.scheduling;

import java.util.PriorityQueue;

/**
 * Given a string S, check if the letters can be rearranged so that two characters that are adjacent to each other are not the same.
 *
 * If possible, output any possible result.  If not possible, return the empty string.
 *
 * Input: S = "aab"
 * Output: "aba"
 *
 * Input: S = "aaab"
 * Output: ""
 */
/**
 * Problem: Rearrange the letters so no two adjacent characters are equal; return "" if impossible.
 *
 * Method: reorganizeString()
 * Brute Force (not implemented here):
 *  - Generate all permutations of s.
 *  - Return the first permutation with no two equal adjacent characters, else "".
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial blow-up; counting + parity filling is O(n).
 * Approach 1: Greedy Placement by Frequency
 * Algorithm:
 *  - Count letters in hash[] and find the most frequent letter and its max count.
 *  - If max > (s.length() + 1) / 2, return "".
 *  - Fill res at positions 0, 2, 4, ... with the most frequent letter.
 *  - Fill the other letters one after another, continuing pos += 2 and wrapping to pos = 1 when pos >= res.length.
 * Time: O(n), Space: O(n)
 *
 * Method: reorganizeStringHeap()
 * Brute Force (not implemented here):
 *  - For each position scan the 26 counts for the largest count whose letter differs from the previous letter.
 *  - Append it and decrement its count; return "" if none exists.
 * Time: O(26 * n), Space: O(1)
 * Why not enough: a heap avoids rescanning all counts at every position.
 * Approach 2: Max-Heap
 * Algorithm:
 *  - Count letters in freq[] and push {count, letter} into maxHeap.
 *  - Poll curr, append its letter to res, and decrement curr[0].
 *  - Push the previously used prev back into maxHeap, then hold curr as prev if curr[0] > 0.
 *  - If prev is pending while maxHeap is empty, return "".
 * Time: O(n log 26), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Feasibility check: the most frequent letter must satisfy count <= (n + 1) / 2, otherwise return "".
 *  - Null or empty input returns "" in this code; decide whether the empty string should instead return itself.
 *  - The k-distance-apart version generalises this heap approach with a wait queue (see ReArrangeStringKDistanceApart).
 *  - Counts assume lowercase a-z; the fill-by-parity trick requires placing the most frequent letter first.
 */
class ReorganiseString {
    public String reorganizeString(String s) {
        if (s == null || s.length() < 1) return "";

        int[] hash = new int[26];
        for (char c : s.toCharArray()) {
            hash[c - 'a']++;
        }

        int max = 0;
        int letter = 0;

        for (int i = 0; i < hash.length; i++) {
            if (hash[i] > max) {
                max = hash[i];
                letter = i;
            }
        }

        if (max > (s.length() + 1) / 2) return "";

        char[] res = new char[s.length()];

        int pos = 0;
        while (hash[letter] > 0) {
            res[pos] = (char) (letter + 'a');
            pos += 2;
            hash[letter]--;
        }

        // We construct the resulting string in sequence: at position 0, 2, 4, ... and then 1, 3, 5, ...
        // In this way, we can make sure there is always a gap between the same characters

        // Consider this example: "aaabbbcdd", we will construct the string in this way:

        // a _ a _ a _ _ _ _ // fill in "a" at position 0, 2, 4
        // a b a _ a _ b _ b // fill in "b" at position 6, 8, 1
        // a b a c a _ b _ b // fill in "c" at position 3
        // a b a c a d b d b // fill in "d" at position 5, 7

        for (int i = 0; i < hash.length; i++) {
            while (hash[i] > 0) {
                if (pos >= res.length) pos = 1;

                res[pos] = (char) (i + 'a');
                pos += 2;
                hash[i]--;
            }
        }

        return new String(res);
    }

    // time is O(N) since we are heapifying at most 26 characters, and we are iterating through the string once to build the result
    public String reorganizeStringHeap(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.offer(new int[]{freq[i], i});
            }
        }

        StringBuilder res = new StringBuilder();
        int[] prev = null;
        while (!maxHeap.isEmpty() || prev != null) {
            if (prev != null && maxHeap.isEmpty()) {
                return "";
            }

            int[] curr = maxHeap.poll();
            res.append((char) (curr[1] + 'a'));
            curr[0]--;

            if (prev != null) {
                maxHeap.offer(prev);
                prev = null;
            }

            if (curr[0] > 0) {
                prev = curr;
            }
        }

        return res.toString();
    }

    public static void main(String[] args) {

        new ReorganiseString().reorganizeString("aabccdeeee");
    }
}