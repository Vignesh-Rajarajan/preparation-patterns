package patterns.heap.topk;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * https://leetcode.com/problems/k-closest-points-to-origin/solution/
 */
/**
 * https://leetcode.com/problems/k-closest-points-to-origin/solution/
 * Problem: Return the K points closest to the origin.
 *
 * Method: kClosestPQ()
 * Brute Force (not implemented here):
 *  - Compute the squared distance of every point.
 *  - Sort all points by that distance and take the first K.
 * Time: O(n log n), Space: O(1) extra
 * Why not enough: sorts everything; a size-K max-heap is O(n log K).
 * Approach 1: Max-Heap of size K
 * Algorithm:
 *  - Create pq ordered by squared distance, farthest on top.
 *  - Offer each point p and poll the top whenever pq.size() > K.
 *  - The K points left in pq are the closest.
 *  - Drain pq into res from index K-1 down to 0.
 * Time: O(n log K), Space: O(K)
 *
 * Method: kClosest()
 * Brute Force (not implemented here):
 *  - Sort the points by distance and return the first k.
 *  - Same idea; QuickSelect avoids sorting the whole array.
 * Time: O(n log n), Space: O(1) extra
 * Why not enough: QuickSelect is O(n) on average.
 * Approach 2: Quick Select
 * Algorithm:
 *  - Use partition(points, low, high) with a random pivot, ordering by distance().
 *  - If pivotIndex == k, stop; if k < pivotIndex set high = pivotIndex - 1, else low = pivotIndex + 1.
 *  - Repeat partition on the narrowed range until pivotIndex == k.
 *  - Return Arrays.copyOfRange(points, 0, k).
 * Time: O(n) average, O(n^2) worst, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Compare squared distances; sqrt is unnecessary (kClosest uses a double sqrt, which is only needed for exact distance values).
 *  - Fixed: squared distances are computed in long so large coordinates do not overflow int.
 *  - Ties at the Kth distance: any of them is valid unless the problem says otherwise.
 *  - For a stream of points keep a max-heap of size K; QuickSelect needs all points in memory and reorders them.
 */
class KthClosestOrigin {

    public int[][] kClosestPQ(int[][] points, int K) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((p1, p2) -> Long.compare((long) p2[0] * p2[0] + (long) p2[1] * p2[1], (long) p1[0] * p1[0] + (long) p1[1] * p1[1]));
        for (int[] p : points) {
            pq.offer(p);
            if (pq.size() > K) {
                pq.poll();
            }
        }
        int[][] res = new int[K][2];
        while (K > 0) {
            res[--K] = pq.poll();
        }
        return res;
    }


    public int[][] kClosest(int[][] points, int k) {
        if (k == points.length) {
            return points;
        }

        int low = 0;
        int high = points.length - 1;
        int pivotIndex = partition(points, low, high);

        while (pivotIndex != k) {
            if (k < pivotIndex) {
                high = pivotIndex - 1;
            } else {
                low = pivotIndex + 1;
            }

            pivotIndex = partition(points, low, high);
        }

        return Arrays.copyOfRange(points, 0, k);
    }

    private int partition(final int[][] points, final int low, final int high) {
        if (low >= high) {
            return low;
        }

        swap(points, low + new Random().nextInt(high - low), high);

        int leftIndex = low;
        int rightIndex = high - 1;

        double pivotDistance = distance(points[high]);

        while (leftIndex <= rightIndex) {
            if (distance(points[leftIndex]) < pivotDistance) {
                leftIndex += 1;
            } else {
                swap(points, leftIndex, rightIndex);
                rightIndex -= 1;
            }
        }

        swap(points, leftIndex, high);

        return leftIndex;
    }

    private void swap(final int[][] points, final int index1, final int index2) {
        final int[] temp = points[index1];

        points[index1] = points[index2];
        points[index2] = temp;
    }

    private double distance(final int[] point) {
        return Math.sqrt((long) point[0] * point[0] + (long) point[1] * point[1]);
    }
}
