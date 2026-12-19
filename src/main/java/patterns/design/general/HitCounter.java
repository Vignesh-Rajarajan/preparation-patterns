package patterns.design.general;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Design a hit counter that returns the number of hits in the past 5 minutes.
 *
 * Approach 1: Brute Force - Store Every Hit and Count in Window (not implemented here)
 * Algorithm:
 *  - Keep a list of all hit timestamps.
 *  - hit(timestamp): append the timestamp.
 *  - getHits(timestamp): iterate over the whole list and count timestamps > timestamp - 300.
 *  - Return the count.
 * Time: hit O(1), getHits O(n), Space: O(total hits)
 * Why not enough: memory grows forever and each query scans all hits.
 *
 * Approach 2: Queue of Timestamps
 * Algorithm:
 *  - Keep a deque track of hit timestamps (ordered by arrival).
 *  - hit(timestamp): addLast(timestamp).
 *  - getHits(timestamp): while the first element + 300 <= timestamp, removeFirst() (expired hits).
 *  - Return track.size().
 * Time: hit O(1), getHits O(expired) amortized O(1), Space: O(hits in window)
 *
 * Follow-ups / Watch out:
 *  - Many hits at the same second: store (timestamp, count) buckets or a 300-slot circular array to bound memory and time.
 *  - Timestamps are non-decreasing - rely on it for the queue approach; out-of-order hits need a TreeMap/heap.
 *  - Window boundary: hits at timestamp - 300 are excluded (strict <= test) - check examples.
 *  - Distributed/high-QPS: use sharded counters or approximate counting, and thread-safe atomic updates.
 */
public class HitCounter {
    Deque<Integer> track;
    /**
     * Initialize your data structure here.
     */
    private final int FIVE_MINUTES = 300;

    public HitCounter() {
        track = new ArrayDeque<>();
    }

    /**
     * Record a hit.
     *
     * @param timestamp - The current timestamp (in seconds granularity).
     */
    public void hit(int timestamp) {
        track.addLast(timestamp);
    }

    /**
     * Return the number of hits in the past 5 minutes.
     *
     * @param timestamp - The current timestamp (in seconds granularity).
     */
    public int getHits(int timestamp) {
        while (!track.isEmpty() && track.peekFirst() + FIVE_MINUTES <= timestamp) {
            track.removeFirst();
        }
        return track.size();
    }

}