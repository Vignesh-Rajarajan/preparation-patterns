package patterns.trees;

import patterns.linkedlist.Node;

/**
 * Problem: Convert a sorted doubly linked list into a height balanced BST by splitting at the middle.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all list values into an array.
 *  - Build the BST from the array with the middle element as root of each range.
 *  - Recurse on the left and right halves.
 * Time: O(n), Space: O(n)
 * Why not enough: it uses O(n) extra memory; this file avoids the array by finding the middle in place, trading time for space.
 *
 * Approach 2: Find Middle + Recursion
 * Algorithm:
 *  - Base cases: null head returns null; single node sets head.prev = null and returns head.
 *  - findMiddleNode() uses slowPointer/fastPointer to get the middle as root.
 *  - Walk temp to the node before root and cut the list with temp.next = null.
 *  - root.prev = formBBST(head) builds the left half; root.next = formBBST(rightStart) builds the right half.
 * Time: O(n log n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Even-length lists have two middles; pick one consistently.
 *  - Pitfall: forgetting to cut the list (temp.next = null) makes the left half run into the right half.
 *  - Empty and single-node lists are the base cases.
 *  - The O(n) bottom-up in-order simulation (see DLLToBBST) improves the O(n log n) time.
 */
public class DLLToBBSTTimeEfficiency {

	static Node head;

	private Node findMiddleNode(Node temp) {
		Node fastPointer, slowPointer;
		fastPointer = slowPointer = temp;

		while (null != fastPointer && null != fastPointer.next) {
			fastPointer = fastPointer.next.next;
			slowPointer = slowPointer.next;
		}
		return slowPointer;
	}

	private Node formBBST(Node head) {
		if (null == head)
			return null;
		if (null == head.next) {
			head.prev = null;
			return head;
		}

		Node root = findMiddleNode(head);
		Node temp = head;

		while (root != temp.next) {
			temp = temp.next;
		}
		temp.next = null;

		Node rightStart = root.next;
		root.prev = formBBST(head);
		root.next = formBBST(rightStart);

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

	public static void main(String[] args) {
		addNode(7);
		addNode(6);
		addNode(5);
		addNode(4);
		addNode(3);
		addNode(2);
		addNode(1);

		DLLToBBSTTimeEfficiency bst = new DLLToBBSTTimeEfficiency();
		bst.preOrder(bst.formBBST(head));

	}

	private void preOrder(Node temp) {
		if (null == temp)
			return;

		System.out.print(temp.getData() + " ");
		preOrder(temp.prev);
		preOrder(temp.next);

	}
}
