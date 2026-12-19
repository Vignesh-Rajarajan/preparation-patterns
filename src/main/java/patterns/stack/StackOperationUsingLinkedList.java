package patterns.stack;

import patterns.linkedlist.Node;

/**
 * Problem: Implement push, pop and print for a stack using a linked list.
 *
 * Approach 1: Linked List
 * Algorithm:
 *  - push(data): create a Node, point node.next to head, then make it the new head.
 *  - pop(): head = head.getNode() to drop the top element.
 *  - printList(): walk from head and print each getData() until the end.
 * Time: O(1) push/pop, O(n) print, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - pop on an empty list dereferences a null head; return a sentinel or throw a clear exception.
 *  - Add peek and size for a complete stack; track size to keep it O(1).
 *  - Not thread-safe; mention synchronization if asked.
 */
public class StackOperationUsingLinkedList {

	static Node head;

	public static void main(String[] args) {
		push(5);
		push(4);
		push(3);
		printList();
		pop();
		printList();
	}

	private static void pop() {
		Node temp = head;
		head = temp.getNode();
	}

	private static void printList() {
		Node temp = head;
		while (null != temp.getNode()) {
			System.out.println(temp.getData());
			temp = temp.getNode();
		}
		System.out.println(temp.getData());

	}

	private static void push(int data) {
		Node node = new Node(data);
		if (null != head) {
			node.setNode(head);
		}
		head = node;
	}

}
