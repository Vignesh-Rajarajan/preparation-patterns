package patterns.heap.kwaymerge;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem: Merge K sorted arrays into one sorted list.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Concatenate all K arrays into one list.
 *  - Sort the combined list.
 *  - Return it.
 * Time: O(N log N), Space: O(N)
 * Why not enough: ignores that each array is already sorted; the heap gives O(N log K).
 *
 * Approach 2: Min-Heap (k-way merge)
 * Algorithm:
 *  - Push {list[0], arrayIndex, 0} of every non-empty array into queue.
 *  - Poll the smallest temp and add temp[0] to result.
 *  - Advance to pos = temp[2] + 1 in arr[idx].
 *  - If pos < arr[idx].length, push {arr[idx][pos], idx, pos}.
 * Time: O(N log K) (N = total elements), Space: O(K)
 *
 * Follow-ups / Watch out:
 *  - Divide and conquer (merge arrays pairwise) also gives O(N log K) time without a heap.
 *  - Empty arrays must be skipped when seeding the heap (done here); the K parameter is unused.
 *  - For arrays too large for memory, the heap approach works as a streaming merge holding only K elements.
 *  - Duplicates across arrays are all kept; stability depends on how ties are ordered in the comparator.
 */
public class MergeKSortedArrays {
    public static ArrayList<Integer> mergeKArrays(int[][] arr, int K) {
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int i = 0;
        for (int[] list : arr) {
            if (list.length > 0) {
                queue.offer(new int[]{list[0], i, 0});
            }
            i++;
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            result.add(temp[0]);
            int idx = temp[1];
            int pos = temp[2] + 1;

            if (pos < arr[idx].length) {
                queue.offer(new int[]{arr[idx][pos], idx, pos});
            }
        }

        return result;
    }
}
