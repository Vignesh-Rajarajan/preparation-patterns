package patterns.trees;


// tricky
/**
 * Problem: Insert a value into a BST and return the root.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do an inorder traversal and store all values in a sorted list.
 *  - Insert val at its sorted position in the list.
 *  - Rebuild a BST from the list.
 * Time: O(n), Space: O(n)
 * Why not enough: it rebuilds the whole tree; a single root-to-leaf descent is enough.
 *
 * Approach 2: Recursive (insertIntoBST)
 * Algorithm:
 *  - If root is null return new TreeNode(val).
 *  - If val < root.val set root.left = insertIntoBST(root.left, val); if val > root.val do the same on the right.
 *  - Return root.
 * Time: O(h), Space: O(h)
 *
 * Approach 3: Iterative (insertIntoBSTIterative)
 * Algorithm:
 *  - If curr is null return a new node, else walk with root starting at curr.
 *  - Go left if val < root.val, otherwise right.
 *  - When the chosen child is null attach new TreeNode(val) there and break.
 *  - Return the original curr.
 * Time: O(h), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Duplicates: the recursive version ignores val == root.val; clarify the required behaviour.
 *  - Null root returns a new single node.
 *  - Iterative version uses O(1) space; recursive uses O(h).
 *  - A self-balancing tree (AVL / Red-Black) keeps O(log n) when sorted data is inserted.
 */
public class InsertBST {

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }

        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else if (val > root.val) {
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }

    // the solution is simple, just traverse the tree and find the correct place to insert the node
    // for example
    //      4
    //     / \
    //    2   6
    //   / \
    //  1   3
    // Inserting 5:
    //
    //Start at root (4)
    //5 > 4, go right to 6
    //5 < 6, try to go left but left is null
    //Insert 5 as left child of 6
    public TreeNode insertIntoBSTIterative(TreeNode curr, int val) {
        if (curr == null) return new TreeNode(val);
        TreeNode root = curr;
        while (true) {
            // this is a lazy update, the target node is found in one iteration
            // and the new node is inserted in the next iteration
            if (val < root.val) {
                if (root.left == null) {
                    root.left = new TreeNode(val);
                    break;
                }
                root = root.left;
            } else {
                if (root.right == null) {
                    root.right = new TreeNode(val);
                    break;
                }
                root = root.right;
            }
        }
        return curr;
    }
}
