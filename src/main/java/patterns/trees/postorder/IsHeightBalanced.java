package patterns.trees.postorder;

import patterns.trees.TreeNode;

// https://leetcode.com/problems/balanced-binary-tree/
/**
 * https://leetcode.com/problems/balanced-binary-tree/
 * Problem: Check whether a binary tree is height balanced (subtree heights differ by at most 1).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - At each node compute height(left) and height(right) with a separate recursive height() function.
 *  - If their difference is greater than 1 return false.
 *  - Recursively check that both subtrees are also balanced.
 * Time: O(n^2) worst case (O(n log n) if balanced), Space: O(h)
 * Why not enough: heights are recomputed at every level; bottom-up with a -1 sentinel computes each once.
 *
 * Approach 2: Post-order Height with -1 Sentinel
 * Algorithm:
 *  - isDepthBalanced() returns 0 for null.
 *  - Compute left and right heights; if either is -1 propagate -1.
 *  - If Math.abs(left - right) > 1 return -1.
 *  - Otherwise return 1 + Math.max(left, right); isBalanced() checks the result != -1.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Every node must be balanced, not just the root.
 *  - Empty tree is balanced.
 *  - Early exit: propagate -1 as soon as an imbalance is found.
 *  - Skewed tree recursion is O(n) deep.
 */
public class IsHeightBalanced {
    public boolean isBalanced(TreeNode root) {
        return isDepthBalanced(root)!=-1;
    }

    public int isDepthBalanced(TreeNode root){
        if(root==null) return 0;

        int left = isDepthBalanced(root.left);
        if (left==-1){
            return -1;
        }
        int right = isDepthBalanced(root.right);
        if (right==-1){
            return -1;
        }

        if (Math.abs(left-right)>1){
            return -1;
        }
        return 1+Math.max(left,right);
    }
}
