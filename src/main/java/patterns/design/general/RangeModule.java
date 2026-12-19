package patterns.design.general;

import java.util.Iterator;
import java.util.TreeSet;

/**
 * tricky tree set
 * https://leetcode.com/problems/range-module/
 */
/**
 * https://leetcode.com/problems/range-module/
 * Problem: Design a module that tracks ranges of numbers with addRange, queryRange and removeRange.
 *
 * Approach 1: Brute Force - List of Disjoint Intervals (not implemented here)
 * Algorithm:
 *  - Keep a sorted list of disjoint intervals.
 *  - addRange: scan the list, merge all overlapping/touching intervals with the new one, and rebuild the list.
 *  - removeRange: scan and cut/split intervals overlapping [left, right).
 *  - queryRange: scan and check if one interval fully covers [left, right).
 * Time: O(n) per operation, Space: O(n)
 * Why not enough: every operation walks all intervals instead of binary searching.
 *
 * Approach 2: TreeSet of Disjoint Intervals (sorted by end)
 * Algorithm:
 *  - ts holds disjoint [left, right) intervals ordered by their end.
 *  - addRange(left, right): iterate ts.tailSet from left, merging every interval with start <= right (take min left, max right) and removing it; then add the merged interval.
 *  - queryRange(left, right): take ceiling = ts.ceiling([0, right]) and return true if ceiling != null and ceiling[0] <= left.
 *  - removeRange(left, right): iterate overlapping intervals, remember the leftover front [temp[0], left] and back [right, temp[1]] pieces, and remove each overlapping interval.
 *  - Re-add the front and back pieces if they exist.
 * Time: amortized O(log n) per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Half-open [left, right): touching ranges [1,2) and [2,3) should merge (and querying [1,3) is true).
 *  - removeRange can split one interval into two - keep both leftovers.
 *  - queryRange needs one single interval covering the whole query, not several adjacent ones unless merged.
 *  - Large coordinate space: use a TreeMap of start -> end or a dynamic segment tree.
 */
public class RangeModule {
    TreeSet<int[]> ts;

    public RangeModule() {
        this.ts = new TreeSet<>((a, b) -> a[1] - b[1]);
    }

    public void addRange(int left, int right) {
        Iterator<int[]> iter = ts.tailSet(new int[]{0, left}, true).iterator();
        while (iter.hasNext()) {
            int[] temp = iter.next();
            if (temp[0] > right) break;

            left = Math.min(left, temp[0]);
            right = Math.max(right, temp[1]);
            iter.remove();
        }

        ts.add(new int[]{left, right});
    }

    public boolean queryRange(int left, int right) {
        int[] ceiling = ts.ceiling(new int[]{0, right});
        return ceiling != null && ceiling[0] <= left;
    }

    public void removeRange(int left, int right) {
        Iterator<int[]> iter = ts.tailSet(new int[]{0, left}, false).iterator();

        int[] front = null;
        int[] back = null;

        while (iter.hasNext()) {
            int[] temp = iter.next();
            if (temp[0] >= right) break;

            if (temp[0] < left) front = new int[]{temp[0], left};
            if (right < temp[1]) back = new int[]{right, temp[1]};
            iter.remove();
        }

        if (front != null) ts.add(front);
        if (back != null) ts.add(back);
    }

    public static void main(String[] args) {
        RangeModule rm = new RangeModule();
        rm.addRange(10, 20);
        rm.addRange(11, 25);
        rm.removeRange(9, 16);
        rm.queryRange(10, 14);
        rm.queryRange(13, 15);
        rm.queryRange(16, 17);

    }
}
