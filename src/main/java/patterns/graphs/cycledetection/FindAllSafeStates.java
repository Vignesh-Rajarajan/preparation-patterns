package patterns.graphs.cycledetection;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/find-eventual-safe-states
 * https://takeuforward.org/data-structure/find-eventual-safe-states-bfs-topological-sort-g-25/
 *
 * This solution works by detecting cycles.
 * Nodes that aren't part of any cycle are safe, either because they are terminal themselves or
 * they lead to terminal nodes eventually.
 *
 * Without cycles, any node can eventually reach a terminal state, since it will never loop back to itself.
 */
/**
 * https://leetcode.com/problems/find-eventual-safe-states
 * Problem: Return all nodes of a directed graph from which every path leads to a terminal node (not into a cycle).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each node, run a DFS following every outgoing path.
 *  - If any path returns to a node already on the current path (a cycle), the node is unsafe.
 *  - If every path ends at a terminal node, the node is safe.
 *  - Collect safe nodes in ascending order.
 * Time: O(V * (V + E)), Space: O(V)
 * Why not enough: re-checks the same nodes per start; memoising with 3 states or reverse-graph Kahn is O(V + E)
 *
 * Approach 2: DFS cycle detection with 3 states
 * Algorithm:
 *  - Keep states[] where null = unvisited, VISITING = in current DFS path, VISITED = proven safe.
 *  - For each node, call isSafe(graph, node, states) and add it to safeNodes if true.
 *  - If states[node] is already set, return states[node] == VISITED.
 *  - Mark VISITING and recurse on every next in graph[node]; return false if any is unsafe (cycle).
 *  - Mark VISITED and return true.
 * Time: O(V + E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Return nodes sorted ascending; the reverse-graph Kahn approach needs a final sort.
 *  - Terminal nodes (no outgoing edges) are safe; self-loops are unsafe.
 *  - Nodes that merely lead into a cycle are unsafe, not just the cycle nodes.
 *  - Deep recursion can overflow; mention the Kahn BFS on the reversed graph.
 */
public class FindAllSafeStates {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> safeNodes = new ArrayList<>(graph.length);
        State[] states = new State[graph.length];
        for (int node = 0; node < graph.length; node++) {
            if (isSafe(graph, node, states)) {
                safeNodes.add(node);
            }
        }
        return safeNodes;
    }

    //DFS starts at 0:
    //  0: Visiting
    //     → go to 1: Visiting
    //         → go to 2: Visiting
    //             → go to 0: already Visiting → CYCLE → return false

    private boolean isSafe(int[][] graph, int node, State[] states) {
        if (states[node] != null) {
            return states[node] == State.VISITED;
        }

        states[node] = State.VISITING;

        for (int next : graph[node]) {
            if (!isSafe(graph, next, states)) return false;
        }

        states[node] = State.VISITED;
        return true;
    }

    //The "trick" here is using three states for each node:
    // enum States {
    //    Visiting,  // currently in the recursion stack (DFS in progress)
    //    Visited,   // completely processed, not part of a cycle
    //    null       // unvisited
    //}
    enum State {
        VISITED,
        VISITING,
    }
}
