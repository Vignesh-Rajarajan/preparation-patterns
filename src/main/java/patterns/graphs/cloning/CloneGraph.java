package patterns.graphs.cloning;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * https://leetcode.com/problems/clone-graph/
 */
/**
 * https://leetcode.com/problems/clone-graph/
 * Problem: Return a deep copy of a connected undirected graph given a reference node.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the graph with DFS/BFS and collect all nodes.
 *  - Create a new node for each original node by value.
 *  - Walk the original nodes again and for each neighbor, find the matching cloned node by scanning the list and add it to the copy's neighbors.
 * Time: O(V^2 + E), Space: O(V)
 * Why not enough: linear scan to find the clone; a HashMap from original to clone gives O(1) lookup
 *
 * Approach 2: BFS with HashMap
 * Algorithm:
 *  - Return null if node is null; create clonedNode for node and store it in the cloned map.
 *  - Offer node into queue.
 *  - Poll curr; for each neighbor nb, if not in cloned, create its copy, put in cloned and offer nb.
 *  - Add cloned.get(nb) to cloned.get(curr).neighbors.
 *  - Return clonedNode when the queue is empty.
 * Time: O(V + E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Empty graph (null node) returns null.
 *  - Cycles and self-loops are why a visited/clone map is required.
 *  - Disconnected graph: only the component of the given node is cloned.
 *  - DFS recursion can overflow on very deep graphs; BFS or an iterative stack avoids it.
 */
public class CloneGraph {
    private static class Node {
        public int val;
        public List<Node> neighbors;

        public Node() {
            val = 0;
            neighbors = new ArrayList<Node>();
        }

        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<Node>();
        }

        public Node(int _val, ArrayList<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Map<Node, Node> cloned = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(node);
        Node clonedNode = new Node(node.val);
        cloned.put(node, clonedNode);
        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            for (Node nb : curr.neighbors) {
                if (!cloned.containsKey(nb)) {
                    queue.offer(nb);
                    cloned.put(nb, new Node(nb.val));
                }
                cloned.get(curr).neighbors.add(cloned.get(nb));
            }
        }
        return clonedNode;

    }


}