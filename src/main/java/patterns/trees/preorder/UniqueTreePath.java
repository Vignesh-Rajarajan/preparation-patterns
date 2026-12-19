package patterns.trees.preorder;

import patterns.trees.TreeNode;

import java.util.HashSet;

/**
 * Given Binary tree, return the number of nodes on the longest distinct path that starts at the root.
 * Grab Codility
 * Question states that if the current node val is seen anywhere in the tree, stop proceeding further
 */
/**
 * Problem: Return the number of nodes on the longest root-down path that has all distinct values.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every root-to-node path.
 *  - For each path insert its values into a fresh set and track the longest prefix with no repeat.
 *  - Keep the maximum.
 * Time: O(n * h), Space: O(h)
 * Why not enough: the set is rebuilt for each path; one DFS with add/remove backtracking shares work.
 *
 * Approach 2: DFS with HashSet Backtracking
 * Algorithm:
 *  - helper() returns if root is null or set already contains root.val (stop on a repeated value).
 *  - Add root.val to set and update result = Math.max(result, set.size()).
 *  - Recurse into left and right.
 *  - Remove root.val from set on the way back.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: only remove root.val on the way back if it was added by this call.
 *  - The path may end at any node, not only a leaf; confirm it counts nodes (not edges).
 *  - Null root returns 0.
 *  - Duplicates deeper in a branch cut that branch but not the sibling branch.
 */
public class UniqueTreePath {

    int result = 0;

    public int solution(TreeNode T) {
        // write your code in Java SE 8
        HashSet<Integer> set = new HashSet<>();
        helper(T, set);
        return result;

    }

    private void helper(TreeNode root, HashSet<Integer> set) {
        if (root == null)
            return;
        if (set.contains(root.val)) {
            return;
        }
        set.add(root.val);
        result = Math.max(result, set.size());
        helper(root.left, set);
        helper(root.right, set);
        set.remove(root.val);

    }
}
