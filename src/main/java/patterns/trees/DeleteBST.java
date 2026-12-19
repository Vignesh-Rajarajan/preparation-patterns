package patterns.trees;


/**
 * tricky
 * https://leetcode.com/problems/delete-node-in-a-bst/
 *
 * if the node has no children, simply remove it by returning null
 * if the node has one child, return the child
 * if the node has two children, find the inorder successor of the node.
 * Copy the value of the inorder successor to the node and then delete the inorder successor by calling step 1.
 */
/**
 * https://leetcode.com/problems/delete-node-in-a-bst/
 * Problem: Delete the node with value key from a BST and return the new root.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do an inorder traversal and store all values in a sorted list.
 *  - Remove key from the list.
 *  - Rebuild a balanced BST from the sorted list.
 * Time: O(n), Space: O(n)
 * Why not enough: it rebuilds the whole tree and changes its shape; targeted delete only touches one root-to-node path.
 *
 * Approach 2: Recursive BST Delete with Inorder Successor
 * Algorithm:
 *  - If key < root.val recurse into root.left, if key > root.val recurse into root.right.
 *  - When found with no children return null; with one child return that child.
 *  - With two children set root.val = getRightMin(root.right) (inorder successor).
 *  - Delete the successor from the right subtree with root.right = deleteNode(root.right, root.val).
 * Time: O(h), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Successor vs predecessor replacement are both valid; copying the value changes node identity, relinking keeps it.
 *  - Key not present returns the tree unchanged; deleting the root or a leaf are separate cases.
 *  - Pitfall: the successor delete relies on unique values.
 *  - Iterative delete gives O(1) space; a skewed tree makes recursion O(n) deep.
 */
public class DeleteBST {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null && root.right == null) return null;

            else if (root.left == null) return root.right;
            else if (root.right == null) return root.left;
            else {
                root.val = getRightMin(root.right);
                root.right = deleteNode(root.right, root.val);
            }
        }
        return root;
    }

    public int getRightMin(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.val;
    }
}
