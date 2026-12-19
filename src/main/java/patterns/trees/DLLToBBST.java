package patterns.trees;

import patterns.linkedlist.Node;

/**
 * Problem: Convert a sorted doubly linked list into a height balanced BST (prev=left, next=right).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all list node values (or nodes) into an array.
 *  - Build the BST from the array with mid = (start + end) / 2 as the root of each range.
 *  - Recurse on the left and right halves.
 * Time: O(n), Space: O(n)
 * Why not enough: it needs O(n) extra memory; the in-order simulation reuses the list nodes with O(log n) stack.
 *
 * Approach 2: In-order Simulation (count nodes, build bottom-up)
 * Algorithm:
 *  - countNodes(head) gives n, the number of list nodes.
 *  - sortedListToBSTRecur(n) first builds the left subtree with n / 2 nodes.
 *  - The current head becomes root: root.prev = left, then head = head.next.
 *  - root.next = sortedListToBSTRecur(n - n / 2 - 1) builds the right subtree.
 * Time: O(n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - head must advance as the left subtree is consumed (shared pointer / field); passing it by value breaks it.
 *  - Empty list returns null; with an even count the left half gets n / 2 nodes.
 *  - Compare with the slow/fast middle approach (O(n log n)) in DLLToBBSTTimeEfficiency.
 *  - Recursion depth is O(log n) since the tree stays balanced.
 */
public class DLLToBBST {

	static Node head;

	public static void main(String[] args) {
		addNode(7);
		addNode(6);
		addNode(5);
		addNode(4);
		addNode(3);
		addNode(2);
		addNode(1);

		DLLToBBST bst = new DLLToBBST();
		bst.preOrder(bst.sortedListToBST());
	}

	Node sortedListToBST() {
		int n = countNodes(head);
		return sortedListToBSTRecur(n);
	}

	Node sortedListToBSTRecur(int n) {
		if (n <= 0)
			return null;
		Node left = sortedListToBSTRecur(n / 2);
		Node root = head;
		root.prev = left;
		head = head.next;
		root.next = sortedListToBSTRecur(n - n / 2 - 1);

		return root;
	}

	private static void addNode(int i) {

		Node node = new Node(i);
		if (null == head) {
			head = node;
		} else {
			Node temp = head;
			while (null != temp.next) {
				temp = temp.next;
			}
			temp.next = node;
			node.prev = temp;
		}
	}

	int countNodes(Node head) {
		int count = 0;
		Node temp = head;
		while (temp != null) {
			temp = temp.next;
			count++;
		}
		return count;
	}

	void preOrder(Node node) {
		if (node == null)
			return;
		System.out.print(node.data + " ");
		preOrder(node.prev);
		preOrder(node.next);
	}
}
