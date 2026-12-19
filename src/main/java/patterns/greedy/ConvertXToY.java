package patterns.greedy;
// Java program to find minimum
// number of steps needed to 
// convert a number x into y 
// with two operations allowed : 
// (1) multiplication with 2 
// (2) subtraction with 1. 

import java.util.LinkedList;
import java.util.Queue;

/**
 * Problem: Find the minimum number of steps to convert x to y using only "multiply by 2" and "subtract 1".
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every sequence of the two operations (multiply by 2, subtract 1) using recursion/DFS.
 *  - Stop a branch when the value equals target or exceeds the allowed bound.
 *  - Track the minimum number of steps among successful sequences.
 * Time: O(2^depth), Space: O(depth)
 * Why not enough: exponential branching; BFS with visited prunes repeated states.
 *
 * Approach 2: BFS
 * Algorithm:
 *  - Return 0 if src == target; push src into queue and mark visited.
 *  - Process the queue level by level, where each level is one more step.
 *  - For each curr, return steps if curr == target.
 *  - Otherwise enqueue unvisited next states curr * 2 and curr - 1 within (0, 1000].
 * Time: O(maxValue), Space: O(maxValue)
 *
 * Follow-ups / Watch out:
 *  - Greedy alternative: work backwards from y (if y is even halve it, else add 1); this is optimal because the reverse choice is forced.
 *  - BFS bound of 1000 is arbitrary; mention how the bound should follow constraints (e.g. 2 * max(x, y)).
 *  - Edge cases: x >= y (answer is x - y), x == y, y odd.
 *  - Forward greedy is not valid because the best choice at each value is not locally obvious.
 */
public class ConvertXToY {

    private static int minOperations(int src, int target) {
        if (src == target) return 0;

        // Using a boolean array for O(1) lookups and memory efficiency
        boolean[] visited = new boolean[1001];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(src);
        visited[src] = true;
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process current level (all nodes at the current 'steps' distance)
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == target) return steps;

                // Define operations
                int[] nextStates = {curr * 2, curr - 1};

                for (int next : nextStates) {
                    if (next > 0 && next <= 1000 && !visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int x = 4, y = 7;
        System.out.println("Min Operations: " + minOperations(x, y));
    }
}

