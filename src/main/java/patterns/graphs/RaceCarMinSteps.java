package patterns.graphs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Problem: A car starts at position 0 with speed 1; "A" accelerates (pos += speed, speed *= 2), "R" reverses speed. Find the shortest instruction sequence length to reach target.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively apply both instructions A and R from (position 0, speed 1).
 *  - Limit the depth or position and return the shortest length that hits target.
 * Time: O(2^steps), Space: O(steps)
 * Why not enough: state space explodes; BFS with a visited (speed, position) set and a position bound prunes it.
 *
 * Approach 2: BFS over (speed, position) states
 * Algorithm:
 *  - Start from StateNode(speed = 1, position = 0) and process the queue level by level; distance counts instructions.
 *  - If cur.position == target, return distance.
 *  - For A: nextPosition = position + speed, nextSpeed = speed * 2.
 *  - For R: keep position and set nextSpeed = speed > 0 ? -1 : 1.
 *  - Enqueue a state only if unseen in visited ("speed,position") and abs(target - nextPosition) < target.
 * Time: O(target * log target), Space: O(target * log target)
 *
 * Follow-ups / Watch out:
 *  - Pruning condition abs(target - nextPosition) < target is the key to keep states finite; justify it.
 *  - A DP over reaching positions using a block of A then R is the O(target log target) alternative.
 *  - Reverse resets speed to +1 or -1 but keeps the position.
 *  - Speed doubles, so positions overshoot target by at most about 2 * target.
 */
class RaceCarMinSteps {
    public int racecar(int target) {
        Set<String> visited = new HashSet<>();
        Queue<StateNode> queue = new LinkedList<>();
        queue.add(new StateNode(1, 0));
        int distance = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                StateNode cur = queue.poll();
                if (cur.position == target) {
                    return distance;
                }
                // if A
                int nextPosition = cur.position + cur.speed;
                int nextSpeed = cur.speed * 2;
                if (!visited.contains(nextSpeed + "," + nextPosition) && Math.abs(target - nextPosition) < target) {
                    visited.add(nextSpeed + "," + nextPosition);
                    queue.offer(new StateNode(nextSpeed, nextPosition));
                }
                // if R
                nextPosition = cur.position;
                nextSpeed = cur.speed > 0 ? -1 : 1;
                if (!visited.contains(nextSpeed + "," + nextPosition) && Math.abs(target - nextPosition) < target) {
                    visited.add(nextSpeed + "," + nextPosition);
                    queue.offer(new StateNode(nextSpeed, nextPosition));
                }
            }
            distance++;
        }
        return -1;
    }

    static class StateNode {
        int speed;
        int position;

        public StateNode(int speed, int position) {
            this.speed = speed;
            this.position = position;
        }
    }
}

