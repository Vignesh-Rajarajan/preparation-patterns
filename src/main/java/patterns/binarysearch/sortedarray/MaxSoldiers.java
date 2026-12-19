package patterns.binarysearch.sortedarray;

import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/
 */
/**
 * https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/
 * Problem: Return the indices of the k weakest rows (fewest soldiers, ties by smaller row index).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each row, count soldiers by scanning all columns until the first 0.
 *  - Create pairs (soldiers, row index) for all rows.
 *  - Sort the pairs by soldiers, then by row index.
 *  - Return the row indices of the first k pairs.
 * Time: O(m * n + m log m), Space: O(m)
 * Why not enough: scanning counts every cell; binary search gives the count in O(log n).
 *
 * Approach 2: Binary Search + Min-Heap
 * Algorithm:
 *  - For each row, binarySearchUtil() finds the first 0, which equals the soldier count.
 *  - Offer Pair(row index, soldiers) into a PriorityQueue ordered by soldiers, then row.
 *  - Poll k times from the queue.
 *  - Store each polled row into result[ind++] and return result.
 * Time: O(m log n + m log m + k log m), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - Soldiers are always on the left (1s before 0s), which is what makes binary search valid; a row of all 1s must return n.
 *  - Tie-breaking by smaller row index is required.
 *  - Alternative: counting by column (vertical scan) in O(m * n) without a heap, or a max-heap of size k to cut memory to O(k).
 */
public class MaxSoldiers {
    static class Pair<T, S> {
        T row;
        S soldiers;

        Pair(T row, S soldiers) {
            this.row = row;
            this.soldiers = soldiers;
        }
    }

    public int[] kWeakestRows(int[][] mat, int k) {
        int[] result = new int[k];
        PriorityQueue<Pair<Integer, Integer>> queue = new PriorityQueue<>(
                (a, b) -> a.soldiers.equals(b.soldiers) ? Integer.compare(a.row, b.row)
                        : Integer.compare(a.soldiers, b.soldiers));
        int i = 0;
        for (int[] rows : mat) {
            int temp = binarySearchUtil(rows, 0, rows.length);
            queue.offer(new Pair<>(i, temp));
            i++;
        }
        int ind = 0;
        while (ind < k) {
            result[ind++] = queue.poll().row;
        }
        return result;

    }

    public int binarySearchUtil(int[] row, int start, int end) {
        int lo = 0;
        int hi = row.length;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (row[mid] == 1)
                lo = mid + 1;
            else
                hi = mid;
        }

        return lo;
    }
}
