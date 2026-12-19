package patterns.trees.levelorder;

import patterns.trees.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/complete-binary-tree-inserter/
 *
 * tricky
 */
/**
 * https://leetcode.com/problems/complete-binary-tree-inserter/
 * Problem: Insert nodes into a complete binary tree while keeping it complete, returning the parent's value.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For insert(val) run a fresh BFS from the root.
 *  - Stop at the first node that is missing a left or right child.
 *  - Attach the new node there and return that parent's value.
 * Time: O(n) per insert, Space: O(n)
 * Why not enough: each insert re-scans the tree; keeping a queue of nodes with free slots makes insert O(1).
 *
 * Approach 2: BFS Queue of Nodes with Free Slots
 * Algorithm:
 *  - Constructor runs BFS: poll nodes that already have both children and offer their children.
 *  - After this the queue front is the first node with a missing child.
 *  - insert(val) creates node and checks parent = queue.peek().
 *  - If parent.left == null set it; otherwise set parent.right and poll parent (now full).
 *  - Always add the new node to the queue and return parent.val.
 * Time: O(n) constructor, O(1) per insert, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Alternative: store nodes in an array so the parent of index i is (i - 1) / 2.
 *  - Constructor must skip full nodes and keep partially filled ones in the queue.
 *  - Pitfall: poll the parent only after its right child is attached.
 *  - Single-node tree: the root is the parent for the first two inserts.
 */
public class CompleteBinaryTreeInserter {
    private final TreeNode root;

    private final Queue<TreeNode> queue;

    public CompleteBinaryTreeInserter(TreeNode root) {
        this.root = root;
        this.queue = new LinkedList<>();
        queue.add(root);
        // iterate till we encounter first non-full node
        while (queue.peek()!=null && queue.peek().left != null && queue.peek().right != null) {
            TreeNode node = queue.poll();
            queue.offer(node.left);
            queue.offer(node.right);
        }
        if (queue.peek()!=null && queue.peek().left != null) {
            queue.offer(queue.peek().left);
        }
    }

    public int insert(int val) {
        TreeNode node = new TreeNode(val);
        TreeNode parent = queue.peek();
        if (parent.left == null) {
            parent.left = node;
        } else if (parent.right == null) {
            parent.right = node;
            queue.poll(); // remove parent from queue as it is full
        }
        queue.add(node);
        return parent.val;
    }

    public TreeNode get_root() {
        return root;
    }
}
