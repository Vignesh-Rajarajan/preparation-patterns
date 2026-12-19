package patterns.design.general;

/**
 * Problem: Compute the moving average of the last size values of a data stream.
 *
 * Approach 1: Brute Force - Recompute Sum Over the Window (not implemented here)
 * Algorithm:
 *  - Keep a queue/list of all values seen.
 *  - next(val): append val.
 *  - Sum the last min(size, count) values by iterating.
 *  - Return sum divided by the number of values used.
 * Time: O(size) per call, Space: O(n) or O(size) with eviction
 * Why not enough: re-summing the window every call is wasteful.
 *
 * Approach 2: Circular Buffer with Running Sum
 * Algorithm:
 *  - Keep a fixed array arr of the window size, a running sum and a count of values seen.
 *  - In next(val), compute idx = count % arr.length (the slot of the oldest value).
 *  - Update sum += val - arr[idx] and overwrite arr[idx] = val.
 *  - Return sum / min(count, arr.length).
 * Time: O(1) per call, Space: O(size)
 *
 * Follow-ups / Watch out:
 *  - Use double division - integer division truncates the average.
 *  - Before the window fills, divide by the count, not by size.
 *  - Large values: sum in long to avoid overflow.
 *  - Thread safety if next() is called from multiple producers; time-based windows need a deque with expiry.
 */
public class MovingAverage {
    int[] arr;
    int count; int sum;
    public MovingAverage(int size) {
        arr = new int[size];
    }
    public double next(int val) {
        int idx = count % arr.length;
        sum+= val - arr[idx];
        arr[idx] = val;
        count++;

        return (sum * 1.0) / Math.min(count, arr.length);
    }
}
