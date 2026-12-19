package patterns.twopointers.fastslow;

import patterns.linkedlist.SinglyLinkedListNode;

/**
 * Problem: Find the middle element of a singly linked list.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Traverse the list once to count its nodes (n).
 *  - Traverse again to node index n / 2.
 *  - Return that node.
 * Time: O(n), Space: O(1)
 * Why not enough: needs two passes; fast and slow pointers find the middle in a single pass.
 *
 * Approach 2: Fast-Slow Pointers
 * Algorithm:
 *  - Start slowPointer and fastPointer at head.
 *  - While fastPointer != null and fastPointer.next != null, move slowPointer one step.
 *  - Move fastPointer two steps in the same iteration.
 *  - When fastPointer reaches the end, slowPointer is at the middle; print slowPointer.data.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - For an even number of nodes decide which middle to return - this version returns the second one.
 *  - Empty list: guard against null head before touching head.next.
 *  - Same technique helps to split a list for merge sort or to check a palindrome list.
 */
public class MiddleElement {

	static SinglyLinkedListNode head;

	public static void main(String[] args) {
		head = new SinglyLinkedListNode(1);
		head.next = new SinglyLinkedListNode(2);
		head.next.next = new SinglyLinkedListNode(3);
		head.next.next.next = new SinglyLinkedListNode(4);
		head.next.next.next.next = new SinglyLinkedListNode(5);

		findMiddleElement();
	}

	private static void findMiddleElement() {
		SinglyLinkedListNode temp = head;
		SinglyLinkedListNode slowPointer = temp;
		SinglyLinkedListNode fastPointer = temp;
		while (fastPointer != null && fastPointer.next != null) {
			slowPointer = slowPointer.next;
			fastPointer = fastPointer.next.next;
		}
		System.out.println(slowPointer.data);
	}

}
