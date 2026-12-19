package patterns.trees.inorder;

import patterns.trees.TreeNode;

/**
 * https://leetcode.com/problems/inorder-successor-in-bst/
 */
/**
 * https://leetcode.com/problems/inorder-successor-in-bst/
 * Problem: Find the inorder successor and predecessor of node p in a BST.
 *
 * Method: inorderSuccessor() / helperFn() - Recursive Descent
 * Algorithm:
 *  - If root.val > p.val set result = root and recurse left.
 *  - Otherwise recurse right.
 *  - Return result after the recursion finishes.
 * Time: O(h), Space: O(h)
 * Brute force (not implemented): inorder traversal into a list, find p and return the next element. Time: O(n), Space: O(n)
 *
 * Method: findSuccessor() - Iterative Descent
 * Algorithm:
 *  - While root != null: if p.val >= root.val move root = root.right.
 *  - Else record successor = root and move root = root.left.
 *  - Return successor.
 * Time: O(h), Space: O(1)
 * Brute force (not implemented): scan every node and keep the smallest value greater than p.val. Time: O(n), Space: O(h)
 *
 * Method: findPredecessor() - Iterative Descent
 * Algorithm:
 *  - While root != null: if root.val >= p.val move root = root.left.
 *  - Else record predecessor = root and move root = root.right.
 *  - Return predecessor.
 * Time: O(h), Space: O(1)
 * Brute force (not implemented): scan every node and keep the largest value smaller than p.val. Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - p has a right subtree: successor is the leftmost node of it; otherwise it is the deepest ancestor where we went left.
 *  - No successor/predecessor returns null.
 *  - With parent pointers no root is needed and the solution is O(h) without comparing values.
 *  - Iterative versions give O(1) space; skewed tree makes this O(n).
 */
public class InorderSuccessorPredecessor {
    TreeNode result = null;

    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        helperFn(root, p);
        return result;
    }

    public void helperFn(TreeNode root, TreeNode p) {
        if (root == null) return;

        if (root.val > p.val) {
            result = root;
            helperFn(root.left, p);
        } else {
            helperFn(root.right, p);
        }

    }

    // tricky tree traversal
    // predecessor go to left first and then go right till end
    // so place the result assignment (pre = cur) in the go right block
    private TreeNode findPredecessor(TreeNode root, TreeNode p) {
        TreeNode predecessor = null;
        while (root != null) {
            if (root.val >= p.val) {
                root = root.left;
            } else {
                predecessor = root;
                root = root.right;
            }
        }
        return predecessor;
    }

    // successor go to right first and then go left till end
    // so place the result assignment (pre = cur) in the go left block
    private TreeNode findSuccessor(TreeNode root, TreeNode p) {
        TreeNode successor = null;
        while (root != null) {
            if (p.val >= root.val) {
                root = root.right;
            } else {
                successor = root;
                root = root.left;
            }
        }
        return successor;
    }
}

