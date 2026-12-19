package patterns.trees.inorder;

import patterns.trees.TreeNode;

import java.util.ArrayList;
import java.util.List;
// https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
/**
 * https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
 * Problem: Check whether two nodes in a BST sum to k.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the tree; for each node compute need = k - node.val.
 *  - Search the whole BST for need (using BST search).
 *  - Skip the case where the found node is the same node.
 *  - Return true on the first match.
 * Time: O(n * h), Space: O(h)
 * Why not enough: it repeats a search per node; the sorted-list two-pointer or hash set approach is linear.
 *
 * Approach 2: Inorder List + Two Pointers (findTargetExtraSpace)
 * Algorithm:
 *  - inorder() collects the sorted values into list in.
 *  - Use i = 0 and j = in.size() - 1.
 *  - If in.get(i) + in.get(j) == k return true; if the sum is bigger decrement j, else increment i.
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Two Pointers on the Tree (findTarget)
 * Algorithm:
 *  - Set start to the leftmost node and end to the rightmost node.
 *  - While start != end compute sum = start.val + end.val.
 *  - If sum > k move end = findPredecessor(root, end); if sum < k move start = findSuccessor(root, start).
 *  - Return true when sum == k, false when the pointers meet.
 * Time: O(n * h), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: do not use the same node twice (k = 2 * val).
 *  - A HashSet while traversing works for any binary tree in O(n) time and O(n) space.
 *  - Two BST iterators (forward and reverse) give two pointers with O(h) space.
 *  - Empty or single-node tree returns false.
 */
public class TwoSumTree {

    public boolean findTargetExtraSpace(TreeNode root, int k) {
        if (root == null) return false;
        List<Integer> in = new ArrayList<>();

        inorder(root, in);

        int i = 0;
        int j = in.size() - 1;

        while (i < j) {
            if (in.get(i) + in.get(j) == k)
                return true;
            if (in.get(i) + in.get(j) > k)
                j--;
            else i++;
        }

        return false;

    }

    private void inorder(TreeNode root, List<Integer> in) {
        if (root == null) return;
        inorder(root.left, in);
        in.add(root.val);
        inorder(root.right, in);
    }

    public boolean findTarget(TreeNode root, int k) {
        if (root == null) {
            return false;
        }
        TreeNode start = root;
        TreeNode end = root;
        while (start.left != null) {
            start = start.left;
        }
        while (end.right != null) {
            end = end.right;
        }
        while (start != end) {
            int sum = start.val + end.val;
            if (sum > k) {
                end = findPredecessor(root, end);
            } else if (sum < k) {
                start = findSuccessor(root, start);
            } else {
                return true;
            }
        }
        return false;
    }

    private TreeNode findPredecessor(TreeNode root, TreeNode node) {
        TreeNode pre = null;
        TreeNode cur = root;
        while (cur != null) {
            if (cur.val < node.val) {
                pre = cur;
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        return pre;
    }

    private TreeNode findSuccessor(TreeNode root, TreeNode node) {
        TreeNode succ = null;
        TreeNode cur = root;
        while (cur != null) {
            if (cur.val > node.val) {
                succ = cur;
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
        return succ;
    }
}
