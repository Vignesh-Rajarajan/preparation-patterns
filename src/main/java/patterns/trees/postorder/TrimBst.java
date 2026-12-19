package patterns.trees.postorder;

import patterns.trees.TreeNode;

/**
 * Problem: Trim a BST so all values lie within [L, R].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do an inorder traversal and collect the values inside [L, R].
 *  - Insert them one by one into a new BST (or build from the sorted list).
 *  - Return the new root.
 * Time: O(n log n) to O(n^2), Space: O(n)
 * Why not enough: it rebuilds the tree and loses its original shape; trimming in place reuses nodes.
 *
 * Approach 2: Pre-order Recursion (trimBST)
 * Algorithm:
 *  - If root.val < L discard root and its left subtree: return trimBST(root.right, L, R).
 *  - If root.val > R return trimBST(root.left, L, R).
 *  - Otherwise root.left = trimBST(root.left, L, R) and root.right = trimBST(root.right, L, R).
 *  - Return root.
 * Time: O(n), Space: O(h)
 *
 * Approach 3: Post-order Recursion (trimBSTPostOrder)
 * Algorithm:
 *  - Trim root.left and root.right first.
 *  - If root.val > R return root.left; if root.val < L return root.right.
 *  - Otherwise return root.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Bounds are inclusive.
 *  - A root outside the range is replaced by the correct child subtree.
 *  - The whole tree outside the range returns null.
 *  - Relative structure of kept nodes is preserved; iterative version is possible.
 */
public class TrimBst {

    public TreeNode trimBST(TreeNode root, int L, int R) {
        if (root == null)
            return null;

        // If the value of this node is less than L, then the whole left subtree will be smaller,
        // so we can discard the left subtree and return the root of the trimmed right sub tree
        if (root.val < L)
            return trimBST(root.right, L, R);

        // If the value of this node is greater than R, then the whole right subtree will be greater
        // so we can discard the right subtree and return the root of the trimmed left sub tree
        if (root.val > R)
            return trimBST(root.left, L, R);

        // If the value of this node does not need to be deleted,
        // we need to pass this recursive call downwards to both sides
        root.left = trimBST(root.left, L, R);
        root.right = trimBST(root.right, L, R);

        // All the processing of the subtrees done, now return this node
        return root;
    }

    public TreeNode trimBSTPostOrder(TreeNode root, int L, int R) {
        if (root == null) return root;

        root.left = trimBSTPostOrder(root.left, L, R);
        root.right = trimBSTPostOrder(root.right, L, R);
        if (root.val > R) return root.left;
        if (root.val < L) return root.right;
        return root;
    }
}
