package patterns.graphs;

import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/minimum-jumps-to-reach-home/description/
/**
 * Problem: A bug jumps forward a or backward b (no two backward jumps in a row, avoiding forbidden); find the minimum jumps to reach x.
 * Link: https://leetcode.com/problems/minimum-jumps-to-reach-home/description/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try jumping forward by a and backward by b from position 0.
 *  - Disallow two consecutive backward jumps and forbidden positions.
 *  - Return the minimum number of jumps that reaches x.
 * Time: exponential, Space: O(depth)
 * Why not enough: positions repeat; BFS on (position, last direction) states bounds the search.
 *
 * Approach 2: BFS with (position, lastJumpWasBackward) state
 * Algorithm:
 *  - Set limit = 2000 + 2 * b + 1, mark forbidden positions and 0 in visited[].
 *  - Queue Pair(0, false) and process level by level, incrementing step per level.
 *  - If pos == x, return step.
 *  - If the last jump was not backward, try backward = pos - b (must be > 0 and unvisited) and enqueue with dir = true.
 *  - Always try forward = pos + a (below limit and unvisited) and enqueue with dir = false; return -1 if exhausted.
 * Time: O(limit), Space: O(limit)
 *
 * Follow-ups / Watch out:
 *  - The state must include whether the last jump was backward, position alone is not enough.
 *  - Upper bound of positions (2000 + 2 * b) is what makes the search finite; be ready to justify it.
 *  - Positions below 0 are not allowed.
 *  - x == 0 returns 0 jumps.
 */
public class MinimumJumpsToReachHome {
    static class Pair {
        int pos;
        boolean dir;
        public Pair(int pos, boolean dir) {
            this.pos = pos;
            this.dir = dir;
        }
    }
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        int limit = 2000 + 2 * b + 1; // could hardcode a value grater than given in the limit of the problem
        boolean[] visited = new boolean[limit];
        for (int num: forbidden) {
            visited[num] = true;
        }
        int step = 0;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, false));
        visited[0] = true;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                int pos = p.pos;
                boolean dir = p.dir;

                if (pos == x) return step;

                if (!dir) {
                    int backward = pos - b;

                    if (backward > 0 && !visited[backward]) {
                        q.offer(new Pair(backward, true));
                        visited[backward] = true;
                    }
                }

                int forward = pos + a;

                if (forward < limit && !visited[forward]) {
                    q.offer(new Pair(forward, false));
                    visited[forward] = true;
                }


            }
            step++;
        }
        return -1;
    }
}
