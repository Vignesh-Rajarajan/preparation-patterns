package patterns.trees.inorder;

import patterns.trees.TreeNode;
// https://leetcode.com/problems/kth-smallest-element-in-a-bst/
/**
 * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 * Problem: Find the kth smallest (or largest) element in a BST.
 *
 * Method: kthSmallest() - Inorder Traversal with Counter
 * Algorithm:
 *  - result[0] is the visit counter and result[1] stores the answer.
 *  - kthSmallestHelper() goes left, increments result[0], and when result[0] == k stores root.val in result[1].
 *  - Then goes right; it stops early when root is null or result[0] > k.
 * Time: O(h + k), Space: O(h)
 * Brute force (not implemented): inorder traversal into a list (or sort all values) and return list[k - 1]. Time: O(n), Space: O(n)
 *
 * Method: kthLargest() - Reverse Inorder (right, node, left)
 * Algorithm:
 *  - Same counter idea as above but visiting the right subtree first (see kthLargestHelper()).
 * Time: O(h + k), Space: O(h)
 * Brute force (not implemented): inorder traversal into a list and return list[n - k]. Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Frequent insert/delete with many kth queries: augment each node with its subtree size to get O(h) per query.
 *  - Iterative inorder with a stack stops early without recursion; Morris gives O(1) space.
 *  - kth largest = (n - k + 1)th smallest, or use reverse inorder.
 *  - Validate k (1..n) and handle a null root.
 */
public class KthSmallestOrLargest {

    // doing inorder traversal and keeping track of the kth element
    public int kthSmallest(TreeNode root, int k) {
        int[] result = new int[]{0,0};
        kthSmallestHelper(root,k, result);
        return result[1];
    }

    public void kthSmallestHelper(TreeNode root, int k, int[] result){
        if(root==null || result[0]>k) return ;

        kthSmallestHelper(root.left,k,result);
        result[0]++;
        if (result[0]==k){
            result[1]=root.val;
            return;
        }
        kthSmallestHelper(root.right,k,result);

    }

    // doing reverse inorder traversal and keeping track of the kth element
    public int kthLargest(TreeNode root, int k) {
        int[] result = new int[]{0,0};
        kthLargestHelper(root,k, result);
        return result[1];
    }

    public void kthLargestHelper(TreeNode root, int k, int[] result){
        if(root==null || result[0]>k) return ;

        kthLargestHelper(root.right,k,result);
        result[0]++;
        if (result[0]==k){
            result[1]=root.val;
            return;
        }
        kthLargestHelper(root.left,k,result);

    }
}
