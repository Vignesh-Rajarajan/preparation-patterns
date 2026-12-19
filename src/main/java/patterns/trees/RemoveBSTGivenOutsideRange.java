package patterns.trees;

/**
 * https://www.geeksforgeeks.org/remove-bst-keys-outside-the-given-range/
 */
/**
 * https://www.geeksforgeeks.org/remove-bst-keys-outside-the-given-range/
 * Problem: Remove all BST keys that lie outside the range [min, max].
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do an inorder traversal and keep only the values in [min, max].
 *  - Rebuild a BST by inserting them one by one (or from the sorted list).
 *  - Return the new root.
 * Time: O(n) to O(n log n), Space: O(n)
 * Why not enough: it rebuilds the tree and loses the original structure; pruning in place keeps shape.
 *
 * Approach 2: Recursive Post-order Pruning
 * Algorithm:
 *  - Recursively fix root.left and root.right first.
 *  - If root.data < min the node and its left subtree are invalid, return root.right.
 *  - If root.data > max return root.left.
 *  - Otherwise return root unchanged.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Bounds are inclusive; if min > max the result is empty (null).
 *  - Whole tree outside the range returns null.
 *  - BST ordering lets us skip whole subtrees: a node below min discards its left subtree.
 *  - Recursion depth is O(h) which is O(n) on a skewed tree.
 */
public class RemoveBSTGivenOutsideRange {

    private static BSTNode removeOutsideRange(BSTNode root, int min, int max) {
        if (root == null) {
            return null;
        }

        root.left = removeOutsideRange(root.left, min, max);
        root.right = removeOutsideRange(root.right, min, max);

        if (root.data < min) {
            return root.right;
        }

        if (root.data > max) {
            return root.left;
        }
        return root;
    }

    public static BSTNode newNode(int num) {
        BSTNode temp = new BSTNode();
        temp.data = num;
        temp.left = null;
        temp.right = null;
        return temp;
    }

    public static BSTNode insert(BSTNode root, int data) {
        if (root == null) {
            return newNode(data);
        }
        if (root.data > data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    private static void inorderTraversal(BSTNode root) {
        if (root != null) {
            inorderTraversal(root.left);
            System.out.print(root.data + " ");
            inorderTraversal(root.right);
        }
    }

    public static void main(String[] args) {
        BSTNode root = null;
        root = insert(root, 6);
        root = insert(root, -13);
        root = insert(root, 14);
        root = insert(root, -8);
        root = insert(root, 15);
        root = insert(root, 13);
        root = insert(root, 7);

        System.out.print("Inorder Traversal of " + "the given tree is: ");
        inorderTraversal(root);

        root = removeOutsideRange(root, -10, 13);

        System.out.print("\nInorder traversal of " + "the modified tree: ");
        inorderTraversal(root);
    }

    private static class BSTNode {
        int data;
        BSTNode left;
        BSTNode right;
    }
}


