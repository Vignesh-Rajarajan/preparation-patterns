package patterns.greedy.linesweep;

import java.util.Map;
import java.util.TreeMap;

/**
 * https://cses.fi/problemset/task/1619
 * https://www.youtube.com/watch?v=O9Sptr-RdRo
 */
/**
 * https://cses.fi/problemset/task/1619
 * Problem: Find the maximum number of customers in the restaurant at the same time.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each arrival time, count customers with arrival <= t < leave.
 *  - Track the maximum count.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; sweep over sorted events is O(n log n).
 *
 * Approach 2: Line Sweep with TreeMap
 * Algorithm:
 *  - Record +1 at each arrival time and -1 at each leaving time in the sorted cache.
 *  - Iterate cache entries in increasing time order.
 *  - At each entry, evaluate count + entry.getValue() as the occupancy.
 *  - Keep the maximum in ans and return it.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - TreeMap iteration orders events by time; at equal times the net delta is summed, so leave-and-arrive at the same time may not double count (check problem rule).
 *  - Evaluate count + delta; clarify whether a leaving customer at the same time still counts.
 *  - Edge cases: n = 1, everyone at the same time, large times (use long if needed).
 *  - Coordinate compression with sorted arrays avoids the map overhead.
 */
public class RestaurantCustomers {

    public int maxCustomersAtGivenTime(int[][] arrivalTimes){
        Map<Integer,Integer> cache = new TreeMap<>();

        for (int[] arr:arrivalTimes) {
            cache.put(arr[0],1);
            cache.put(arr[1],-1);
        }
        int ans =0;
        int count =0;
        for (Map.Entry<Integer,Integer> entry : cache.entrySet()){

            ans = Math.max(ans,count+entry.getValue());
        }

        return ans;

    }
}
