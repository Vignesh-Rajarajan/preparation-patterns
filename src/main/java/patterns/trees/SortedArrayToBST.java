package patterns.trees;

/**
 * Problem: Convert a sorted array into a height balanced BST.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Insert the array values one by one into a plain BST.
 *  - Return the root.
 * Time: O(n^2) on sorted input, Space: O(n)
 * Why not enough: sorted input produces a skewed chain; picking the middle keeps the height balanced.
 *
 * Approach 2: Recursive Divide and Conquer
 * Algorithm:
 *  - bst(arr, start, end) returns null when end < start.
 *  - Pick mid = start + (end - start) / 2 as root.
 *  - root.left = bst(arr, start, mid - 1).
 *  - root.right = bst(arr, mid + 1, end).
 * Time: O(n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Either middle is acceptable for even-length ranges.
 *  - start + (end - start) / 2 avoids integer overflow.
 *  - Empty array returns null.
 *  - Recursion depth O(log n); the linked-list version needs a different way to find the middle.
 */
public class SortedArrayToBST {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        Node node = bst(arr, 0, arr.length - 1);
        printTree(node);
    }

    public static Node bst(int[] arr, int start, int end) {
        if (end < start)
            return null;
        int mid = start + ((end - start) / 2);
        Node root = new Node(arr[mid]);
        root.left = bst(arr, start, mid - 1);
        root.right = bst(arr, mid + 1, end);
        return root;
    }

    public static void printTree(Node node) {
        if (node == null)
            return;
        printTree(node.left);
        System.out.println(node.data);
        printTree(node.right);

    }
}