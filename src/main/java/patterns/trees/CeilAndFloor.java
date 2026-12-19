package patterns.trees;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: Find the ceil and floor of a key (and of many queries) in a BST.
 *
 * Method: ceilAndFloor() / ceilAndFloorHelper() - BST Descent
 * Algorithm:
 *  - Start at root; if root.val == key set both result[0] and result[1] to it and stop.
 *  - If root.val > key store root.val in result[0] (candidate ceil) and go to root.left.
 *  - Otherwise store root.val in result[1] (candidate floor) and go to root.right.
 *  - Return result when root becomes null.
 * Time: O(h), Space: O(h) recursion
 * Brute force (not implemented): traverse every node and track the smallest value >= key and the largest value <= key. Time: O(n), Space: O(h)
 *
 * Method: closestNodes() / closestNodesHelper() - BST Descent per Query
 * Algorithm:
 *  - For every q in queries create ceilAndFloor filled with -1.
 *  - closestNodesHelper() on equality sets both entries to root.val and returns.
 *  - If root.val > target record root.val as the larger bound and go left, else record it as the smaller bound and go right.
 *  - Add Arrays.asList(ceilAndFloor[0], ceilAndFloor[1]) to result for each query.
 * Time: O(q * h) (O(q * n) on a skewed tree), Space: O(h)
 * Brute force (not implemented): for each query scan the whole tree for its ceil and floor. Time: O(q * n), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Define the result when no ceil or floor exists; -1 is ambiguous if values can be negative.
 *  - Skewed BST makes O(h) degrade to O(n); mention a balanced tree.
 *  - For many queries on a static tree, an inorder array plus binary search gives O(log n) per query after one O(n) build.
 *  - Iterative descent avoids the O(h) recursion stack; check duplicates and keys equal to the root.
 */
public class CeilAndFloor {

    public int[] ceilAndFloor(TreeNode root, int key) {
        int[] result = new int[2];
        ceilAndFloorHelper(root, key, result);
        return result;
    }

    public void ceilAndFloorHelper(TreeNode root, int key, int[] result) {
        if (root == null) return;

        if (root.val == key) {
            result[0] = root.val;
            result[1] = root.val;
            return;
        }

        if (root.val > key) {
            result[0] = root.val;
            ceilAndFloorHelper(root.left, key, result);
        } else {
            result[1] = root.val;
            ceilAndFloorHelper(root.right, key, result);
        }
    }

    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null)
            return result;

        for (int q : queries) {
            int[] ceilAndFloor = new int[2];
            Arrays.fill(ceilAndFloor, -1);
            closestNodesHelper(root, q, ceilAndFloor);
            result.add(Arrays.asList(ceilAndFloor[0], ceilAndFloor[1]));
        }

        return result;
    }

    //In the worst case (skewed tree), this can become O(n), where n is the number of nodes.
    // or we can use inorder traversal to get the sorted list of nodes and then find the closest nodes
    //using binary search
    public void closestNodesHelper(TreeNode root, int target, int[] ceilAndFloor) {
        if (root == null)
            return;

        if (root.val == target) {
            ceilAndFloor[0] = root.val;
            ceilAndFloor[1] = root.val;
            return;
        }

        if (root.val > target) {
            ceilAndFloor[1] = root.val;
            closestNodesHelper(root.left, target, ceilAndFloor);
        } else {
            ceilAndFloor[0] = root.val;// ceil

            closestNodesHelper(root.right, target, ceilAndFloor);
        }
    }

    //private List<Integer> closestBinarySearch(List<Integer> sortedTree, int target){
    //        int min = Integer.MIN_VALUE, max = Integer.MAX_VALUE;
    //        int left = 0, right = sortedTree.size() - 1;
    //
    //
    //        // TreeNode curr = root;
    //
    //        while(left <= right){
    //            int mid = left + (right - left) / 2;
    //            int midVal = sortedTree.get(mid);
    //
    //            if(midVal == target){
    //                min = midVal;
    //                max = midVal;
    //                break;
    //            }
    //
    //            // min_t is the largest value in the tree that is smaller than or equal to
    //            // min_t=  Max(Set of values < target)
    //            //      Set of values < target are
    //            // max_t=  Min(Set of values > target)
    //
    //            if(midVal < target){
    //                min = Math.max(min, midVal);
    //                left = mid + 1;
    //            }else {
    //                max = Math.min(max, midVal);
    //                right = mid - 1;
    //            }
    //        }
    //
    //        min = (min == Integer.MIN_VALUE) ? -1 : min;
    //        max = (max == Integer.MAX_VALUE) ? -1 : max;
    //
    //        return List.of(min, max);
    //    }

}
