package patterns.graphs.bidirectionalbfs;

import java.util.*;

//https://leetcode.com/problems/open-the-lock/
/**
 * https://leetcode.com/problems/open-the-lock/
 * Problem: Minimum wheel turns to go from "0000" to target on a 4-wheel lock while avoiding deadends, or -1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every combination from 0000 to 9999.
 *  - Skip combinations that are deadends.
 *  - For each remaining one, check reachability from 0000 without passing a deadend (e.g. DFS), tracking the fewest turns to target.
 * Time: O(10^4 * paths) exponential if unpruned, Space: O(10^4)
 * Why not enough: plain DFS explores many redundant paths; BFS gives the fewest turns directly
 *
 * Approach 2: BFS (level order)
 * Algorithm:
 *  - Put deadends into the dead set; return -1 if "0000" is dead.
 *  - Offer "0000" into queue and mark it in visited; steps = 0.
 *  - For each level, poll curr; if curr.equals(target) return steps.
 *  - For each wheel j and dir in {-1, 1}, rotate the digit with wrap-around ((d + dir + 10) % 10) to build next.
 *  - If next is not visited and not dead, mark visited and offer it; increment steps after each level.
 * Time: O(10^4 * 8), Space: O(10^4)
 *
 * Follow-ups / Watch out:
 *  - Target or "0000" in deadends: check "0000" is dead first (return -1); target dead means -1.
 *  - Target == "0000" returns 0.
 *  - Bidirectional BFS from both ends (always expand the smaller frontier) cuts the search roughly in half in depth.
 *  - Large branching (more wheels) makes the state space 10^w; mention bidirectional or A*.
 */
public class OpenLock {
    public int openLock(String[] deadends, String target) {
        // Convert deadends to a Set for O(1) lookup
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));

        // If start is blocked, impossible
        if (dead.contains("0000")) {
            return -1;
        }
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer("0000");
        visited.add("0000");

        int steps = 0;
        int[] dirs = new int[]{-1, 1};
        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process all nodes at current level
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();

                // Check if we reached the target
                if (curr.equals(target)) {
                    return steps;
                }

                // Try all 8 possible moves (each of 4 wheels ±1)
                char[] arr = curr.toCharArray();
                for (int j = 0; j < 4; j++) {
                    // Two directions: +1 and -1
                    for (int dir : dirs) {
                        char[] copy = arr.clone(); // Work on a copy
                        // Rotate digit: handle wrap-around (0 -> 9, 9 -> 0)
                        // the +10 is for adding -1, if we add -1 to 0 and take %10 it will
                        // result in -1, but we need 9
                        copy[j] = (char) (((copy[j] - '0' + dir + 10) % 10) + '0');
                        String next = new String(copy);

                        // If not visited and not a deadend, add to queue
                        if (!visited.contains(next) && !dead.contains(next)) {
                            visited.add(next);
                            queue.offer(next);
                        }
                    }
                }
            }
            steps++; // After finishing the level, increment step count
        }

        return -1; // Target not reachable
    }
}
