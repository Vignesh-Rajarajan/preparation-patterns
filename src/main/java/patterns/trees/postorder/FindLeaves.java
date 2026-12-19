package patterns.trees.postorder;

import patterns.trees.TreeNode;

/**
 * https://leetcode.com/problems/find-leaves-of-binary-tree/
 * Given the root of a binary tree, collect a tree's nodes as if you were doing this:
 * Collect all the leaf nodes.
 * Remove all the leaf nodes.
 * Repeat until the tree is empty.
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/find-leaves-of-binary-tree/
 * Problem: Collect the leaves of a tree level by level as leaves are repeatedly removed.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat while the root is non-null: DFS the tree and collect all current leaves.
 *  - Remove those leaves by setting the child pointers to null.
 *  - Add the collected list to the result.
 * Time: O(n^2) worst case (skewed tree), Space: O(h)
 * Why not enough: it re-traverses the tree for each peel; grouping by node height does it in one pass.
 *
 * Approach 2: Group Nodes by Height (post-order DFS)
 * Algorithm:
 *  - calculateHeight() returns -1 for null so a leaf has height 0.
 *  - height = 1 + max(height(left), height(right)).
 *  - If result.size() <= height add a new HashSet to result.
 *  - Add root to result.get(height) and return height.
 *  - calculateHeightNArray() applies the same idea to root.children for an N-ary tree.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Group by height (distance to the deepest leaf below), not by depth.
 *  - The solution does not mutate the tree; the brute force does.
 *  - The result uses sets here; use lists if order within a group matters.
 *  - Null root returns an empty list; the N-ary variant uses the same height idea.
 */
public class FindLeaves {

    private int calculateHeight(TreeNode root, List<Set<TreeNode>> result) {
        if (root == null) return -1;
        int height = 1 + Math.max(calculateHeight(root.left, result), calculateHeight(root.right, result));
        if (result.size() <= height) result.add(new HashSet<>());
        result.get(height).add(root);
        return height;
    }


    public List<Set<TreeNode>> fallingLeaves(TreeNode root) {
        List<Set<TreeNode>> result = new ArrayList<>();
        calculateHeight(root, result);
        return result;
    }


    public int calculateHeightNArray(TreeNode root, List<Set<TreeNode>> result) {
        if (root == null) return -1;
        int max = -1;

        for (TreeNode child : root.children) {
            max = Math.max(max, calculateHeight(child, result));
        }
        int height = 1 + max;

        if (result.size() <= height) result.add(new HashSet<>());
        result.get(height).add(root);
        return height;
    }


}
