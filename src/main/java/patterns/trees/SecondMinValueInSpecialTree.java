package patterns.trees;

/**
 * https://leetcode.com/problems/second-minimum-node-in-a-binary-tree
 */
/**
 * https://leetcode.com/problems/second-minimum-node-in-a-binary-tree
 * Problem: Find the second smallest value in a tree where each node has 0 or 2 children and root.val is the min of its children.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the tree and put all values in a sorted set (or sort a list).
 *  - Take the smallest value, that is root.val.
 *  - Return the next larger distinct value, or -1 if none.
 * Time: O(n log n), Space: O(n)
 * Why not enough: it visits and stores every value; the root-is-min property lets DFS stop descending once a value above root.val is found.
 *
 * Approach 2: Recursive DFS
 * Algorithm:
 *  - root.val is the minimum; if root.left == null return -1.
 *  - For the left side: if root.val != root.left.val use root.left.val as candidate, otherwise recurse into root.left.
 *  - Do the same for the right child to get right.
 *  - If left or right is -1 return Math.max(left, right), otherwise return Math.min(left, right).
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Second smallest means distinct: duplicates of the minimum do not count.
 *  - Return -1 when all values are equal.
 *  - Use long/sentinel carefully if node values can be Integer.MAX_VALUE.
 *  - Single node returns -1.
 */
public class SecondMinValueInSpecialTree {

    public int findSecondMinimumValue(TreeNode root) {
        // tree is not empty
        // root != null

        // each node in this tree has exactly two or zero sub-node
        if (root.left == null) {
            return -1;
        }

        int left = -1;
        if (root.val != root.left.val) {
            // find a value bigger than root.val
            left = root.left.val;
        } else {
            left = findSecondMinimumValue(root.left);
        }

        int right = -1;
        if (root.val != root.right.val) {
            right = root.right.val;
        } else {
            right = findSecondMinimumValue(root.right);
        }

        if (left == -1 || right == -1) {
            // the bigger value is left or right, or it not exist
            return Math.max(left, right);
        } else {
            // the min of left and right is what we want
            return Math.min(left, right);
        }
    }
}
