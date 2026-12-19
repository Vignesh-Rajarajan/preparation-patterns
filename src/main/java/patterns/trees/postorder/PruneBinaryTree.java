package patterns.trees.postorder;

import patterns.trees.TreeNode;

/**
 * https://leetcode.com/problems/binary-tree-pruning/
 * <p>
 * Given the root of a binary tree, return the same tree where every subtree (of the given tree) not containing a 1 has been removed.
 * <p>
 * A subtree of a node is node plus every node that is a descendant of node.
 */
/**
 * https://leetcode.com/problems/binary-tree-pruning/
 * Problem: Remove every subtree that does not contain a 1.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each node call containsOne(node) which scans the entire subtree for a 1.
 *  - If it contains no 1 remove (null) that child link.
 *  - Recurse on the remaining children.
 * Time: O(n^2) worst case, Space: O(h)
 * Why not enough: it rescans subtrees; pruning children first (post-order) makes the check O(1).
 *
 * Approach 2: Post-order Recursion
 * Algorithm:
 *  - Prune children first: root.left = pruneTreeEffective(root.left) and the same for root.right.
 *  - If root.val == 0 and both children are now null, root becomes null.
 *  - Return root.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Children must be pruned before deciding about the parent.
 *  - If the root itself has no 1 the answer is null.
 *  - An all-zero tree becomes empty.
 *  - Deep trees may need an iterative post-order.
 */
public class PruneBinaryTree {


    public TreeNode pruneTreeEffective(TreeNode root) {
        if (root == null) return null;

        root.left = pruneTreeEffective(root.left);
        root.right = pruneTreeEffective(root.right);

        if (root.val == 0 && root.left == null && root.right == null) {
            root = null;
        }

        return root;
    }
}



