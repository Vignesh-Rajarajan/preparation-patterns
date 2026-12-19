package patterns.trees.postorder;

import patterns.trees.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * https://leetcode.com/problems/minimum-depth-of-binary-tree/
 */
/**
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * Problem: Find the maximum depth and the minimum depth of a binary tree.
 *
 * Method: maxDepth() - Recursive DFS
 * Algorithm:
 *  - Return 0 for a null root.
 *  - Return 1 + Math.max(maxDepth(root.left), maxDepth(root.right)).
 * Time: O(n), Space: O(h)
 * Brute force (not implemented): enumerate every root-to-leaf path and take the longest length. Time: O(n), Space: O(h)
 *
 * Method: minDepth() - BFS Level Order
 * Algorithm:
 *  - Offer root to deque and process level by level using size.
 *  - If a polled temp has no left and no right child it is the first leaf, return result.
 *  - Otherwise offer its children and increment result after each level.
 * Time: O(n), Space: O(w)
 * Brute force (not implemented): enumerate every root-to-leaf path and take the shortest length. Time: O(n), Space: O(h)
 *
 * Method: minDepthDFS() - Recursive DFS
 * Algorithm:
 *  - Compute left = minDepthDFS(root.left) and right = minDepthDFS(root.right).
 *  - If either side is 0 (missing child) return left + right + 1.
 *  - Otherwise return Math.min(left, right) + 1.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - minDepth pitfall: a node with one child is not a leaf, so do not take min of 0 and the other side.
 *  - Null root has depth 0.
 *  - BFS exits at the first leaf (good for min depth); DFS visits all nodes.
 *  - Iterative DFS with a stack avoids deep recursion on skewed trees.
 */
public class DepthOfTree {

    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public int minDepth(TreeNode root) {

        Deque<TreeNode> deque = new ArrayDeque<>();
        int result = 0;
        deque.offer(root);

        while (!deque.isEmpty()) {
            int size = deque.size();
            for (int i = 0; i < size; i++) {
                TreeNode temp = deque.poll();

                if (temp.left == null && temp.right == null)
                    return result;
                if (temp.left != null) {
                    deque.offer(temp.left);
                }
                if (temp.right != null) {
                    deque.offer(temp.right);
                }
            }
            result++;
        }
        return result;
    }

    public int minDepthDFS(TreeNode root) {
        if (root == null) return 0;
        int left = minDepthDFS(root.left);
        int right = minDepthDFS(root.right);
        return (left == 0 || right == 0) ? left + right + 1 : Math.min(left, right) + 1;

    }
}
