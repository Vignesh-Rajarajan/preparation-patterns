package patterns.trees.levelorder;

import patterns.trees.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/cousins-in-binary-tree
 */
/**
 * https://leetcode.com/problems/cousins-in-binary-tree
 * Problem: Check whether two nodes x and y are cousins (same depth, different parents).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run a DFS to find the depth and parent of x.
 *  - Run a second DFS to find the depth and parent of y.
 *  - Return true if the depths are equal and the parents differ.
 * Time: O(n), Space: O(h)
 * Why not enough: it needs two passes; one BFS finding both nodes, level by level, can stop early.
 *
 * Approach 2: BFS with NodeInfo
 * Algorithm:
 *  - Queue holds NodeInfo(node, parent, depth), starting with the root at depth 0.
 *  - When current.node.val equals x or y store it in xInfo or yInfo.
 *  - Stop early once both are found; otherwise enqueue children with depth + 1.
 *  - Return true if both found, xInfo.depth == yInfo.depth and xInfo.parent != yInfo.parent.
 * Time: O(n), Space: O(w)
 *
 * Follow-ups / Watch out:
 *  - Values are assumed unique; clarify.
 *  - x or y being the root returns false; x == y is invalid.
 *  - Siblings share a parent and are not cousins.
 *  - Level-wise BFS can stop as soon as one of x or y is found without the other on that level.
 */
public class BinaryTreeCousins {
    public boolean isCousins(TreeNode root, int x, int y) {
        NodeInfo xInfo = null;
        NodeInfo yInfo = null;

        Queue<NodeInfo> queue = new LinkedList<>();
        queue.offer(new NodeInfo(root, null, 0));

        while (!queue.isEmpty()) {
            NodeInfo current = queue.poll();

            // Record info if we find x or y
            if (current.node.val == x) xInfo = current;
            if (current.node.val == y) yInfo = current;

            // Optimization: If both are found, we can stop searching
            if (xInfo != null && yInfo != null) break;

            if (current.node.left != null) {
                queue.offer(new NodeInfo(current.node.left, current.node, current.depth + 1));
            }
            if (current.node.right != null) {
                queue.offer(new NodeInfo(current.node.right, current.node, current.depth + 1));
            }
        }

        // Final check based on the definition of cousins:
        // 1. Same depth
        // 2. Different parents
        return xInfo != null && yInfo != null &&
                xInfo.depth == yInfo.depth &&
                xInfo.parent != yInfo.parent;
    }

    class NodeInfo {
        TreeNode node;
        TreeNode parent;
        int depth;

        NodeInfo(TreeNode node, TreeNode parent, int depth) {
            this.node = node;
            this.parent = parent;
            this.depth = depth;
        }
    }
}