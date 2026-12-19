package patterns.trees;

import java.util.*;

/**
 * https://www.geeksforgeeks.org/write-an-efficient-c-function-to-convert-a-tree-into-its-mirror-tree/
 * <p>
 * Iterative Java program to convert a Binary Tree to its mirror
 */
/**
 * https://www.geeksforgeeks.org/write-an-efficient-c-function-to-convert-a-tree-into-its-mirror-tree/
 * Problem: Convert a binary tree to its mirror image.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively create a brand new tree.
 *  - For each node create a copy whose left child is the mirror of the original right child.
 *  - The right child of the copy is the mirror of the original left child.
 *  - Return the new root.
 * Time: O(n), Space: O(n)
 * Why not enough: it allocates a second tree; swapping children in place needs no new nodes.
 *
 * Approach 2: Iterative BFS with Queue
 * Algorithm:
 *  - Return if root is null; add root to the Queue q.
 *  - Poll curr, swap curr.left and curr.right using temp.
 *  - Add the non-null curr.left and curr.right back to q.
 *  - Repeat until q is empty.
 * Time: O(n), Space: O(w) where w is the max tree width
 *
 * Follow-ups / Watch out:
 *  - Recursive DFS uses O(h) space vs BFS O(w); a skewed tree makes recursion O(n) deep.
 *  - Clarify in-place mirror vs returning a copy.
 *  - Null root and a single node are no-ops.
 *  - A tree is symmetric iff it equals its own mirror (see SymmetricTree).
 */
class MirrorBinaryTree {

    static class Node {
        int data;
        Node left;
        Node right;
    }

    static Node newNode(int data) {
        Node node = new Node();
        node.data = data;
        node.left = node.right = null;
        return (node);
    }

    static void mirror(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            Node temp = curr.left;
            curr.left = curr.right;
            curr.right = temp;

            if (curr.left != null) {
                q.add(curr.left);
            }
            if (curr.right != null) {
                q.add(curr.right);
            }
        }
    }

    static void inOrder(Node node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    public static void main(String args[]) {
        Node root = newNode(1);
        root.left = newNode(2);
        root.right = newNode(3);
        root.left.left = newNode(4);
        root.left.right = newNode(5);

        System.out.print("\n Inorder traversal of the" + " coned tree is \n");
        inOrder(root);

        mirror(root);

        System.out.print("\n Inorder traversal of the " + "mirror tree is \n");
        inOrder(root);
    }
} 
