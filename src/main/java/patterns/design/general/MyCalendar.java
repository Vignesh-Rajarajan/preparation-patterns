package patterns.design.general;

import java.util.TreeMap;

/**
 * Problem: Design a calendar that books [start, end) events only if they do not double-book.
 *
 * Approach 1: Brute Force - List of Events + Overlap Scan (not implemented here)
 * Algorithm:
 *  - Keep a list of booked [start, end) pairs.
 *  - book(start, end): iterate through all bookings.
 *  - Two events overlap if start < existingEnd and existingStart < end.
 *  - If any overlap, return false; otherwise add the pair and return true.
 * Time: O(n) per booking, Space: O(n)
 * Why not enough: each booking checks every existing event.
 *
 * Approach 2: TreeMap with Floor/Ceiling Neighbors
 * Algorithm:
 *  - calendar maps start -> end for all booked events, sorted by start.
 *  - In book(start, end), find prev = floorKey(start) and next = ceilingKey(start).
 *  - No overlap if the previous event ends at or before start (calendar.get(prev) <= start) or prev is null.
 *  - And the next event starts at or after end (end <= next) or next is null.
 *  - If both hold, calendar.put(start, end) and return true; otherwise return false.
 * Time: O(log n) per booking, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Intervals are half-open: [10,20) and [20,30) do not conflict.
 *  - Variants: MyCalendar II (triple booking) and III (max k-booking) need a boundary-count TreeMap/sweep line instead of neighbours.
 *  - Check both neighbours (floor and ceiling) - checking only one misses overlaps.
 *  - Removing/cancelling events or concurrent bookings require locking around check + insert.
 */
public class MyCalendar {
    TreeMap<Integer, Integer> calendar;

    MyCalendar() {
        calendar = new TreeMap();
    }

    /**
     *  floor      ceiling
     * ... |----| ... |----| ...
     *        |---------|
     *       s         e
     * if s < floor.end or e > ceiling.start, there is an overlap.
     *
     * Another way to think of it:
     * If there is an interval start within the new book (must be the ceilingEntry) at all, or
     * books: |----|   |--|
     *             s |------| e
     *
     * books: |----|   |----|
     *             s |----| e
     * If the new book start within an interval (must be the floorEntry) at all
     * books: |-------|   |--|
     *        s |---| e
     *
     * books: |----|   |----|
     *         s |----| e
     * There is a overlap
     * @param start
     * @param end
     * @return
     */
    public boolean book(int start, int end) {
        Integer prev = calendar.floorKey(start),
                next = calendar.ceilingKey(start);
        if ((prev == null || calendar.get(prev) <= start) &&
                (next == null || end <= next)) {
            calendar.put(start, end);
            return true;
        }
        return false;
    }
}
