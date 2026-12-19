package patterns.trees.preorder;

import patterns.trees.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Problem: Path sum problems: does a root-to-leaf path with targetSum exist, and list all such paths.
 *
 * Method: hasPathSum() - Recursive DFS
 * Algorithm:
 *  - Return false for a null root.
 *  - At a leaf return true if targetSum - root.val == 0.
 *  - Recurse into left and right with targetSum - root.val and OR the results.
 * Time: O(n), Space: O(h)
 * Brute force (not implemented): enumerate every root-to-leaf path, sum each and compare with targetSum. Time: O(n * h), Space: O(h)
 *
 * Method: pathSum() / pathSumUtil() - DFS Backtracking
 * Algorithm:
 *  - Add root.val to tempList.
 *  - At a leaf with targetSum - root.val == 0 add a copy of tempList to result.
 *  - Recurse left and right with the reduced target.
 *  - Remove the last element of tempList before returning (backtrack).
 * Time: O(n^2) worst case, Space: O(h)
 * Brute force (not implemented): generate all root-to-leaf paths first, then filter those whose sum equals the target. Time: O(n * h), Space: O(n * h)
 *
 * Follow-ups / Watch out:
 *  - Only root-to-leaf paths count; an internal node with a matching sum is not enough.
 *  - Negative values mean you cannot prune when the remaining target goes below 0.
 *  - Null root returns false / empty list even when the target is 0.
 *  - Copy tempList when adding it to the result and remove the last element when backtracking.
 */
public class PathSum {


    /**
     * Given the root of a binary tree and an integer targetSum,
     * return true if the tree has a root-to-leaf
     * path such that adding up all the values along the path equals targetSum.
     * <p>
     * A leaf is a node with no children.
     */
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null && targetSum - root.val == 0) return true;
        boolean left = hasPathSum(root.left, targetSum - root.val);
        boolean right = hasPathSum(root.right, targetSum - root.val);

        return left || right;
    }

    /**
     * Given the root of a binary tree and an integer targetSum,
     * return all root-to-leaf paths where each path's sum equals targetSum.
     * <p>
     * A leaf is a node with no children.
     * <p>
     * Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
     * Output: [[5,4,11,2],[5,8,4,5]]
     */

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if (root == null) return Collections.emptyList();
        List<List<Integer>> result = new ArrayList<>();
        pathSumUtil(root, result, targetSum, new ArrayList<>());
        return result;
    }

    public void pathSumUtil(TreeNode root, List<List<Integer>> result, int targetSum, List<Integer> tempList) {
        if (root == null) return;
        tempList.add(root.val);
        if (root.left == null && root.right == null && targetSum - root.val == 0) {
            result.add(new ArrayList<>(tempList));
        }

        pathSumUtil(root.left, result, targetSum - root.val, tempList);
        pathSumUtil(root.right, result, targetSum - root.val, tempList);
        tempList.remove(tempList.size() - 1);
    }

}
