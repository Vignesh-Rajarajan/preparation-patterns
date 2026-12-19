package patterns.heap.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/find-median-from-data-stream/
 */
/**
 * https://leetcode.com/problems/find-median-from-data-stream/
 * Problem: Support addNum(num) and findMedian() over a stream of integers.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store all numbers seen so far in a list.
 *  - addNum appends in O(1).
 *  - findMedian sorts the list (or keeps it sorted by insertion) and reads the middle element(s).
 * Time: addNum O(1) + findMedian O(n log n) (or add O(n) + find O(1)), Space: O(n)
 * Why not enough: one of the two operations is linear or worse; two heaps give O(log n) add and O(1) median.
 *
 * Approach 2: Two Heaps
 * Algorithm:
 *  - Keep smallHeap (max-heap, lower half) and largeHeap (min-heap, upper half).
 *  - addNum: add num to smallHeap; if smallHeap is too big or smallHeap.peek() > largeHeap.peek(), move its top to largeHeap.
 *  - If largeHeap.size() - smallHeap.size() > 1, move largeHeap's top back to smallHeap.
 *  - findMedian: equal sizes -> average of both tops; otherwise the top of the larger heap.
 * Time: O(log n) per addNum, O(1) per findMedian, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - If all values are in a small range (e.g. 0..100) use counting buckets for O(1) add and O(range) median.
 *  - findMedian on an empty structure would NPE; define the empty behaviour.
 *  - Fixed: findMedian casts to double before adding the two tops, so the sum cannot overflow int.
 *  - Sliding-window median needs deletion support (see MedianOfKWindow).
 */
public class MedianOfRunningIntegers {


    private PriorityQueue<Integer> smallHeap; //small elements - maxHeap
    private PriorityQueue<Integer> largeHeap; //large elements - minHeap

    public MedianOfRunningIntegers() {
        smallHeap = new PriorityQueue<>(Collections.reverseOrder());
        largeHeap = new PriorityQueue<>();
    }

    public static void main(String[] args) {
        MedianOfRunningIntegers median = new MedianOfRunningIntegers();
        int[] A = {5, 15, 1, 3, 2, 8, 7, 9, 10, 6, 11, 4};
        for (int num : A) {
            median.addNum(num);
            System.out.println(median.findMedian());
        }
    }

    //This catches two things:
    //1.  If the lower half is getting too big (size difference > 1).
    //2.  **Crucially:** If the new number added to `smallHeap` is actually larger than the smallest number in `largeHeap`. If `smallHeap.peek() > largeHeap.peek()`,
    // the heaps are "out of order," so it moves the top of `smallHeap` to `largeHeap`.
    public void addNum(int num) {
        smallHeap.add(num);
        if (smallHeap.size() - largeHeap.size() > 1 || (!largeHeap.isEmpty() &&
                smallHeap.peek() > largeHeap.peek())) {
            largeHeap.add(smallHeap.poll());
        }

        //If the previous step moved an element and made the largeHeap too big, this moves one back to the smallHeap.
        if (largeHeap.size() - smallHeap.size() > 1) {
            smallHeap.add(largeHeap.poll());
        }
    }

    public double findMedian() {
        if (smallHeap.size() == largeHeap.size()) {
            return ((double) largeHeap.peek() + smallHeap.peek()) / 2;
        } else if (smallHeap.size() > largeHeap.size()) {
            return (double) smallHeap.peek();
        } else {
            return (double) largeHeap.peek();
        }
    }

}
