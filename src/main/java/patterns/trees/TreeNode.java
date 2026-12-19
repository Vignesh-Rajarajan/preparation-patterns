package patterns.trees;

import java.util.Collection;

/**
 * Basic binary tree node holding val, left, right and an optional children collection.
 */
public class TreeNode {
    public TreeNode left;
    public TreeNode right;
    public int val;
    public Collection<TreeNode> children;

    public TreeNode(int val) {
        this.val = val;
    }

    public String toString() {
        return val + "";
    }
}