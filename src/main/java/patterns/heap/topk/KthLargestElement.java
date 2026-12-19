package patterns.heap.topk;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * Problem: Find the kth largest element in an unsorted array.
 *
 * Method: findKthLargest()
 * Brute Force (not implemented here):
 *  - Sort the array.
 *  - Return nums[nums.length - k].
 * Time: O(n log n), Space: O(1)
 * Why not enough: sorts everything for a single position; QuickSelect is O(n) on average.
 * Approach 1: Quick Select
 * Algorithm:
 *  - Convert to finding the index nums.length - k in sorted order.
 *  - partition() swaps a random pivot to the end and moves smaller elements to the left.
 *  - quickSelect returns A[k] if k == pivotIndex.
 *  - Otherwise recurse on the right (pivotIndex < k) or left (pivotIndex > k) side only.
 * Time: O(n) average, O(n^2) worst, Space: O(log n) recursion
 *
 * Method: findKthLargestPQ()
 * Brute Force (not implemented here):
 *  - Repeat k times: scan the array for the current maximum and remove (or mark) it.
 *  - The last removed value is the kth largest.
 * Time: O(n * k), Space: O(1)
 * Why not enough: rescans k times; a size-k min-heap is O(n log k).
 * Approach 2: Min-Heap of size k
 * Algorithm:
 *  - Create a min-heap prQueue.
 *  - Offer each num and poll the smallest whenever prQueue.size() > k.
 *  - After the loop, prQueue.peek() is the kth largest.
 * Time: O(n log k), Space: O(k)
 *
 * Follow-ups / Watch out:
 *  - QuickSelect mutates the input and has an O(n^2) worst case; median-of-medians gives guaranteed O(n).
 *  - Duplicates count separately: [3,3,2] with k = 2 gives 3.
 *  - Validate 1 <= k <= n; the PQ version here returns 0 for empty input, which is ambiguous with a real 0.
 *  - For streaming data keep a size-k min-heap; the answer is always its peek.
 */
public class KthLargestElement {

    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    public void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    public int partition(int[] nums, int start, int end) {
        Random rand = new Random();
        int pivotIndex = start + rand.nextInt(Math.abs(end - start));
        //New position of pivot element
        int last = end;

        //Move the pivot element to right edge of the array
        swap(nums, pivotIndex, end);

        end--;

        while (start <= end) {
            if (nums[start] < nums[last]) start++; //Accumulate smaller elements to the left
            else {
                swap(nums, start, end);
                end--;
            }
        }
        //Move pivot element to its correct position
        swap(nums, start, last);
        return start;
    }

    public int quickSelect(int[] A, int left, int right, int k) {
        if (left == right) {
            return A[left];
        }

        int pivotIndex = partition(A, left, right);
        if (k == pivotIndex) {
            return A[k];
        } else if (pivotIndex < k) {
            return quickSelect(A, pivotIndex + 1, right, k);

        } else {
            return quickSelect(A, left, pivotIndex - 1, k);
        }
    }

    public int findKthLargestPQ(int[] nums, int k) {
        if(nums==null || nums.length==0||k==0) return 0;
        PriorityQueue<Integer> prQueue=new PriorityQueue<>(Comparator.comparingInt(a -> a));
        for (int num : nums) {
            prQueue.offer(num);
            if (prQueue.size() > k) {
                prQueue.poll();
            }
        }
        return prQueue.peek();


    }
}


