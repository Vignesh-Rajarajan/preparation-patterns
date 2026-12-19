package patterns.linkedlist;

/**
 * Problem: Basic singly linked list node.
 *
 * Approach 1: Data Structure (no algorithm)
 * Algorithm:
 *  - Holds int data and a next reference.
 *  - The constructor sets data; toString() prints the data.
 *  - Getters and setters expose both fields.
 * Time: O(1) per node, Space: O(1)
 */
public class SinglyLinkedListNode {

	public int data;
	public SinglyLinkedListNode next;

	public SinglyLinkedListNode(int data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "SinglyLinkedListNode{" +
				"data=" + data+
				'}';
	}

	public int getData() {
		return data;
	}

	public void setData(int data) {
		this.data = data;
	}

	public SinglyLinkedListNode getNext() {
		return next;
	}

	public void setNext(SinglyLinkedListNode node) {
		this.next = node;
	}

}
