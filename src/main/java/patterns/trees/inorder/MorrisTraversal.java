package patterns.trees.inorder;

import patterns.trees.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// https://youtu.be/80Zug6D1_r4
// https://takeuforward.org/data-structure/morris-inorder-traversal-of-a-binary-tree/
/**
 * https://takeuforward.org/data-structure/morris-inorder-traversal-of-a-binary-tree/
 * Problem: Traverse a binary tree in inorder, preorder and postorder with O(1) extra space.
 *
 * Method: inorderTraversal() - Morris Traversal
 * Algorithm:
 *  - While current != null: if current.left == null add current.val and move to current.right.
 *  - Otherwise find prev, the rightmost node of current.left (stop if prev.right == current).
 *  - If prev.right == null create a thread prev.right = current and go to current.left.
 *  - Else remove the thread (prev.right = null), add current.val and go to current.right.
 * Time: O(n), Space: O(1)
 * Brute force (not implemented): recursive inorder (left, root, right). Time: O(n), Space: O(h)
 *
 * Method: preOrderTraversal() - Morris Traversal
 * Algorithm:
 *  - Same threading as inorder.
 *  - Add current.val when there is no left child or when the thread is first created.
 *  - When the thread already exists remove it and move to current.right.
 * Time: O(n), Space: O(1)
 * Brute force (not implemented): recursive preorder (root, left, right). Time: O(n), Space: O(h)
 *
 * Method: postOrderTraversal() - Mirrored Morris + Reverse
 * Algorithm:
 *  - Run a mirrored preorder (root, right, left) using the left-most node of current.right as prev.
 *  - Insert each visited value at the front of result with result.add(0, current.val).
 *  - The reversed order is left, right, root = postorder.
 * Time: O(n^2) because of add(0, ...), Space: O(1) extra
 * Brute force (not implemented): recursive postorder (left, right, root). Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Morris temporarily changes the tree (threads), so it is not safe for concurrent readers and must run to completion to restore it.
 *  - Recursive or stack-based traversals are simpler but use O(h) space, which is O(n) on a skewed tree.
 *  - Postorder via add(0, ...) is O(n^2); use a LinkedList addFirst or reverse once at the end.
 *  - Null root returns an empty list.
 */
public class MorrisTraversal {

    // Morris Traversal is a way to traverse the tree without using any extra space.
    public List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return Collections.emptyList();
        List<Integer> result = new ArrayList<>();

        TreeNode current = root;
        while (current != null) {
            // Case 1: No Left Child
            if (current.left == null) {
                result.add(current.val);
                current = current.right;
                continue;
            }
            // Case 2: Left Child Exists (Find Predecessor)
            TreeNode prev = current.left;
            while (prev.right != null && prev.right != current) {
                prev = prev.right;
            }
            // If a left child exists, find the predecessor and decide whether to create or remove a thread.
            if (prev.right == null) {
                prev.right = current;
                current = current.left;
            } else {
                prev.right = null;
                result.add(current.val);
                current = current.right;
            }

        }

        return result;
    }

    public List<Integer> preOrderTraversal(TreeNode root) {
        if (root == null) return Collections.emptyList();
        List<Integer> result = new ArrayList<>();

        TreeNode current = root;
        while (current != null) {
            // Case 1: No Left Child
            if (current.left == null) {
                result.add(current.val);
                current = current.right;
                continue;
            }
            // Case 2: Left Child Exists (Find Predecessor)
            TreeNode prev = current.left;
            while (prev.right != null && prev.right != current) {
                prev = prev.right;
            }
            // If a left child exists, find the predecessor and decide whether to create or remove a thread.
            if (prev.right == null) {
                prev.right = current;
                result.add(current.val);
                current = current.left;
            } else {
                prev.right = null;

                current = current.right;
            }

        }
        return result;
    }


    public List<Integer> postOrderTraversal(TreeNode root) {
        if (root == null) return Collections.emptyList();
        List<Integer> result = new ArrayList<>();

        TreeNode current = root;
        while (current != null) {
            if (current.right == null) {
                result.add(0, current.val); // Add the current node's value to the beginning of the result list
                current = current.left;
                continue;
            }
            TreeNode prev = current.right;
            while (prev.left != null && prev.left != current) {
                prev = prev.left;
            }
            if (prev.left == null) {
                prev.left = current;
                result.add(0, current.val); // Add the current node's value to the beginning of the result list
                current = current.right;
            } else {
                prev.left = null;
                current = current.left;
            }

        }
        return result;
    }
}
