package patterns.heap;

import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/longest-happy-string
 *
 * Input: a = 1, b = 1, c = 7
 * Output: "ccaccbcc"
 * Explanation: "ccbccacc" would also be a correct answer.
 */
/**
 * https://leetcode.com/problems/longest-happy-string
 * Problem: Build the longest string from a 'a's, b 'b's and c 'c's with no three equal letters in a row.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Use backtracking over positions: at each step try appending 'a', 'b' or 'c' while a count remains.
 *  - Skip a letter if it would make three equal letters in a row.
 *  - Recurse until no letter can be appended and keep the longest string seen.
 * Time: O(3^n) (n = a + b + c), Space: O(n) recursion
 * Why not enough: exponential, the greedy heap picks the right letter directly in O(n log 3).
 *
 * Approach 2: Max-Heap (Greedy, two letters per round)
 * Algorithm:
 *  - Add Pair(char, count) for each count > 0 into pq ordered by count descending.
 *  - While pq.size() >= 2, poll pair_one and append 2 chars if count >= 2, else 1.
 *  - Poll pair_two and append 2 chars only if count >= 2 and pair_one.count < pair_two.count, else 1.
 *  - Push back pairs that still have count > 0.
 *  - Finally, append up to 2 chars of the last remaining pair.
 * Time: O(n log 3), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Generalising to k letters only grows the heap to size k, so it stays O(n log k).
 *  - The no-three-in-a-row check must look at the last two appended chars, not only at the counts.
 *  - Ties between equal counts are fine: any valid longest string is accepted; all-zero counts return "".
 */
public class LongestDiverseString {
    public String longestDiverseString(int a, int b, int c) {
        StringBuilder builder = new StringBuilder();
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>(
                (count1, count2) -> Integer.compare(count2.count, count1.count));

        if (a > 0)
            pq.add(new Pair('a', a));
        if (b > 0)
            pq.add(new Pair('b', b));
        if (c > 0)
            pq.add(new Pair('c', c));

        while (pq.size() >= 2) {
            Pair pair_one = pq.poll();
            if (pair_one.count >= 2) {
                builder.append(pair_one.ch);
                builder.append(pair_one.ch);
                pair_one.count -= 2;
            } else {
                builder.append(pair_one.ch);
                pair_one.count -= 1;
            }

            Pair pair_two = pq.poll();
            if (pair_two.count >= 2 && pair_one.count < pair_two.count) {
                builder.append(pair_two.ch);
                builder.append(pair_two.ch);
                pair_two.count -= 2;
            } else {
                builder.append(pair_two.ch);
                pair_two.count -= 1;
            }

            if (pair_one.count > 0)
                pq.add(pair_one);
            if (pair_two.count > 0)
                pq.add(pair_two);
        }

        if (!pq.isEmpty()) {
            if (pq.peek().count >= 2) {
                builder.append(pq.peek().ch);
                builder.append(pq.peek().ch);
            } else {
                builder.append(pq.peek().ch);
            }
        }
        return builder.toString();
    }

    static class Pair {
        public Character ch;
        int count;

        public Pair(Character ch, int count) {
            this.ch = ch;
            this.count = count;
        }
    }
}
