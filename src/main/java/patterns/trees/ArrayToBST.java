package patterns.trees;

import patterns.linkedlist.Node;

/**
 * Problem: Convert a sorted array into a height balanced BST (built with linked list Node, prev=left, next=right).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Start with an empty BST.
 *  - Insert the array elements one by one with a normal BST insert.
 *  - Return the root.
 * Time: O(n^2) on sorted input, Space: O(n)
 * Why not enough: inserting in sorted order produces a skewed chain, not a height balanced tree.
 *
 * Approach 2: Recursive Divide and Conquer
 * Algorithm:
 *  - Take mid = (start + end) / 2 of the current range as the root Node.
 *  - If start > end return null.
 *  - node.prev = sortedArrayToBST(arr, start, mid - 1) builds the left subtree.
 *  - node.next = sortedArrayToBST(arr, mid + 1, end) builds the right subtree.
 * Time: O(n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Choosing the lower or upper middle gives different but equally valid balanced trees; confirm either is accepted.
 *  - (start + end) / 2 can overflow for huge indices; start + (end - start) / 2 is safe.
 *  - Empty array returns null; single element returns one node.
 *  - Recursion depth is only O(log n), so stack overflow is not a concern here.
 */
public class ArrayToBST {

	static int i;
	static int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

	Node sortedArrayToBST(int arr[], int start, int end) {

		if (start > end) {
			return null;
		}
		int mid = (start + end) / 2;
		Node node = new Node(arr[mid]);
		node.prev = sortedArrayToBST(arr, start, mid - 1);
		node.next = sortedArrayToBST(arr, mid + 1, end);

		return node;
	}

	public static void main(String[] args) {
		ArrayToBST arrToBSt = new ArrayToBST();
		Node sortedArrayToBST = arrToBSt.sortedArrayToBST(arr, 0, 6);
		preOrder(sortedArrayToBST);
	}

	private static void preOrder(Node converArrayToBST) {
		if (null == converArrayToBST)
			return;
		preOrder(converArrayToBST.prev);
		System.out.print(converArrayToBST.getData() + " ");
		preOrder(converArrayToBST.next);
	}
}
