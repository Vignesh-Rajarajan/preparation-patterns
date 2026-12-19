package patterns.graphs.dfscomponents;

import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * https://leetcode.com/problems/time-needed-to-inform-all-employees/submissions/
 */
/**
 * https://leetcode.com/problems/time-needed-to-inform-all-employees/
 * Problem: Find the time needed to inform all employees starting from the head, given manager relationships and inform times.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every employee, walk up the manager chain to the head, summing the inform times of each manager.
 *  - Take the maximum sum over all employees.
 * Time: O(n * h), Space: O(1)
 * Why not enough: up to O(n^2) for a chain of managers; a single top-down traversal (or memoising the time per employee) is O(n).
 *
 * Approach 2: BFS on manager tree
 * Algorithm:
 *  - Build map from each manager[i] to the list of subordinates i.
 *  - Offer {headID, 0} to the queue.
 *  - Poll {managerAtGivenLevel, cumulativeTime} and update result = max(result, cumulativeTime).
 *  - For each subordinate offer {i, informTime[managerAtGivenLevel] + cumulativeTime}; return result.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - It is a tree rooted at headID (manager = -1); the answer is the longest root-to-leaf sum of inform times, not the number of levels.
 *  - Leaf employees have informTime 0 and add nothing.
 *  - A chain of n employees makes a recursive DFS n deep - prefer BFS/iterative.
 *  - Watch out for int overflow only in unusual constraints; times are bounded by 1000 here.
 */
public class TimeToInformEmployee {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        Map<Integer, List<Integer>> map = new HashMap<>();  // Build the hierarchical tree
        Deque<int[]> queue = new LinkedList<>();
        int result = Integer.MIN_VALUE;

        for (int i = 0; i < manager.length; i++) {
            if (!map.containsKey(manager[i]))
                map.put(manager[i], new ArrayList<>());

            map.get(manager[i]).add(i);     // Map of manager and its subordinates given by the index i
        }

        queue.offer(new int[]{headID, 0});      // head of organizer and corresponding informing time.

        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            int managerAtGivenLevel = temp[0];
            int cumulativeTime = temp[1];

            result = Math.max(result, cumulativeTime);

            if (map.containsKey(managerAtGivenLevel)) {      // if the manager has subordinates
                List<Integer> subordinates = map.get(managerAtGivenLevel);  // get the list of subordinates

                for (int i : subordinates) {
                    queue.offer(new int[]{i, informTime[managerAtGivenLevel] + cumulativeTime});    // add the subordinates as manager and the time taken to inform each of these subordinates
                }
            }
        }
        return result;
    }
}
