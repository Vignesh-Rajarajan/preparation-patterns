package patterns.heap.topk;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * https://www.techiedelight.com/sort-k-sorted-array/
 *
 * tricky priority queue
 */


/**
 * https://www.techiedelight.com/sort-k-sorted-array/
 * Problem: Sort an array in which every element is at most k positions from its sorted position.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Ignore the k-sorted property.
 *  - Sort the whole list with a general sort (or use insertion sort, which costs O(n*k) here).
 *  - Return the sorted list.
 * Time: O(n log n) (insertion sort O(n * k)), Space: O(1)
 * Why not enough: does not exploit that each element is at most k away; the size k+1 heap gives O(n log k).
 *
 * Approach 2: Min-Heap of size k+1
 * Algorithm:
 *  - Build min-heap pq from list.subList(0, k + 1).
 *  - For each i from k+1 to list.size()-1, poll the smallest into list[index++].
 *  - Then add list.get(i) to pq.
 *  - After the loop, poll the remaining elements into list[index++].
 * Time: O(n log k), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - list.subList(0, k + 1) fails when k + 1 > n; clamp k to n - 1.
 *  - k == 0 means already sorted; the heap degenerates to size 1.
 *  - Works for streaming input because only k + 1 elements are ever buffered.
 *  - Duplicates are fine; the sort is not stable with respect to equal values.
 */
class SortANearlySortedArray {

    public static void sortKSortedArray(List<Integer> list, int k) {
        // create an empty min heap and insert first k+1 elements in the heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(list.subList(0, k + 1));

        int index = 0;

        for (int i = k + 1; i < list.size(); i++) {
            // pop top element from min-heap and assign it to
            // next available array index
            list.set(index++, pq.poll());

            // push next array element into min-heap
            pq.add(list.get(i));
        }

        // pop all remaining elements from the min heap and assign it to
        // next available array index
        while (!pq.isEmpty()) {
            list.set(index++, pq.poll());
        }
    }


    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 4, 5, 2, 3, 7, 8, 6, 10, 9);
        int k = 2;

        sortKSortedArray(list, k);
        System.out.println(list);
    }
}