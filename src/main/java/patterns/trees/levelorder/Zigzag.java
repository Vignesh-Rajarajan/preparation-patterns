package patterns.trees.levelorder;

import patterns.trees.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

//https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
/**
 * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 * Problem: Return the zigzag level order traversal of a binary tree (alternate left-to-right and right-to-left).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Do a normal level-order traversal collecting each level in a list.
 *  - Keep a level counter.
 *  - Reverse every second level list before adding it to the result.
 * Time: O(n), Space: O(n)
 * Why not enough: it is fine asymptotically; the in-loop alternative is to fill each level in order directly without a reverse.
 *
 * Approach 2: BFS Level Order with Direction Flag
 * Algorithm:
 *  - Queue is processed level by level with n = queue.size() and a level counter starting at 1.
 *  - On odd levels append temp.val to tempList; on even levels insert at index 0 with tempList.add(0, temp.val).
 *  - Offer temp.left and temp.right if present.
 *  - Add tempList to result and increment level.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - add(0, x) on an ArrayList costs O(w) per call; use a Deque/LinkedList addFirst or reverse once.
 *  - Null root returns an empty list.
 *  - DFS with a level index (add front/back by parity) also works.
 *  - Two-stack iterative version avoids an explicit direction reversal.
 */
public class Zigzag {

    public List<List<Integer>> zigzagTraversal(TreeNode root) {
        List<List<Integer>> result= new ArrayList<>();
        if(root==null) return result;

        Queue<TreeNode> queue= new ArrayDeque<>();
        int level=1;
        queue.offer(root);
        while(!queue.isEmpty()){
            int n= queue.size();
            List<Integer> tempList= new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode temp=queue.poll();
                if(level%2!=0){
                    tempList.add(temp.val);
                }else{
                    tempList.add(0,temp.val);
                }
                if(temp.left!=null) queue.offer(temp.left);
                if(temp.right!=null) queue.offer(temp.right);
            }
            level++;
            result.add(tempList);
        }
        return result;
    }
}
