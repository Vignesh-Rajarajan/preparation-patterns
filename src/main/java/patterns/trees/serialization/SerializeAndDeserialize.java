package patterns.trees.serialization;

import patterns.trees.TreeNode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 * The video to explain this code is here: https://www.youtube.com/watch?v=suj1ro8TIVY
 */

/**
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 * Problem: Serialize a binary tree to a string and deserialize it back.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Serialize the tree by writing its inorder and preorder traversals.
 *  - Deserialize by rebuilding from the two arrays with the inorder/preorder construction.
 *  - Return the rebuilt root.
 * Time: O(n) with a map, Space: O(n)
 * Why not enough: it doubles the data and requires unique values; null markers let one preorder string encode the shape.
 *
 * Approach 2: Preorder with Null Marker
 * Algorithm:
 *  - serialize() returns NULL_SYMBOL for null, else root.val + DELIMITER + serialize(left) + DELIMITER + serialize(right).
 *  - deserialize() splits data by DELIMITER into the queue nodesLeftToMaterialize.
 *  - deserializeHelper() polls a value; null or NULL_SYMBOL returns null.
 *  - Otherwise create a TreeNode, then build newNode.left and newNode.right recursively in preorder.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Negative values and multi-digit numbers: use a delimiter and parse tokens.
 *  - Repeated string concatenation is O(n^2); use a StringBuilder.
 *  - BFS/level-order serialization avoids deep recursion on skewed trees.
 *  - Empty tree must round-trip (null marker only).
 */
public class SerializeAndDeserialize {

    private static final String NULL_SYMBOL = "X";
    private static final String DELIMITER = ",";

    public String serialize(TreeNode root) {

        if (root == null) {
            return NULL_SYMBOL;
        }

        StringBuilder sb = new StringBuilder();
        String left = serialize(root.left);
        String right = serialize(root.right);
        // root, left, right pre-order traversal
        sb.append(root.val).append(DELIMITER).append(left).append(DELIMITER).append(right);

        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        Queue<String> nodesLeftToMaterialize = new LinkedList<>(Arrays.asList(data.split(DELIMITER)));
        return deserializeHelper(nodesLeftToMaterialize);
    }

    public TreeNode deserializeHelper(Queue<String> nodesLeftToMaterialize) {

        String valueForNode = nodesLeftToMaterialize.poll();

        if (valueForNode == null || valueForNode.equals(NULL_SYMBOL) || valueForNode.trim().isEmpty()) {
            return null;
        }

        TreeNode newNode = new TreeNode(Integer.parseInt(valueForNode));
        newNode.left = deserializeHelper(nodesLeftToMaterialize);
        newNode.right = deserializeHelper(nodesLeftToMaterialize);

        return newNode;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);
        SerializeAndDeserialize sede = new SerializeAndDeserialize();
        String serialize = sede.serialize(root);
        System.out.println(serialize);
        TreeNode deserialze = sede.deserialize(serialize);
        sede.printTree(deserialze);
    }

    public void printTree(TreeNode node) {
        if (node == null) {
            System.out.print("X,");
            return;
        }
        System.out.print(node.val + ",");
        printTree(node.left);
        printTree(node.right);
    }

}

