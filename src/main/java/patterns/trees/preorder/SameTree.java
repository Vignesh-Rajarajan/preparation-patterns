package patterns.trees.preorder;

import patterns.trees.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Given two binary trees, write a function to check if they are the same or not.
 * Two binary trees are considered the same if they are structurally identical and the nodes have the same value.
 * Input:     1         1
 *           / \       / \
 *          2   1     1   2
 * <p>
 * [1,2,1],   [1,1,2]
 * <p>
 * Output: false
 */
/**
 * Problem: Check whether two binary trees are structurally identical with equal node values.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Serialize tree p to a string using preorder with a marker for null children.
 *  - Serialize tree q the same way.
 *  - Return true if the two strings are equal.
 * Time: O(n), Space: O(n)
 * Why not enough: it builds two full strings; comparing nodes in lockstep can stop at the first difference.
 *
 * Approach 2: Iterative BFS (isSameTree)
 * Algorithm:
 *  - Add p and q to the queue and poll them as a pair f and s.
 *  - If both are null continue; if one is null or f.val != s.val return false.
 *  - Add f.left, s.left, f.right, s.right to the queue.
 *  - Return true when the queue is empty.
 * Time: O(n), Space: O(w)
 *
 * Approach 3: Recursive DFS (isSameTreeRecur)
 * Algorithm:
 *  - If p or q is null return p == q.
 *  - If p.val != q.val return false.
 *  - Recurse on (p.left, q.left) and (p.right, q.right) and AND the results.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Null markers are essential; without them different shapes can serialize identically.
 *  - Both null is true; exactly one null is false.
 *  - Early exit on the first mismatch; iterative version avoids deep recursion.
 *  - The same idea extends to checking whether one tree is a subtree of another.
 */
public class SameTree {

    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(p);
        queue.add(q);
        while (!queue.isEmpty()) {
            TreeNode f = queue.poll();
            TreeNode s = queue.poll();
            if (f == null && s == null) {
                continue;
            } else if (f == null || s == null || f.val != s.val) {
                return false;
            }
            queue.add(f.left);
            queue.add(s.left);
            queue.add(f.right);
            queue.add(s.right);
        }
        return true;
    }

    public boolean isSameTreeRecur(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        if (p.val != q.val) return false;

        return isSameTreeRecur(p.left, q.left) && isSameTreeRecur(p.right, q.right);
    }
}