package patterns.heap.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Problem: Return the median of every sliding window of size k over nums.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each window start copy the k elements into a temporary array.
 *  - Sort the array.
 *  - Take the middle element (odd k) or the average of the two middle elements (even k).
 * Time: O(n * k log k), Space: O(k)
 * Why not enough: re-sorts each window; the two-heap structure reuses the previous window.
 *
 * Approach 2: Two Heaps (MedianQueue)
 * Algorithm:
 *  - Keep maxQueue (lower half) and minQueue (upper half) inside MedianQueue.
 *  - offer(x): push x to maxQueue, move its top to minQueue, then move one back if maxQueue.size() < minQueue.size().
 *  - When medianHeap.size() == k, store medianHeap.median() in result[resultIndex++].
 *  - Slide the window by calling medianHeap.remove(nums[i + 1 - k]).
 *  - median() is maxQueue.peek() for odd size, else the average of both tops.
 * Time: O(n*k) (heap remove is O(k)), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - PriorityQueue.remove(Object) is O(k), so this is O(n*k); a TreeMap/multiset or lazy deletion gives O(n log k).
 *  - The two middle values are summed as long (already safe from int overflow).
 *  - Duplicates: remove only one occurrence of the leaving value from the correct heap.
 *  - Requires k <= n (result length n - k + 1); even k averages the two middle values.
 */
public class MedianOfKWindow {
    public double[] medianSlidingWindow(int[] nums, int k) {
        MedianQueue medianHeap = new MedianQueue();

        double[] result = new double[nums.length - k + 1];

        int resultIndex = 0;

        for (int i = 0; i < nums.length; i++) {
            medianHeap.offer(nums[i]);
            if (medianHeap.size() == k) {
                result[resultIndex++] = medianHeap.median();
                medianHeap.remove(nums[i + 1 - k]);
            }

        }

        return result;
    }

    static class MedianQueue {
        PriorityQueue<Integer> minQueue = new PriorityQueue<>();
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>(Collections.reverseOrder());

        public void offer(int x) {
            maxQueue.offer(x);
            minQueue.offer(maxQueue.poll());
            if (maxQueue.size() < minQueue.size()) {
                maxQueue.offer(minQueue.poll());
            }

        }

        public double median() {
            return maxQueue.size() > minQueue.size() ? maxQueue.peek() : ((long) maxQueue.peek() + minQueue.peek()) * 0.5;
        }

        public int size() {
            return minQueue.size() + maxQueue.size();
        }

        public boolean remove(int x) {
            return minQueue.remove(x) || maxQueue.remove(x);
        }
    }
}