package patterns.greedy.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 *
 *
 * We know that eventually we have to shoot down every balloon,
 * so for each ballon there must be an arrow whose position is between balloon[0] and balloon[1] inclusively.
 * Given that, we can sort the array of balloons by their ending position.
 * Then we make sure that while we take care of each balloon in order,
 * we can shoot as many following balloons as possible.
 *
 * So what position should we pick each time?
 * We should shoot as to the right as possible, because since balloons are sorted, this gives you the best chance to take down more balloons.
 * Therefore the position should always be balloon[i][1] for the ith balloon.
 *
 * This is exactly what I do in the for loop:
 * check how many balloons I can shoot down with one shot aiming at the ending position of the current balloon.
 * Then I skip all these balloons and start again from the next one (or the leftmost remaining one) that needs another arrow.
 *
 * Example:
 * balloons = [[7,10], [1,5], [3,6], [2,4], [1,4]]
 * After sorting, it becomes:
 * balloons = [[2,4], [1,4], [1,5], [3,6], [7,10]]
 * So first of all, we shoot at position 4,
 * we go through the array and see that all first 4 balloons can be taken care of by this single shot.
 * Then we need another shot for one last balloon. So the result should be 2.
 */
/**
 * https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 * Problem: Find the minimum number of arrows needed to burst all balloons given as [start, end] intervals.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all subsets of arrow positions (use balloon endpoints as candidates).
 *  - Check whether each balloon is hit by some arrow.
 *  - Return the smallest subset that bursts all balloons.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; sorting by end gives the optimum greedily.
 *
 * Approach 2: Sort by End + Greedy
 * Algorithm:
 *  - Sort points by end position.
 *  - Shoot the first arrow at arrowPos = points[0][1] and set count = 1.
 *  - For each next balloon, skip it if arrowPos >= points[i][0] (already burst).
 *  - Otherwise shoot a new arrow: arrowPos = points[i][1] and count++.
 * Time: O(n log n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why sort by end? Shooting at the earliest end pops the most balloons and cannot hurt later choices (exchange argument).
 *  - Compare points with Integer.compare, not subtraction, to avoid overflow with extreme values.
 *  - Touching intervals ([1,2],[2,3]) share a point so one arrow suffices.
 *  - Edge cases: empty input, single balloon, identical intervals.
 */
public class BalloonBurst {

    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        Arrays.sort(points, Comparator.comparingInt(a -> a[1]));

        int count=1;

        int arrowPos = points[0][1];

        for(int i=1;i<points.length;i++){

            if( arrowPos >=points[i][0])
                continue;

            arrowPos = points[i][1];
            count++;
        }

        return count;
    }
}
