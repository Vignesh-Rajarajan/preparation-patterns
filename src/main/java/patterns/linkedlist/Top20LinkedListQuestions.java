package patterns.linkedlist;

/**
 * https://www.geeksforgeeks.org/top-20-linked-list-interview-question/
 *
 */
/**
 * https://www.geeksforgeeks.org/top-20-linked-list-interview-question/
 * Problem: Collection of classic linked list interview questions (each method is separate).
 *
 * Method: reversePair()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, swap each adjacent pair and write them back.
 * Time: O(n), Space: O(n)
 * Why not enough: extra space and rewrites values instead of relinking.
 * Approach 1: Recursion
 * Algorithm:
 *  - Take temp = head.next, set head.next = temp.next and temp.next = head.
 *  - Make temp the new head.
 *  - Recurse on head.next.next = reversePair(head.next.next).
 * Time: O(n), Space: O(n)
 *
 * Method: reverseKNodes()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, reverse each block of k and write them back.
 * Time: O(n), Space: O(n)
 * Why not enough: extra space; pointer reversal per block is O(1) extra.
 * Approach 2: Recursion (Reverse K Nodes)
 * Algorithm:
 *  - Reverse up to k nodes with prev, curr, next.
 *  - If curr != null, set root.next = reverseKNodes(curr, k).
 *  - Return prev as the new head.
 * Time: O(n), Space: O(n/k)
 *
 * Method: removeDuplicatesFromSortedLinkedList()
 * Brute Force (not implemented here):
 *  - Store seen values in a HashSet and delete nodes whose value was already seen.
 * Time: O(n), Space: O(n)
 * Why not enough: unneeded set; the list is sorted so duplicates are adjacent.
 * Approach 3: Single Pointer Skip
 * Algorithm:
 *  - Compare curr with next = curr.next.
 *  - If next.data == curr.data, set curr.next = next.next.
 *  - Otherwise advance curr.
 * Time: O(n), Space: O(1)
 *
 * Method: printMiddleElement()
 * Brute Force (not implemented here):
 *  - Pass 1: count the length L.
 *  - Pass 2: walk L / 2 nodes from head.
 * Time: O(n) two passes, Space: O(1)
 * Why not enough: two passes; fast/slow pointers need one.
 * Approach 4: Fast-Slow Pointers
 * Algorithm:
 *  - Start slowPointer = head and fastPointer = head.next.
 *  - Move slowPointer one step and fastPointer two steps while fastPointer and fastPointer.next exist.
 *  - slowPointer is the middle.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Fixed: reversePair()'s base case used to return null, which dropped the last node of an odd-length list; it now returns head.
 *  - printMiddleElement(): slow = head and fast = head.next picks the first middle for even length; know which one is expected.
 *  - reverseKNodes() leaves a trailing group shorter than k reversed here; the LeetCode version leaves it untouched.
 *  - Recursive versions use O(n) or O(n/k) stack; prefer iterative when lists are long.
 */
public class Top20LinkedListQuestions {

	static Node head;

	private Top20LinkedListQuestions() {
		head = new Node(1);
		head.next = new Node(2);
		head.next.next = new Node(3);
		head.next.next.next = new Node(4);
		head.next.next.next.next = new Node(5);
		head.next.next.next.next.next = new Node(6);
		head.next.next.next.next.next.next = new Node(7);
		head.next.next.next.next.next.next.next = new Node(8);
		head.next.next.next.next.next.next.next.next = new Node(9);
		head.next.next.next.next.next.next.next.next.next = new Node(10);
	}

	public static void main(String[] args) {
		Top20LinkedListQuestions list = new Top20LinkedListQuestions();
		// Node middleElement = list.printMiddleElement();
		// System.out.println(middleElement.data);
		// list.flattenLinkedList();
		// list.removeDuplicatesFromSortedLinkedList();
		// list.add1ToLinkedList();
		Node reverseHead = list.reversePair(head);
		printList(reverseHead);
		/*
		 * Node root = list.reverseKNodes(head, 3);
		 * 
		 */
	}

	private static void printList(Node root) {
		while (root != null) {
			System.out.println(root.data);
			root = root.next;
		}

	}

	private Node reversePair(Node head) {
		Node temp;
		if (head == null || head.next == null) {
			return head;
		}

		temp = head.next;
		head.next = temp.next;
		temp.next = head;
		head = temp;

		head.next.next = reversePair(head.next.next);

		return head;

	}

	private Node reverseKNodes(Node root, int k) {
		Node curr = root;
		Node next = null;
		Node prev = null;
		int index = 0;
		while (k > index && curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
			index++;
		}

		if (curr != null) {
			root.next = reverseKNodes(curr, k);
		}

		return prev;
	}

	private void add1ToLinkedList() {
		Node curr = reverseList(head);
		int carry = 1;
		int sum = 0;
		Node temp = null;
		// https://www.geeksforgeeks.org/add-1-number-represented-linked-list/

	}

	private Node reverseList(Node curr) {
		Node prev = null, next;

		while (curr.next != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		return curr;
	}

	private void removeDuplicatesFromSortedLinkedList() {
		Node head = getDuplicateList();
		Node next = null;
		Node curr = head;

		while (curr.next != null) {
			next = curr.next;
			if (next.data == curr.data) {
				curr.next = next.next;
			} else {
				curr = curr.next;
			}
		}

		while (head.next != null) {
			System.out.println(head.data);
			head = head.next;
		}
		System.out.println(head.data);
	}

	private Node getDuplicateList() {
		Node head = new Node(1);
		head.next = new Node(1);
		head.next.next = new Node(1);
		head.next.next.next = new Node(4);
		head.next.next.next.next = new Node(5);
		head.next.next.next.next.next = new Node(6);
		head.next.next.next.next.next.next = new Node(6);
		head.next.next.next.next.next.next.next = new Node(8);
		head.next.next.next.next.next.next.next.next = new Node(8);
		head.next.next.next.next.next.next.next.next.next = new Node(10);
		return head;
	}

	private Node printMiddleElement() {

		if (head == null) {
			return null;
		}
		Node slowPointer = head;
		if (head.next == null) {
			return head;
		}
		Node fastPointer = head.next;

		while (fastPointer != null && fastPointer.next != null) {
			slowPointer = slowPointer.next;
			fastPointer = fastPointer.next.next;
		}
		return slowPointer;
	}

}
