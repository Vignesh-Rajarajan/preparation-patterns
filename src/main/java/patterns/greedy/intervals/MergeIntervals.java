package patterns.greedy.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * https://leetcode.com/problems/merge-intervals/
 */
/**
 * https://leetcode.com/problems/merge-intervals/
 * Problem: Merge all overlapping intervals and return the non-overlapping result.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compare every interval with every other interval.
 *  - If two overlap, merge them into one and restart the comparison.
 *  - Repeat until no merges happen.
 * Time: O(n^2) or worse, Space: O(n)
 * Why not enough: repeated pairwise merging; sorting reduces it to one pass.
 *
 * Approach 2: Sort + Greedy Merge
 * Algorithm:
 *  - Sort intervals by start time.
 *  - Start with currentInterval = intervals[0] and add it to result.
 *  - For each interval, if currentEnd >= nextStart extend currentInterval[1] = max(currentEnd, nextEnd).
 *  - Otherwise set currentInterval = interval and add it to result.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why sort by start? Then only the last merged interval can overlap the next one.
 *  - Touching intervals ([1,4],[4,5]) should merge.
 *  - Use max for the end, since a later interval may be contained in the current one.
 *  - Edge cases: single interval, unsorted input, nested intervals.
 */
class MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        if (intervals.length == 0) return result.toArray(new int[0][]);

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[] currentInterval = intervals[0];
        result.add(currentInterval);

        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];

            if (currentEnd >= nextStart) { // Overlapping intervals
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                currentInterval = interval;
                result.add(currentInterval);
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        // [[1,3],[2,6],[8,10],[15,18]]
        int[][] arr = {{1, 9}, {6, 8}, {2, 4}, {4, 7}};
        //{ { 1, 3 }, { 2, 4 }, { 5, 7 }, { 6, 8 } };
        //{{1, 9}, {2, 4}, {4, 7}, {6, 8}};
        System.out.println(Arrays.deepToString(merge(arr)));
    }
}