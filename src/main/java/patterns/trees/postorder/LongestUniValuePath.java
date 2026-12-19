package patterns.trees.postorder;

import patterns.trees.TreeNode;

// https://leetcode.com/problems/longest-univalue-path/
/**
 * https://leetcode.com/problems/longest-univalue-path/
 * Problem: Find the length (in edges) of the longest path where every node has the same value.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For every node treat it as the topmost node of the path.
 *  - Use two DFS helpers to measure how far the same value extends down the left and down the right.
 *  - Candidate = left + right; keep the maximum.
 * Time: O(n^2) worst case, Space: O(h)
 * Why not enough: it re-walks the same arms for every ancestor; post-order returns the arm length once per node.
 *
 * Approach 2: Post-order DFS
 * Algorithm:
 *  - helperFn(root, prevVal) computes left and right arm lengths from the children, passing root.val as their prevVal.
 *  - Update result = Math.max(result, left + right).
 *  - If root.val == prevVal return 1 + Math.max(left, right).
 *  - Otherwise return 0 so the parent cannot extend through a different value.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Length is in edges, not nodes.
 *  - The path can bend at a node (left arm + right arm) but can only extend one side to the parent.
 *  - Pitfall: the root has no parent value to match; make sure the initial prevVal sentinel cannot equal real values.
 *  - Null root returns 0.
 */
public class LongestUniValuePath {

    Integer result=0;
    public int longestUnivaluePath(TreeNode root) {

        if(root==null) return 0;

        helperFn(root,root.val);

        return result;

    }

    private int helperFn(TreeNode root, int prevVal){
        if(root==null) return 0;

        int left=helperFn(root.left, root.val);
        int right=helperFn(root.right,root.val);
        result= Math.max(result,left+right);
        if(root.val==prevVal) return 1+Math.max(left,right);
        return 0;
    }

}
