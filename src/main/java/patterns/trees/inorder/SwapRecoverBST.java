package patterns.trees.inorder;

import patterns.trees.TreeNode;

// https://leetcode.com/problems/recover-binary-search-tree/
/**
 * https://leetcode.com/problems/recover-binary-search-tree/
 * Problem: Recover a BST in which exactly two nodes have been swapped, without changing its structure.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do an inorder traversal and store the node values in a list.
 *  - Sort a copy of the list.
 *  - Compare the two lists to find the two positions that differ.
 *  - Swap the values of the two corresponding nodes.
 * Time: O(n log n), Space: O(n)
 * Why not enough: it sorts and stores everything; one inorder pass finding the violation pairs needs no sort.
 *
 * Approach 2: Inorder Traversal Detecting Violations
 * Algorithm:
 *  - Inorder traverse keeping prevElement, the previously visited node.
 *  - First time prevElement.val >= root.val set firstElement = prevElement.
 *  - Every violation sets secondElement = root (so the last violation wins).
 *  - After traversal swap firstElement.val and secondElement.val.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Adjacent swapped nodes give one violation; non-adjacent give two (first prev, last current).
 *  - Morris inorder gives O(1) space.
 *  - Swap values rather than relinking nodes; confirm that is acceptable.
 *  - Duplicates make the swapped pair ambiguous.
 */
public class SwapRecoverBST {

    TreeNode firstElement = null;
    TreeNode secondElement = null;
    TreeNode prevElement = null;

    public void recoverTree(TreeNode root) {

        // In order traversal to find the two elements
        traverse(root);
        // Swap the values of the two nodes
        int temp = firstElement.val;
        firstElement.val = secondElement.val;
        secondElement.val = temp;
    }

    private void traverse(TreeNode root) {

        if (root == null)
            return;

        traverse(root.left);
        // Let's assume this is the original in-order traversal sequence of BST: 1 2 3 4 5
        // If 2 and 3 get swapped, it becomes 1 3 2 4 5 and 
        //there is only one time that you will have prev.val >= root.val
        // If 2 and 4 get swapped, it becomes 1 4 3 2 5 and 
        //there are two times that you will have prev.val >= root.val

        //When we find the first violation of the BST property (where a node's value is less than or equal to its predecessor),
        // we set firstElement to prev.
        // This is because in an inorder traversal of a BST, each node should be greater than the previous node
        // [1, 6, 3, 4, 5, 2, 7].
        //During inorder traversal:
        //When we reach 3, we find that 3 <= 6 is true. This is our first violation. We set firstElement = prev (which is 6).
        //We continue until we reach 2. We find that 2 <= 5 is true.
        // This is our second violation. We set secondElement = root (which is 2).
        if (prevElement != null) {
            if (firstElement == null && prevElement.val >= root.val) {
                firstElement = prevElement;
            }

            //When we find a second violation (or the continuation of the first violation), we set secondElement to the current root.
            // This is because this node is smaller than it should be in the BST order.
            if (firstElement != null && prevElement.val >= root.val) {
                secondElement = root;
            }
        }
        prevElement = root;
        traverse(root.right);
    }
}