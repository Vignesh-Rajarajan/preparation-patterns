package patterns.trees.inorder;

import patterns.trees.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * https://leetcode.com/problems/validate-binary-search-tree/
 */
/**
 * https://leetcode.com/problems/validate-binary-search-tree/
 * Problem: Check whether a binary tree is a valid binary search tree.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every node scan its entire left subtree and check all values are smaller.
 *  - Scan its entire right subtree and check all values are larger.
 *  - All nodes must pass; return false at the first violation.
 * Time: O(n^2) worst case, Space: O(h)
 * Why not enough: it rescans subtrees repeatedly; passing bounds down or tracking the previous inorder node is O(n).
 *
 * Approach 2: Iterative Inorder (isValidBST)
 * Algorithm:
 *  - Do an iterative inorder walk with the stack, remembering the previous node pre.
 *  - After popping root, if pre != null and root.val <= pre.val return false.
 *  - Set pre = root and move root = root.right.
 *  - Return true if the walk finishes.
 * Time: O(n), Space: O(h)
 *
 * Approach 3: Recursion with Bounds (isValidBSTRecursive)
 * Algorithm:
 *  - Call isValidBSTHelper(root, Long.MIN_VALUE, Long.MAX_VALUE).
 *  - Return false if root.val <= lowerBound or root.val >= upperBound.
 *  - Left subtree gets (lowerBound, root.val); right subtree gets (root.val, upperBound).
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: only comparing a node with its direct children is wrong.
 *  - Use long bounds (or null bounds) because node values can be Integer.MIN_VALUE / MAX_VALUE.
 *  - Duplicates: strict BST rejects equal values; clarify the policy.
 *  - Morris traversal gives O(1) space; a null root is a valid BST.
 */
public class IsValidBST {

    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode pre = null;
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            if (pre != null && root.val <= pre.val) return false;
            pre = root;
            root = root.right;
        }
        return true;
    }

    public boolean isValidBSTRecursive(TreeNode root) {
        if (root == null) return true;
        if (root.right == null && root.left == null) return true;
        return isValidBSTHelper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValidBSTHelper(TreeNode root, long lowerBound, long upperBound) {
        if (root == null) return true;
        if (root.val <= lowerBound || root.val >= upperBound) return false;
        return isValidBSTHelper(root.left, lowerBound, root.val) && isValidBSTHelper(root.right, root.val, upperBound);
    }
}
