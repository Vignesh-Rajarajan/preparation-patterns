package patterns.trees.postorder;

import patterns.trees.TreeNode;


/**
 * https://leetcode.com/problems/binary-tree-cameras/
 */
/**
 * https://leetcode.com/problems/binary-tree-cameras/
 * Problem: Find the minimum number of cameras needed to monitor every node of a binary tree.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subset of nodes as camera positions.
 *  - For each subset check that every node is covered (itself, parent or a child has a camera).
 *  - Keep the subset with the fewest cameras.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: exponential; the greedy post-order / 3-state DP decides each node from its children only.
 *
 * Approach 2: Greedy Post-order DFS
 * Algorithm:
 *  - dfs() returns a state: NOT_MONITERED (0), MONITERED (1) or CAMERA (2); a null node counts as MONITERED.
 *  - If left or right child is NOT_MONITERED, place a camera here: count++ and return CAMERA.
 *  - Else if a child is CAMERA, this node is covered: return MONITERED.
 *  - Otherwise return NOT_MONITERED so the parent covers it.
 *  - In minCameraCover(), if the root is still NOT_MONITERED add one more camera.
 * Time: O(n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Greedy: put cameras on parents of leaves, never on leaves.
 *  - Root can end up unmonitored; do a final check.
 *  - Null root needs 0 cameras and a single node needs 1.
 *  - A DP with states (camera, covered, not covered) is the proof-friendly alternative.
 */
public class BinaryTreeCamera {

    int count = 0;
    int NOT_MONITERED = 0;
    int MONITERED = 1;
    int CAMERA = 2;

    public int minCameraCover(TreeNode root) {
        if (root == null) return 0;
        if (dfs(root) == NOT_MONITERED) count++;
        return count;
    }

    public int dfs(TreeNode root) {
        /**
         So that leaf doesn't install camera on it
         Note: I will never assign camera to a leaf node.
         It will be better if I assign camera to that leaf's
         parent node,because parent will cover both its
         child as well its own parent as well.
         **/
        if (root == null) return MONITERED;


        int left = dfs(root.left);
        int right = dfs(root.right);

        if (left == NOT_MONITERED || right == NOT_MONITERED) {
            /**
             if any of my child wants me to put a camera on me,
             I will have to put a camera on my self. AND I will tell
             my parent that I have a camera. Not to worry
             */
            count++;
            return CAMERA;
        }

        if (left == CAMERA || right == CAMERA) {
            /**
             If any of my child has a camera, I will
             be covered as well. So, I will tell my parent
             that I am covered
             */
            return MONITERED;
        }

        return NOT_MONITERED;
    }
}
