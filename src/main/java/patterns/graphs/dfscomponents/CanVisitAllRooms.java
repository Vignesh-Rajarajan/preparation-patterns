package patterns.graphs.dfscomponents;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/keys-and-rooms/
 * Input: rooms = [[1],[2],[3],[]]
 * Output: true
 * Explanation:
 * We visit room 0 and pick up key 1.
 * We then visit room 1 and pick up key 2.
 * We then visit room 2 and pick up key 3.
 * We then visit room 3.
 * Since we were able to visit every room, we return true.
 */
/**
 * Problem: Given rooms where each room holds keys to other rooms, check if all rooms can be visited starting from room 0.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every room r, run a separate search from room 0 to check if r is reachable.
 *  - Repeat the search (without remembering earlier results) for each of the n rooms.
 *  - Return false if any room is not reachable, else true.
 * Time: O(n * (n + k)), Space: O(n)
 * Why not enough: the same reachability is recomputed n times; one traversal from room 0 already reveals all reachable rooms.
 *
 * Approach 2: Iterative DFS
 * Algorithm:
 *  - Add room 0 to the visited set and push it on the stack.
 *  - Pop a room i and loop over its keys in rooms.get(i).
 *  - For each key not in set, add it to set and push it on the stack.
 *  - Return true as soon as set.size() == rooms.size(), or when the stack is empty compare sizes.
 * Time: O(n + k) where k = total keys, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Keys are directed: having a key to room j says nothing about getting back to i.
 *  - Rooms can hold duplicate keys or keys to already opened rooms - the visited set avoids infinite loops.
 *  - Recursive DFS may overflow the stack for a long chain of rooms; the iterative stack/BFS is safer.
 *  - If asked for the order of visiting or a locked room, return the visited order / the unvisited rooms.
 */
public class CanVisitAllRooms {

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Set<Integer> set = new HashSet<>();

        set.add(0);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int i = stack.pop();

            for (int keys : rooms.get(i)) {
                if (!set.contains(keys)) {
                    set.add(keys);
                    stack.push(keys);
                }
                if (set.size() == rooms.size()) return true;
            }
        }

        return set.size() == rooms.size();
    }
}
