package patterns.greedy.jumpgame;

/**
 * https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/
 */
/**
 * https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/
 * Problem: Find the minimum number of taps to open so the whole garden [0, n] is watered, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all subsets of taps.
 *  - For each subset check whether the intervals cover [0, n].
 *  - Return the smallest covering subset size, or -1.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; converts to jump-game greedy in O(n).
 *
 * Approach 2: Greedy Jump Game (Interval Cover)
 * Algorithm:
 *  - For each tap i compute start = max(0, i - ranges[i]) and end = i + ranges[i].
 *  - Store the farthest end for each start: ranges[start] = max(end, ranges[start]).
 *  - Sweep i from 0 to n-1 updating curFurtherest = max(curFurtherest, ranges[i]).
 *  - When i == curEnd, open a tap: steps++ and curEnd = curFurtherest.
 *  - Return steps if curEnd >= n, else -1.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why convert to jump game? Index start = max(0, i - r) with value end is the farthest reach from that start.
 *  - Taps with range 0 cover only a point and are mostly useless.
 *  - Edge cases: n = 0, gap in coverage (-1), a single tap covering all.
 *  - The code reuses the input array; ask if mutation is fine.
 */
public class MinTapsToFillGarden {
    public int minTaps(int n, int[] ranges) {
        /**
         * i <= end. Suppose ranges = [1,2,1,0,2,1,0,1], arr becomes [3,3,6,0,6,0,8,0].
         * After the 1st step, farCanReach becomes 3, end also becomes 3.
         * Now we can choose to move to index 1, index 2, or index 3.
         * Since moving to index 2 will give us the largest move (6) in the next step, farCanReach is updated to 6.
         * And we can move from there.
         */
        for (int i=0; i<ranges.length; i++) {
            int start = Math.max(0, i - ranges[i]);
            int end = i + ranges[i];
            if (start < i) {
                // update the maximum right bound from left bound start.
                ranges[start] = Math.max(end, ranges[start]);
            }
        }

        int curEnd = 0, steps = 0, curFurtherest = 0;
        for (int i=0; i<n; i++) {
            // update the max point we can reach.
            curFurtherest = Math.max(curFurtherest, ranges[i]);
            if (i == curEnd) {
                // Being greedy.
                // We only have a new jump when we are reaching the furtherest point from previous jump
                // Update the curEnd to the new max point
                steps++;
                curEnd = curFurtherest;
            }
        }
        return curEnd >= n ? steps : -1;
    }
}
