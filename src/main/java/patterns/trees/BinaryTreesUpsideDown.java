package patterns.trees;

/**
 * https://leetcode.com/problems/binary-tree-upside-down/
 */
/**
 * https://leetcode.com/problems/binary-tree-upside-down/
 * Problem: Flip a binary tree upside down: the original left child becomes the root, the original root becomes the right child and the original right sibling becomes the left child.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Walk down the left spine and store each node in a list (the list holds the whole spine).
 *  - Process the list from the deepest node to the root: the deepest node becomes the new root.
 *  - For each node set left = old right sibling of its parent and right = the parent, then clear the old root's left and right.
 *  - Return the deepest left node.
 * Time: O(h), Space: O(h)
 * Why not enough: it stores the whole left spine in extra memory; pointer juggling achieves O(1) space.
 *
 * Approach 2: Iterative (upsideDownBinaryTree)
 * Algorithm:
 *  - Keep curr (starts at root), next, temp (previous right sibling) and prev (new root so far).
 *  - Save next = curr.left before changing any pointer.
 *  - Set curr.left = temp (previous node's right child), then temp = curr.right.
 *  - Set curr.right = prev, then move prev = curr and curr = next.
 *  - When curr is null, prev is the new root; return it.
 * Time: O(n), Space: O(1)
 *
 * Approach 3: Recursive DFS (upsideDownBinaryTreeRecur)
 * Algorithm:
 *  - If root is null or a leaf, return root; it is the new root.
 *  - Recurse on root.left to get newRoot.
 *  - Rewire: root.left.left = root.right and root.left.right = root.
 *  - Clear root.left and root.right to null and return newRoot.
 * Time: O(n), Space: O(h) recursion stack
 *
 * Follow-ups / Watch out:
 *  - Problem guarantees every right node has a left sibling and is a leaf; ask before assuming that.
 *  - Null root returns null and a single node returns itself.
 *  - Pitfall: save curr.left (and the old right child) before overwriting pointers or the chain is lost.
 *  - Recursion depth is O(h), which can be O(n) for a left-skewed tree; iterative avoids it.
 */
public class BinaryTreesUpsideDown {
    /**
     * tricky tree swap
     */
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        TreeNode curr = root;
        TreeNode next = null;
        TreeNode temp = null;
        TreeNode prev = null;

        while (curr != null) {
            next = curr.left;

            // swapping nodes now, need temp to keep the previous right child
            curr.left = temp;
            temp = curr.right;
            curr.right = prev;

            prev = curr;
            curr = next;
        }
        return prev;
    }

    public TreeNode upsideDownBinaryTreeRecur(TreeNode root) {
        if (root == null || root.left == null && root.right == null)
            return root;

        TreeNode newRoot = upsideDownBinaryTreeRecur(root.left);

        root.left.left = root.right;
        root.left.right = root;

        root.left = null;
        root.right = null;

        return newRoot;
    }
}
