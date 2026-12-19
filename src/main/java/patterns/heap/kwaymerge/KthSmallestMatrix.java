package patterns.heap.kwaymerge;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 */
/**
 * https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 * Problem: Find the kth smallest element in a row- and column-sorted matrix.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all n*n elements into one list.
 *  - Sort the list.
 *  - Return the element at index k - 1.
 * Time: O(n^2 log n), Space: O(n^2)
 * Why not enough: ignores the row/column ordering and uses quadratic memory.
 *
 * Approach 2: Min-Heap (k-way merge by column)
 * Algorithm:
 *  - Push the first row into minQueue as Pair(value, row, col).
 *  - Poll the smallest Pair temp (k-1 times).
 *  - If temp.x + 1 < matrix.length, push the cell below: matrix[temp.x + 1][temp.y].
 *  - After k-1 polls, minQueue.peek().value is the answer (-1 if empty).
 * Time: O(n + k log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Binary search on the value range with a staircase count gives O(n log(max - min)) time and O(1) space.
 *  - Duplicates count separately: the kth smallest is by position in sorted order, not distinct values.
 *  - k outside 1..n*n: this code returns -1 when the heap runs dry, so decide the contract explicitly.
 *  - Only the first min(n, k) rows need to be pushed initially when the matrix is tall.
 */
public class KthSmallestMatrix {
    public static int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Pair> minQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a.value));

        for (int i = 0; i < matrix[0].length; i++) {
            minQueue.offer(new Pair(matrix[0][i], 0, i));
        }
        k--;
        while (k-- > 0 && !minQueue.isEmpty()) {
            Pair temp = minQueue.poll();
            if (temp.x + 1 >= matrix.length) continue;
            minQueue.offer(new Pair(matrix[temp.x + 1][temp.y], temp.x + 1, temp.y));
        }
        return minQueue.isEmpty() ? -1 : minQueue.peek().value;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 9}, {3, 11, 13}, {4, 13, 15}};
        int k = 4;

        System.out.println(kthSmallest(matrix, k));
    }

    static class Pair {
        int value;
        int x;
        int y;

        public Pair(int value, int x, int y) {
            this.value = value;
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return this.value + " ";
        }
    }
}