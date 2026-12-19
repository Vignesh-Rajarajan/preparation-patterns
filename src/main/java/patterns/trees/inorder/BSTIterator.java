package patterns.trees.inorder;

import patterns.trees.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

// https://leetcode.com/problems/binary-search-tree-iterator/
/**
 * https://leetcode.com/problems/binary-search-tree-iterator/
 * Problem: Iterator over a BST returning values in ascending order with next() and hasNext().
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - In the constructor do a full inorder traversal and store all values in a list.
 *  - Keep an index pointer starting at 0.
 *  - next() returns list[index++] and hasNext() checks index < size.
 * Time: O(n) constructor, O(1) per next(), Space: O(n)
 * Why not enough: it stores every value; the stack approach uses only O(h) memory.
 *
 * Approach 2: Controlled Inorder with Stack
 * Algorithm:
 *  - Constructor pushes root and all its left descendants on the stack.
 *  - next() pops curr, then pushes curr.right and all of that node's left descendants.
 *  - Return curr.val.
 *  - hasNext() is !stack.isEmpty().
 * Time: O(1) amortized per next(), Space: O(h)
 *
 * Follow-ups / Watch out:
 *  - Interviewers usually require O(h) memory and O(1) amortized next().
 *  - Follow-up: add hasPrevious()/prev() (bidirectional iterator) with two stacks or a list cursor.
 *  - Modifying the tree while iterating invalidates the stack.
 *  - Calling next() on an exhausted iterator should be defined (exception or sentinel).
 */
public class BSTIterator {
    Deque<TreeNode> stack;

    public BSTIterator(TreeNode root) {
        stack = new ArrayDeque<>();
        for (TreeNode node = root; node != null; node = node.left) {
            stack.push(node);
        }
    }

    public int next() {
        if (!hasNext()) return -1;
        TreeNode curr = stack.pop();
        TreeNode right = curr.right;
        while (right != null) {
            stack.push(right);
            right = right.left;
        }
        return curr.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
