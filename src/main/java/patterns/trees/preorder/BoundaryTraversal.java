package patterns.trees.preorder;

import patterns.trees.TreeNode;

import java.util.*;

/**
 * Problem: Return the boundary of a binary tree (root, left boundary, leaves, reversed right boundary) in anti-clockwise order.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Compute for each node whether it is a leaf, or whether every step on its root path follows the left boundary rule (left child, or right child when no left child).
 *  - Do the same check for the right boundary rule.
 *  - Collect root, left-boundary nodes, leaves, and right-boundary nodes with a visited check to avoid duplicates.
 *  - Reverse the right boundary part.
 * Time: O(n * h), Space: O(n)
 * Why not enough: it re-walks root paths; three direct traversals do it in O(n).
 *
 * Approach 2: Left Boundary + Leaves + Right Boundary
 * Algorithm:
 *  - Add root.val if root is not a leaf.
 *  - Walk t = root.left down, adding non-leaf nodes and preferring t.left over t.right.
 *  - addLeaves() does a DFS adding all leaf values left to right.
 *  - Walk t = root.right down adding non-leaf nodes to s, preferring t.right over t.left.
 *  - Pop s with pollLast() to add the right boundary in reverse.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Root must not be added twice; a leaf root appears once.
 *  - A boundary node with only a right child still continues the left boundary.
 *  - Leaves must not repeat in the boundary lists.
 *  - Right boundary is collected top-down and output reversed.
 */
public class BoundaryTraversal {

    // the level order traversal is not needed here
    // this requires dfs approach
    // left side, right side view is totally different from boundary traversal
    public List<Integer> boundaryOfBinaryTree(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<Integer> res = new ArrayList<>();

        // root
        if (!isLeaf(root)) {
            res.add(root.val);
        }

        // left boundary
        TreeNode t = root.left;
        while (t != null) {
            if (!isLeaf(t)) {
                res.add(t.val);
            }
            t = t.left == null ? t.right : t.left;
        }

        // leaves
        addLeaves(root, res);

        // right boundary(reverse order)
        Deque<Integer> s = new ArrayDeque<>();
        t = root.right;
        while (t != null) {
            if (!isLeaf(t)) {
                s.offer(t.val);
            }
            t = t.right == null ? t.left : t.right;
        }
        while (!s.isEmpty()) {
            res.add(s.pollLast());
        }

        // output
        return res;
    }

    private void addLeaves(TreeNode root, List<Integer> res) {
        if (isLeaf(root)) {
            res.add(root.val);
            return;
        }
        if (root.left != null) {
            addLeaves(root.left, res);
        }
        if (root.right != null) {
            addLeaves(root.right,res);
        }
    }

    private boolean isLeaf(TreeNode node) {
        return node != null && node.left == null && node.right == null;
    }
}
