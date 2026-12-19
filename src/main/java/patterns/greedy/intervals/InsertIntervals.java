package patterns.greedy.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * https://leetcode.com/problems/insert-interval/
 */
/**
 * https://leetcode.com/problems/insert-interval/
 * Problem: Insert newInterval into a sorted list of non-overlapping intervals, merging overlaps.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Append newInterval to the list.
 *  - Sort all intervals by start.
 *  - Merge overlapping intervals in one pass.
 * Time: O(n log n), Space: O(n)
 * Why not enough: re-sorts an already sorted list; a linear 3-phase scan is enough.
 *
 * Approach 2: Linear Scan (3 phases)
 * Algorithm:
 *  - Add all intervals with intervals[i][1] < newInterval[0] to result (they end before).
 *  - While intervals[i][0] <= newInterval[1], merge: newInterval[0] = min(starts), newInterval[1] = max(ends).
 *  - Add the merged newInterval to result.
 *  - Append the remaining intervals unchanged.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why is the linear scan valid? Input is sorted and disjoint, so the new interval can only overlap a contiguous block.
 *  - Touching intervals (end == start) count as overlapping here; clarify with the interviewer.
 *  - Edge cases: empty list, new interval before all or after all, covers everything.
 *  - Binary search can locate the position, but merging is still O(n) in the worst case.
 */
public class InsertIntervals {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8})));
    }

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        int i = 0;
        List<int[]> result = new ArrayList<>();
        int n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);
        while (i < n) {
            result.add(intervals[i++]);
        }

        return result.toArray(new int[result.size()][]);
    }
}