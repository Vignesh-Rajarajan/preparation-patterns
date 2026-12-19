package patterns.trees.preorder;

import patterns.trees.TreeNode;

import java.util.LinkedList;
import java.util.List;

//https://leetcode.com/problems/binary-tree-paths/
/**
 * https://leetcode.com/problems/binary-tree-paths/
 * Problem: Return all root-to-leaf paths as strings, and the path from the root to a target value.
 *
 * Method: binaryTreePaths() - DFS with Path String
 * Algorithm:
 *  - Pass the string temp down the recursion.
 *  - At a leaf add temp + root.val to result.
 *  - Otherwise append root.val + "->" to temp and recurse left and right.
 * Time: O(n * h), Space: O(h)
 * Brute force (not implemented): build a parent map, then from every leaf climb to the root and reverse the path. Time: O(n * h), Space: O(n)
 *
 * Method: returnRootToLeafPaths() - DFS Backtracking
 * Algorithm:
 *  - Add root.val to result and stop if root.val == targetVal.
 *  - Recurse left and right.
 *  - Remove the last element of result when backtracking.
 * Time: O(n), Space: O(h)
 * Brute force (not implemented): BFS to find the target while building a parent map, then climb from the target to the root. Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Single-node tree gives just the value (no arrow).
 *  - String concatenation copies O(h) each time; a StringBuilder with backtracking avoids it.
 *  - If the target is not found, make sure the result list is cleaned up on backtracking.
 *  - Null root returns an empty list.
 */
public class RootToLeafPaths {
    public List<String> binaryTreePaths(TreeNode root) {
        var result= new LinkedList<String>();
        binaryTreePathsUtil(root, result, "");
        return result;
    }

    public void binaryTreePathsUtil(TreeNode root, List<String> result , String temp ){
        if(root==null) return;
        if ( root.left==null && root.right==null){
            result.add(temp+root.val);
            return;
        }

        temp+=(root.val+"->");
        binaryTreePathsUtil(root.left,result,temp);
        binaryTreePathsUtil(root.right,result,temp);

    }

    public List<Integer> returnRootToLeafPaths(TreeNode root, int targetVal){
       List<Integer> result = new LinkedList<>();
       returnRootToLeafPathsUtil(root,result,targetVal);
       return result;
    }

    public void returnRootToLeafPathsUtil(TreeNode root, List<Integer> result, int targetVal){
        if(root==null) return;
        result.add(root.val);
        if(root.val == targetVal) return;
        returnRootToLeafPathsUtil(root.left,result,targetVal);
        returnRootToLeafPathsUtil(root.right,result,targetVal);
        result.remove(result.size()-1);
    }
}

