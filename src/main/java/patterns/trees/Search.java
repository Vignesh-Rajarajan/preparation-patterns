package patterns.trees;


// https://leetcode.com/problems/search-in-a-binary-search-tree/
/**
 * https://leetcode.com/problems/search-in-a-binary-search-tree/
 * Problem: Search for a value in a binary search tree.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the entire tree with any DFS or BFS.
 *  - Compare each node.val with val.
 *  - Return the first matching node, otherwise null.
 * Time: O(n), Space: O(h)
 * Why not enough: it ignores the BST ordering; each comparison can discard half of the tree.
 *
 * Approach 2: Recursive BST Search
 * Algorithm:
 *  - Return null if root is null and return root if root.val == val.
 *  - If root.val > val search root.left.
 *  - If root.val < val search root.right.
 *  - Return the result of that search.
 * Time: O(h), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Iterative loop gives O(1) space.
 *  - Returns the subtree rooted at the match, not just a boolean.
 *  - Duplicates: confirm which match is expected.
 *  - Skewed BST makes search O(n); null root returns null.
 */
public class Search {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null) return null;

        if (root.val == val) return root;

        TreeNode result = null;
        if (root.val > val) {
            result = searchBST(root.left, val);
        }

        if (root.val < val) {
            result = searchBST(root.right, val);
        }

        return result;
    }
}
