package patterns.trees.inorder;

import patterns.trees.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * tricky morris traversal
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 * https://youtu.be/sWf7k1x9XR4
 * https://takeuforward.org/data-structure/flatten-binary-tree-to-linked-list/
 */
/**
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 * Problem: Flatten a binary tree into a linked list in preorder (left=null, right=next).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do a preorder traversal and store all nodes in a list.
 *  - For each i set list[i].left = null and list[i].right = list[i + 1].
 *  - Return list[0] as the head.
 * Time: O(n), Space: O(n)
 * Why not enough: it stores all nodes; threading rewires pointers in place with O(1) space.
 *
 * Approach 2: Iterative with Stack (flattenIterativeExtraSpace)
 * Algorithm:
 *  - Push root; pop curr each round.
 *  - Push curr.right first and curr.left second so left is processed first.
 *  - If the stack is not empty set curr.right = stack.peek().
 *  - Set curr.left = null.
 * Time: O(n), Space: O(h)
 *
 * Approach 3: Morris-like Threading (flattenMorris)
 * Algorithm:
 *  - For each node with a left child, find rightmost, the rightmost node of node.left.
 *  - Attach rightmost.right = node.right.
 *  - Move node.right = node.left and set node.left = null.
 *  - Advance node = node.right.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The result is a singly linked list through right pointers (left is null) despite the DLL name.
 *  - Another O(h) solution: reverse postorder (right, left, root) with a prev pointer.
 *  - Null root and single node are no-ops.
 *  - Pitfall: set left = null after attaching the old left subtree or cycles appear.
 */
public class MorrisTraversalTreeToDLL {

    public void flattenIterativeExtraSpace(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            // remember to push right first
            //the goal is to convert the given binary tree into a singly-linked list,
            // where the left pointer of each node is set to null, and the right pointer is set to the next node in the list.
            if (curr.right != null) {
                stack.push(curr.right);
            }
            if (curr.left != null) {
                stack.push(curr.left);
            }

            if (!stack.isEmpty()) {
                curr.right = stack.peek();
            }
            curr.left = null;
        }
    }

    public void flattenMorris(TreeNode root) {
        // Handle the null scenario
        if (root == null) {
            return;
        }
        TreeNode node = root;
        while (node != null) {
            // If the node has a left child
            if (node.left != null) {
                // Find the predecessor node
                TreeNode rightmost = node.left;
                while (rightmost.right != null) {
                    rightmost = rightmost.right;
                }
                // this is the only change from typical morris traversal
                // there we assign rightmost.right = node and proceed to node.left
                // here we assign rightmost.right = node.right and proceed to node.right
                rightmost.right = node.right;
                node.right = node.left;
                node.left = null;
            }

            // move on to the right side of the tree
            node = node.right;
        }
    }
}
