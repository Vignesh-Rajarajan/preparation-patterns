package patterns.greedy.linesweep;

import java.util.*;

//https://leetcode.com/problems/car-pooling/
/**
 * https://leetcode.com/problems/car-pooling/
 * Problem: Check whether all trips can be served without ever exceeding the car's capacity.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every trip start location, count passengers of all trips whose range contains it.
 *  - Compare each count with capacity.
 *  - Return false if any exceeds capacity.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; events or a difference array do it in near-linear time.
 *
 * Approach 2: Line Sweep (carPoolingLineSweep)
 * Algorithm:
 *  - For each trip add event {start, passengers} and {end, -passengers} to points.
 *  - Sort points by position, with drop-offs (negative) before pick-ups at the same position.
 *  - Sweep points adding point[1] to curPass.
 *  - Return false as soon as curPass > capacity, else true.
 * Time: O(n log n), Space: O(n)
 *
 * Approach 3: Sort + Min Heap (carPooling)
 * Algorithm:
 *  - Sort trips by start time.
 *  - Keep minHeap of {end, numPass} ordered by end.
 *  - Before boarding a trip, pop all heap entries with end <= start and subtract them from currPassengers.
 *  - Add numPass, return false if currPassengers > capacity, then push {end, numPass}.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Pick-ups and drop-offs at the same stop: process drop-offs first (sorted negative-first) or the check is wrong.
 *  - Since locations are bounded (<= 1000), a difference array gives O(n + L).
 *  - Capacity is checked at pick-up moments only, because load peaks there.
 *  - Edge cases: single trip over capacity, zero passengers.
 */
public class CarPooling {
    public boolean carPoolingLineSweep(int[][] trips, int capacity) {
        List<int[]> points = new ArrayList<>();
        for (int[] trip : trips) {
            int passengers = trip[0], start = trip[1], end = trip[2];
            points.add(new int[]{start, passengers});
            points.add(new int[]{end, -passengers});
        }

        points.sort((a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

        int curPass = 0;
        for (int[] point : points) {
            curPass += point[1];
            if (curPass > capacity) {
                return false;
            }
        }

        return true;
    }

    public boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips, Comparator.comparingInt(a -> a[1]));

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int currPassengers = 0;
        for (int[] trip : trips) {
            int numPass = trip[0], start = trip[1], end = trip[2];

            while (!minHeap.isEmpty() && minHeap.peek()[0] <= start) {
                currPassengers -= minHeap.poll()[1];
            }

            currPassengers += numPass;
            if (currPassengers > capacity) {
                return false;
            }
            minHeap.offer(new int[]{end, numPass});
        }

        return true;
    }
}
