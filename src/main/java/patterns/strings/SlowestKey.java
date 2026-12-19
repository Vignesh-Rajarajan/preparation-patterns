package patterns.strings;

/**
 * https://leetcode.com/problems/slowest-key/
 */
/**
 * https://leetcode.com/problems/slowest-key/
 * Problem: Find the key with the longest press duration (ties go to the lexicographically largest key).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute each key's press duration as releaseTimes[i] - releaseTimes[i-1] (first uses releaseTimes[0]).
 *  - Store durations in an array.
 *  - Find the maximum duration.
 *  - Among keys with that duration pick the lexicographically largest.
 * Time: O(n), Space: O(n)
 * Why not enough: the single pass is the same time but needs no duration array.
 *
 * Approach 2: Single Pass Max Tracking
 * Algorithm:
 *  - Initialise index = 0 and maxDuration = releaseTimes[0].
 *  - For i from 1 to n-1, compute duration = releaseTimes[i] - releaseTimes[i-1].
 *  - If duration > maxDuration, or equal with keysPressed.charAt(index) < keysPressed.charAt(i), update maxDuration and index = i.
 *  - Return keysPressed.charAt(index).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Ties go to the lexicographically largest key, not the first or last occurrence.
 *  - The first key's duration is releaseTimes[0], not a difference.
 *  - If the same key appears several times, the longest single press counts, not the sum.
 */
public class SlowestKey {
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        int index = 0;

        int duration = 0;
        int maxDuration = releaseTimes[0];

        for (int i = 1; i < releaseTimes.length; i++) {
            duration = releaseTimes[i] - releaseTimes[i - 1];

            if (duration > maxDuration || (maxDuration == duration && keysPressed.charAt(index) < keysPressed.charAt(i))) {

                maxDuration = duration;
                index = i;

            }

        }

        return keysPressed.charAt(index);
    }
}
