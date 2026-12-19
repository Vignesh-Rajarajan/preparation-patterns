package patterns.trees;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * https://leetcode.com/problems/closest-binary-search-tree-value
 * https://leetcode.com/problems/closest-binary-search-tree-value-ii
 */
/**
 * https://leetcode.com/problems/closest-binary-search-tree-value
 * Problem: Find the BST value closest to target, and the k values closest to target.
 *
 * Method: closestValue() - Iterative BST Descent
 * Algorithm:
 *  - Keep val and bestDiff = |target - val|, start node at root.
 *  - At each node compute diff = |target - node.val|; if diff <= bestDiff update bestDiff and val.
 *  - Move node = node.left if target <= node.val, else node.right.
 *  - Return val when node is null.
 * Time: O(h), Space: O(1)
 * Brute force (not implemented): visit every node ignoring the BST ordering and keep the minimum |target - val|. Time: O(n), Space: O(h)
 *
 * Method: closestKValues() - Inorder + Deque Trimming
 * Algorithm:
 *  - inorder() fills the Deque dq with the BST values in sorted order.
 *  - While dq.size() > k compare |dq.peekFirst() - target| with |dq.peekLast() - target|.
 *  - Remove the end that is farther from target (pollFirst or pollLast).
 *  - Return the remaining k values as a list.
 * Time: O(n), Space: O(n)
 * Brute force (not implemented): collect all values, sort them by |value - target| and take the first k. Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Ties: when two values are equally close, decide which one to return (the code uses <= so a later visit wins).
 *  - Target outside the BST range simply returns the min or max.
 *  - closestKValues in O(h + k): keep two stacks (predecessors and successors) and merge outward from target.
 *  - On a balanced tree the first method is O(log n); on a skewed one it is O(n).
 */
public class ClosestValue {
    public int closestValue(TreeNode root, double target) {
        if (root == null) return 0;

        int val = root.val;
        double bestDiff = Math.abs(target - val);
        TreeNode node = root;
        while (node != null) {
            double diff = Math.abs(target - node.val);
            if (diff <= bestDiff) {
                bestDiff = diff;
                val = node.val;
            }
            node = target <= node.val ? node.left : node.right;
        }

        return val;
    }

    public List<Integer> closestKValues(TreeNode root, double target, int k) {
        Deque<Integer> dq = new LinkedList<>();

        inorder(root, dq);
        while (dq.size() > k) {
            if (Math.abs(dq.peekFirst() - target) > Math.abs(dq.peekLast() - target))
                dq.pollFirst();
            else
                dq.pollLast();
        }

        return new ArrayList<>(dq);
    }

    public void inorder(TreeNode root, Deque<Integer> dq) {
        if (root == null) return;
        inorder(root.left, dq);
        dq.add(root.val);
        inorder(root.right, dq);
    }
}
