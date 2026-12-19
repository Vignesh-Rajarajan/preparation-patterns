package patterns.greedy.intervals;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/non-overlapping-intervals/
 */

/**
 * https://leetcode.com/problems/non-overlapping-intervals/
 * Problem: Find the minimum number of intervals to remove so the rest do not overlap.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subset of intervals to keep.
 *  - Check that kept intervals do not overlap.
 *  - Answer = n - largest valid subset size.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; greedy on end/earliest finish gives it in O(n log n).
 *
 * Approach 2: Sort by Start + Greedy
 * Algorithm:
 *  - Sort intervals by start and set lastEnd = intervals[0][1].
 *  - For each next interval, if currentStart < lastEnd there is an overlap.
 *  - On overlap, removals++ and keep the smaller end: lastEnd = min(lastEnd, currentEnd).
 *  - Otherwise no overlap, so lastEnd = currentEnd.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why keep the smaller end on overlap? It leaves more room for later intervals, equivalent to earliest-finish-first.
 *  - Touching intervals ([1,2],[2,3]) do not overlap.
 *  - Sorting by start works with the min-end rule; sorting by end works too.
 *  - Edge cases: empty input, identical intervals, nested intervals.
 */
public class OverlappingIntervals {

    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length <= 1) return 0;

        // Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int removals = 0;
        int lastEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];

            if (currentStart < lastEnd) {  // Overlap found
                removals++;
                // Keep the interval with smaller end time
                lastEnd = Math.min(lastEnd, currentEnd);
            } else {
                // No overlap, move to next interval
                lastEnd = currentEnd;
            }
        }

        return removals;
    }

}