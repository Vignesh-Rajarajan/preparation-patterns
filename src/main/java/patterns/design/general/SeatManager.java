package patterns.design.general;

import java.util.PriorityQueue;

//https://leetcode.com/problems/seat-reservation-manager/
/**
 * https://leetcode.com/problems/seat-reservation-manager/
 * Problem: Design a seat manager that always reserves the smallest-numbered unreserved seat.
 *
 * Approach 1: Brute Force - Boolean Array Scan (not implemented here)
 * Algorithm:
 *  - Keep a boolean array reserved[1..n].
 *  - reserve(): scan from seat 1 for the first unreserved seat, mark it and return it.
 *  - unreserve(seat): set reserved[seat] = false.
 * Time: reserve O(n), unreserve O(1), Space: O(n)
 * Why not enough: reserve scans from the start every time.
 *
 * Approach 2: Min Heap + Next-Seat Marker
 * Algorithm:
 *  - marker is the next never-used seat (starts at 1) and unreservedHeaps is a min-heap of released seats.
 *  - reserve(): if the heap is non-empty, poll and return the smallest released seat.
 *  - Otherwise return marker++.
 *  - unreserve(seatNumber): offer seatNumber back into the heap.
 * Time: O(log n) per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Only a seat that was reserved is ever unreserved (guaranteed) - validate in production to avoid duplicates in the heap.
 *  - Heap size is bounded by reserved seats, and marker lazily allocates new seats - no need to preload n seats.
 *  - Alternative: TreeSet of free seats, which also allows reserving arbitrary seats.
 *  - Concurrency: reserve/unreserve need atomic heap and marker access.
 */
public class SeatManager {
    private PriorityQueue<Integer> unreservedHeaps;
    private int marker;

    public SeatManager(int n) {
        unreservedHeaps = new PriorityQueue<>();
        marker = 1; // This is your counter
    }

    public int reserve() {
        // Always prioritize the unreserved "gaps" first
        if (!unreservedHeaps.isEmpty()) {
            return unreservedHeaps.poll();
        }
        // Otherwise, take the next new seat and increment
        return marker++;
    }

    public void unreserve(int seatNumber) {
        unreservedHeaps.offer(seatNumber);
    }
}
