package patterns.trees;

// https://leetcode.com/problems/count-complete-tree-nodes/
// idea is to design algorithm that runs in O(log n * log n) time
/**
 * https://leetcode.com/problems/count-complete-tree-nodes/
 * Problem: Count the nodes of a complete binary tree faster than O(n).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the whole tree with any DFS or BFS.
 *  - Increment a counter for every non-null node.
 *  - Return the counter.
 * Time: O(n), Space: O(h)
 * Why not enough: it ignores the complete-tree property; comparing left and right heights skips perfect subtrees.
 *
 * Approach 2: Height Comparison + Recursion
 * Algorithm:
 *  - Compute leftHeight by walking only root.left and rightHeight by walking only root.right.
 *  - If leftHeight == rightHeight the tree is perfect, return (1 << leftHeight) - 1.
 *  - Otherwise return 1 + countNodes(root.left) + countNodes(root.right).
 * Time: O(log^2 n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Alternative: binary search the last level using the root-to-node bit path, also O(log^2 n).
 *  - Only valid for a truly complete tree; a merely balanced tree breaks the shortcut.
 *  - Null root returns 0.
 *  - Heights are computed along one side only (left-left and right-right), so each call costs O(log n).
 */
public class CountCompleteTreeNodes {

    public int countNodes(TreeNode root) {
        if (root == null) return 0;

        int leftHeight = findLeftHeight(root);
        int rightHeight = findRightHeight(root);

        if (leftHeight == rightHeight) {
            return (1 << leftHeight) - 1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public int findLeftHeight(TreeNode root) {
        if (root == null) return 0;
        int height = 0;

        while (root != null) {
            height++;
            root = root.left;
        }

        return height;
    }

    public int findRightHeight(TreeNode root) {
        if (root == null) return 0;
        int height = 0;

        while (root != null) {
            height++;
            root = root.right;
        }

        return height;
    }
}
