package patterns.trees.postorder;

import patterns.trees.TreeNode;

// https://leetcode.com/problems/diameter-of-binary-tree/
/**
 * https://leetcode.com/problems/diameter-of-binary-tree/
 * Problem: Find the length (in edges) of the longest path between any two nodes of a binary tree.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every node compute the height of its left subtree and of its right subtree with a separate height() call.
 *  - Path through that node = leftHeight + rightHeight.
 *  - Take the maximum over all nodes.
 * Time: O(n^2) worst case, Space: O(h)
 * Why not enough: heights are recomputed for each node; returning the height while updating a global does it in one pass.
 *
 * Approach 2: Post-order Height Calculation
 * Algorithm:
 *  - calculateHeight(root) returns the height of each subtree (0 for null).
 *  - At every node left + right is the longest path passing through it.
 *  - Update the field diameter = Math.max(diameter, left + right).
 *  - Return 1 + Math.max(left, right) to the parent.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Diameter is counted in edges (or nodes); confirm.
 *  - The longest path may not pass through the root.
 *  - Null or single node gives 0.
 *  - Deep skewed trees need an iterative post-order to avoid stack overflow.
 */
public class DiameterTree {
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        calculateHeight(root);
        return diameter;
    }

    public int calculateHeight(TreeNode root) {
        if (root == null) return 0;

        int left = calculateHeight(root.left);
        int right = calculateHeight(root.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }

}
