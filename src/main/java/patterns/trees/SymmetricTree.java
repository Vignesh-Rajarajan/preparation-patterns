package patterns.trees;


/**
 * Problem: Check whether a binary tree is a mirror of itself.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build a mirrored copy of the tree.
 *  - Compare the original tree and the mirrored copy node by node.
 *  - Return true if both are identical.
 * Time: O(n), Space: O(n)
 * Why not enough: it allocates a whole copy; comparing left.left with right.right on the fly needs none.
 *
 * Approach 2: Recursive Mirror Comparison
 * Algorithm:
 *  - isSymmetric() returns true for null root, else calls isSymmetricHelp(root.left, root.right).
 *  - If either node is null, symmetric only when left == right (both null).
 *  - If left.val != right.val return false.
 *  - Recurse on (left.left, right.right) and (left.right, right.left); both must be true.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Iterative version: queue/stack of node pairs.
 *  - An inorder palindrome is not sufficient (shapes can differ with equal values).
 *  - Null root is symmetric; a node with a single child is not.
 *  - Skewed tree makes recursion O(n) deep.
 */
class SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }

        return isSymmetricHelp(root.left, root.right);
    }

    private boolean isSymmetricHelp(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }
        if (left.val != right.val) {
            return false;
        }
        return isSymmetricHelp(left.left, right.right) && isSymmetricHelp(left.right, right.left);
    }
}