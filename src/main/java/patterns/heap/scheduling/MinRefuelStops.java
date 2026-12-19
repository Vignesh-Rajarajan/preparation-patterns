package patterns.heap.scheduling;

import java.util.PriorityQueue;

/**
 * tricky priority queue
 * revise
 */
/**
 * Problem: Find the minimum refuel stops needed to reach target from startFuel along stations.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Backtrack over stations in order: at each station either refuel or skip it.
 *  - Track the current fuel/farthest distance and fail a branch when the next station is unreachable.
 *  - Track the minimum number of stops among branches that reach the target.
 * Time: O(2^n), Space: O(n) recursion
 * Why not enough: exponential; the DP over number of stops is O(n^2) and the heap greedy is O(n log n).
 *
 * Approach 2: Max-Heap (Greedy)
 * Algorithm:
 *  - Track curFarthest (starts at startFuel) and refuel count.
 *  - For each station, while curFarthest < station[0], poll the largest passed fuel from pq (return -1 if pq is empty).
 *  - Add it to curFarthest and increment refuel.
 *  - Then offer station[1] into pq.
 *  - After all stations, keep refueling from pq until curFarthest >= target (return -1 if impossible).
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - curFarthest is a long, so summing fuel amounts cannot overflow int.
 *  - startFuel >= target returns 0; return -1 when the heap is empty and the next station is still out of reach.
 *  - Stations are assumed sorted by position; sort first if the input is not guaranteed sorted.
 *  - A station at exactly the reachable distance is usable (condition is curFarthest < station[0]).
 */
public class MinRefuelStops {

    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        if (startFuel >= target) return 0;
        long curFarthest = startFuel;
        int refuel = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int[] station : stations) {
            // check if we can reach next station
            // if we cannot reach this station, refuel the gas from the previous station with most gas
            // redo the operation until we get enough gas to reach this station
            while (curFarthest < station[0]) {
                if (pq.isEmpty())
                    return -1; // if we refuel in each station but still cannot reach this station, return -1
                curFarthest += pq.poll();
                refuel++;
            }
            pq.offer(station[1]);
        }
        // now we have reached the last station, check if we can reach the target
        while (curFarthest < target) {
            if (pq.isEmpty()) return -1;
            curFarthest += pq.poll();
            refuel++;
        }
        return refuel;
    }
}
