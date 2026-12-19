package patterns.trees.inorder;

import patterns.trees.TreeNode;

/**
 * Problem: Find the inorder successor of node p in a BST.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do a full inorder traversal and store all nodes in a list.
 *  - Find the node p in the list.
 *  - Return the next element of the list, or null if p is last.
 * Time: O(n), Space: O(n)
 * Why not enough: it walks the whole tree; the BST ordering finds the answer in one root-to-leaf path.
 *
 * Approach 2: Recursive BST Descent
 * Algorithm:
 *  - If root.val > p.val root is a candidate: set result = root and go to root.left.
 *  - Otherwise go to root.right.
 *  - Stop at null; result holds the smallest value greater than p.val.
 * Time: O(h), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - With parent pointers: if p has a right child take its leftmost node, else go up until you arrive from a left child.
 *  - No successor (largest node) returns null.
 *  - Descent compares values, so it needs unique values and p present in the tree.
 *  - Predecessor is the mirror image; skewed tree makes this O(n).
 */
public class InOrderSuccessor {
    /*
     * @param root: The root of the BST.
     * @param p: You need find the successor node of p.
     * @return: Successor of p.
     */
    TreeNode result = null;

    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        helperFn(root, p);
        return result;
    }
    // Inorder traversal is obtained by going right first and follow the left path till end
    // while traversing right we record the right before taking left turn, in case the left path is null

    public void helperFn(TreeNode root, TreeNode p) {
        if (root == null) return;

        if (root.val > p.val) {

            result = root;
            helperFn(root.left, p);
        } else {
            helperFn(root.right, p);
        }

    }
}