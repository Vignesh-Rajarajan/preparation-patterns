package patterns.stack;

import patterns.linkedlist.Node;

/**
 * Problem: Basic linked-list based stack operations on a Node chain.
 *
 * Approach 1: Linked List
 * Algorithm:
 *  - push(tail, data): attach new Node(data) as tail.next.
 *  - pop(tail, root): walk temp from root to the second-last node.
 *  - Set temp.next = null to remove the last node.
 *  - isEmpty() and isFull() are empty stubs.
 * Time: O(1) push, O(n) pop, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - pop walks from root to the second-last node (O(n)); keeping a head pointer makes both operations O(1).
 *  - Popping from an empty or single-node list needs explicit handling to avoid a NullPointerException.
 *  - isEmpty and isFull are stubs; a linked stack never needs isFull.
 */
public class StackImpl {

	public void push(Node tail, int data) {
		tail.next = new Node(data);
	}

	public void pop(Node tail, Node root) {
		Node temp = root;
		while (temp.next != null && temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
	}

	public void isEmpty() {
	}

	public void isFull() {

	}
}
