package patterns.linkedlist;

/**
 * Problem: General purpose node for linked lists and trees.
 *
 * Approach 1: Data Structure (no algorithm)
 * Algorithm:
 *  - Holds an int data and the references left, right, next, child and prev.
 *  - Provides getters and setters for these fields.
 *  - Used by the other linked list solutions to build lists.
 * Time: O(1) per node, Space: O(1)
 */
public class Node {

	public Node left;
	public Node right;
	public Node next;
	public int data;
	public Node child;
	public Node prev;

	public Node(int data) {
		this.data = data;
	}

	public Node getLeft() {
		return left;
	}

	public void setLeft(Node left) {
		this.left = left;
	}

	public Node getRight() {
		return right;
	}

	public void setRight(Node right) {
		this.right = right;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}

	public int getData() {
		return data;
	}

	public void setData(int data) {
		this.data = data;
	}

	public void setNode(Object o) {
	}

	public Node getNode() {
		return this;
	}
}
