package patterns.greedy.intervals;

import java.util.PriorityQueue;


/**
 * Problem: Find the maximum number of non-overlapping meetings that can be held in one room.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every subset of meetings.
 *  - Keep subsets with no overlapping pair.
 *  - Return the maximum subset size.
 * Time: O(2^n * n^2), Space: O(n)
 * Why not enough: exponential; earliest-finish-first is optimal.
 *
 * Approach 2: Min Heap by End Time + Greedy
 * Algorithm:
 *  - Push {start[i], end[i]} for every meeting into minQueue ordered by end (then start).
 *  - Poll the first meeting, set prevEnd to its end and result = 1.
 *  - For each next meeting curr, if prevEnd < curr[0] select it.
 *  - On selection set prevEnd = curr[1] and result++.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why earliest end first? Exchange argument: an optimal solution can swap its first meeting for the earliest-ending one without conflict.
 *  - Sorting by start or by duration is wrong (counterexamples exist).
 *  - Ties on equal end time: any order works, but equal start/end meetings need a policy (strict < here).
 *  - Edge cases: single meeting, all meetings overlapping.
 */
public class NMeetingsInOneRoom {

    public int maxMeetings(int[] start, int[] end) {
        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            } else {
                return Integer.compare(a[0], b[0]);
            }
        });

        for (int i = 0; i < start.length; i++) {
            minQueue.offer(new int[]{start[i], end[i]});
        }

        if (minQueue.isEmpty()) return 0; // handle empty input case

        int prevEnd = minQueue.poll()[1];
        int result = 1;

        while (!minQueue.isEmpty()) {
            int[] curr = minQueue.poll();
            if (prevEnd < curr[0]) {
                prevEnd = curr[1];
                result++;
            }
        }

        return result;
    }
}
