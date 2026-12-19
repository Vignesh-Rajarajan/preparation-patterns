package patterns.graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

//https://takeuforward.org/graph/g-39-minimum-multiplications-to-reach-end/
/**
 * Problem: Starting from start, multiply by any value in arr (modulo 100000) each step; find the minimum steps to reach end.
 * Link: https://takeuforward.org/graph/g-39-minimum-multiplications-to-reach-end/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try multiplying by every arr value from start modulo 100000.
 *  - Track the number of steps and stop when end is reached.
 *  - Return the minimum steps found.
 * Time: O(arr.length^depth), Space: O(depth)
 * Why not enough: without a steps[] cut-off the same value is reached many times, there are only 100000 states.
 *
 * Approach 2: BFS over values modulo 100000
 * Algorithm:
 *  - Create steps[mod] filled with Integer.MAX_VALUE and queue {0, start}.
 *  - Poll {step, node}; if node == end, return step.
 *  - For each j in arr compute nextNode = (node * j) % mod and nextSteps = step + 1.
 *  - Skip if steps[nextNode] <= nextSteps; otherwise offer {nextSteps, nextNode}.
 *  - Return -1 if the queue empties.
 * Time: O(mod * arr.length), Space: O(mod)
 *
 * Follow-ups / Watch out:
 *  - start == end returns 0.
 *  - The multiplication node * j can overflow int before the modulo; use long.
 *  - Edges are unweighted, so BFS gives the shortest, no Dijkstra needed.
 *  - Unreachable end returns -1.
 */
public class MinMultiplyToReachEnd {

    public static void main(String[] args) {
        MinMultiplyToReachEnd minMultiplyToReachEnd = new MinMultiplyToReachEnd();
        int[] arr = {3, 4, 65};
        int start = 7;
        int end = 66175;
        System.out.println(minMultiplyToReachEnd.mintSteps(arr, start, end));
    }

    public int mintSteps(int[] arr, int start, int end) {
        int mod = 100000;
        int n = arr.length;
        int[] steps = new int[mod];
        Arrays.fill(steps, Integer.MAX_VALUE);
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, start});
        while (!queue.isEmpty()) {
            int[] curNode = queue.poll();
            int step = curNode[0];
            int node = curNode[1];
            if (node == end) {
                return step;
            }
            for (int j : arr) {
                int nextNode = (node * j) % mod;
                int nextSteps = step + 1;
                if (steps[nextNode] <= nextSteps) {
                    continue;
                }
                queue.offer(new int[]{nextSteps, nextNode});
            }
        }
        return -1;
    }
}
