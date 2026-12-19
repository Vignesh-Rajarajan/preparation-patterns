package patterns.graphs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/**
 * Problem: Find the minimum number of operations (multiply by 2 or subtract 1) to convert src to target, keeping values in (0, 1000).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try both operations (multiply by 2, subtract 1) from src.
 *  - Stop a branch when value reaches target or leaves (0, 1000).
 *  - Return the smallest depth that reaches target.
 * Time: O(2^depth), Space: O(depth)
 * Why not enough: no visited set means the same value is explored repeatedly; BFS visits each of the 1000 values once.
 *
 * Approach 2: BFS over values
 * Algorithm:
 *  - Wrap each value and its steps in a GFG node; offer GFG(src, 0) to the queue.
 *  - Poll temp; if temp.val == target, return temp.steps.
 *  - Compute mul = temp.val * 2 and sub = temp.val - 1.
 *  - Offer GFG(mul, steps + 1) and GFG(sub, steps + 1) if each lies within (0, 1000) and was not visited before (visited stores values).
 *  - Return -1 if the queue empties.
 * Time: O(1000) - each value is visited at most once, Space: O(1000)
 *
 * Follow-ups / Watch out:
 *  - The bound (0, 1000) is what keeps the state space finite; confirm it is part of the problem.
 *  - Without the bound, think reverse: from target divide by 2 or add 1, which is greedy.
 *  - src == target returns 0 steps.
 */
class MinStepsToConvertXtoY {
    private static class GFG{
        int val;
        int steps;
         GFG(int source, int steps){
            this.val=source;
            this.steps=steps;
        }
    }
    private static int minOperations(int src, int target) {

        Set<Integer> visited = new HashSet<>(1000);
        LinkedList<GFG> queue = new LinkedList<GFG>();

        GFG node = new GFG(src, 0);

        queue.offer(node);
        visited.add(src);

        while (!queue.isEmpty()) {
            GFG temp = queue.poll();
            if (temp.val == target) {
                return temp.steps;
            }

            int mul = temp.val * 2;
            int sub = temp.val - 1;

            // given constraints
            if (mul > 0 && mul < 1000 && visited.add(mul)) {
                GFG nodeMul = new GFG(mul, temp.steps + 1);
                queue.offer(nodeMul);
            }
            if (sub > 0 && sub < 1000 && visited.add(sub)) {
                GFG nodeSub = new GFG(sub, temp.steps + 1);
                queue.offer(nodeSub);
            }
        }
        return -1;
    }
}