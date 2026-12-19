package patterns.linkedlist;

/**
 * Problem: Collection of basic linked list exercises (each method is separate).
 *
 * Method: mergeList()
 * Brute Force (not implemented here):
 *  - Copy the values of both lists into an array and sort it.
 *  - Build a new list from the sorted values.
 * Time: O((m + n) log(m + n)), Space: O(m + n)
 * Why not enough: ignores that the inputs are sorted.
 * Approach 1: Recursion (merge two sorted lists)
 * Algorithm:
 *  - If a or b is null, return the other.
 *  - Pick the smaller of a.data / b.data as c.
 *  - Set c.next to the recursive merge of the remaining nodes.
 * Time: O(m + n), Space: O(m + n)
 *
 * Method: reverseLinkedListPractise()
 * Brute Force (not implemented here):
 *  - Push all nodes onto a stack.
 *  - Pop them one by one and relink next pointers.
 * Time: O(n), Space: O(n)
 * Why not enough: extra stack; in-place pointer reversal is O(1) space.
 * Approach 2: Iterative Reversal
 * Algorithm:
 *  - Walk curr from head with prev = null.
 *  - Store next = curr.next, set curr.next = prev.
 *  - Advance prev = curr and curr = next.
 * Time: O(n), Space: O(1)
 *
 * Method: findCyclic() / middleOfTheLinkedList()
 * Brute Force (not implemented here):
 *  - Store every visited node in a HashSet.
 *  - A node seen twice means a cycle; null means no cycle.
 * Time: O(n), Space: O(n)
 * Why not enough: extra set; Floyd's slow/fast pointers use O(1) space.
 * Approach 3: Fast-Slow Pointers
 * Algorithm:
 *  - Move slowPointer one step and fastPointer two steps.
 *  - findCyclic() reports a cycle when slowPointer == fastPointer.
 *  - middleOfTheLinkedList() prints slowPointer when fastPointer reaches the end.
 * Time: O(n), Space: O(1)
 *
 * Method: findNthNode()
 * Brute Force (not implemented here):
 *  - Pass 1: count the length L.
 *  - Pass 2: walk L - n nodes from head.
 * Time: O(n), Space: O(1)
 * Why not enough: two passes; the fixed-gap pointers need one.
 * Approach 4: Two Pointers (Fixed Gap)
 * Algorithm:
 *  - Advance temp n - 1 nodes from head.
 *  - Move temp and nthNode together until temp.getNode() == null.
 *  - nthNode is the nth node from the end.
 * Time: O(n), Space: O(1)
 *
 * Method: cloneRandomLinkedList()
 * Brute Force (not implemented here):
 *  - Map every original node to a new node in a HashMap.
 *  - Wire next and random through the map.
 * Time: O(n), Space: O(n)
 * Why not enough: interleaving clones removes the extra map.
 * Approach 5: Interleave Cloned Nodes
 * Algorithm:
 *  - Insert a clone after each original node.
 *  - Set the clone's random from the original's random.next.
 *  - Separate the two lists.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - mergeList() is recursive: depth m + n can overflow the stack on long lists; the iterative dummy-node merge is O(1) space.
 *  - Cycle follow-up: after Floyd detects a meeting point, reset one pointer to head to find the cycle start.
 *  - middleOfTheLinkedList(): decide which middle to return for even length (first or second).
 *  - findNthNode(): n larger than the length and n <= 0 must be validated; random pointers may be null or point to the node itself.
 */
public class AllProblems {

	static Node head;
	static int size;
	static RandomListNode randomHead;

	public static void main(String[] args) {
		addNode(2);
		addNode(5);
		addNode(8);
		addNode(10);
		addNode(12);
		// findNthNode(3);
		// findCyclic();
		// reverseLinkedList();
		// middleOfTheLinkedList();
		// printListInReverse(head);
		// reversePairLinkedListIterative();
		// reverseLinkedListUsingRecursiveMethod(head);
		// cloneRandomLinkedList();
		// printList();
		// reverseLinkedListPractise();
		Node head2 = new Node(1);
		head2.next = new Node(4);
		head2.next.next = new Node(7);
		head2.next.next = new Node(9);
		head2.next.next.next = new Node(19);
		head2.next.next.next.next = new Node(29);
		Node result = mergeList(head, head2);

		while (result != null) {
			System.out.print(result.data + " ");
			result = result.next;
		}
	}

	private static Node mergeList(Node a, Node b) {
		System.out.println(a + "->" + b);
		Node c = null;
		if (a == null)
			return b;
		if (b == null)
			return a;

		if (a.data < b.data) {
			c = a;
			c.next = mergeList(a.next, b);
		} else {
			c = b;
			c.next = mergeList(b.next, a);
		}
		return c;
	}

	private static void cloneRandomLinkedList() {

		RandomListNode node1 = new RandomListNode(1);
		RandomListNode node2 = new RandomListNode(2);
		RandomListNode node3 = new RandomListNode(3);
		RandomListNode node4 = new RandomListNode(4);
		RandomListNode node5 = new RandomListNode(5);

		randomHead = node1;

		node1.next = node2;
		node2.next = node3;
		node3.next = node4;
		node4.next = node5;

		node1.random = node3;
		node2.random = node1;
		node3.random = node5;
		node4.random = node3;
		node5.random = node2;

		// create cloned node between original nodes
		RandomListNode temp = randomHead;
		while (null != temp) {
			RandomListNode rn = new RandomListNode(temp.data + 0.5);
			rn.next = temp.next;
			temp.next = rn;
			temp = rn.next;
		}
		RandomListNode assignTemp = randomHead;
		while (null != assignTemp) {
			assignTemp.next.random = assignTemp.random.next;

			assignTemp = assignTemp.next;
		}

		temp = randomHead;
		while (null != temp && null != temp.next) {
			assignTemp.next.next = assignTemp.next.next.next;

		}

		RandomListNode tempp = randomHead;
		while (tempp != null) {
			System.out.println(tempp.data);
			tempp = tempp.next;
		}

	}

	private static Node reverseLinkedListUsingRecursiveMethod(Node curr) {

		if (null == curr)
			return null;

		Node prev = reverseLinkedListUsingRecursiveMethod(curr.next);
		if (null != prev)
			prev.next = curr;
		else
			head = curr;
		return curr;

	}

	private static void reversePairLinkedListIterative() {

		Node temp1 = null;
		Node realHead = null;
		while (head != null && head.next != null) {
			if (temp1 != null)
				temp1.next.next = head.next;

			temp1 = head.next;
			head.next = head.next.next;
			temp1.next = head;
			if (realHead == null)
				realHead = temp1;
			head = head.next;
		}
		while (realHead != null) {
			System.out.println(realHead.data);
			realHead = realHead.next;
		}
	}

	private static Object printListInReverse(Node temp) {
		if (temp != null) {
			printListInReverse(temp.getNode());
			System.out.println(temp.getData());
		}
		return null;
	}

	private static void middleOfTheLinkedList() {

		Node fastPointer = head;
		Node slowPointer = head;
		while (fastPointer.getNode() != null && fastPointer.getNode().getNode() != null) {
			slowPointer = slowPointer.getNode();
			fastPointer = fastPointer.getNode().getNode();
			if (fastPointer.getNode() == null || fastPointer.getNode().getNode() == null) {
				System.out.println(slowPointer.getData());
			}
		}
	}

	private static void reverseLinkedList() {
		Node curr = head;
		Node prev = curr;
		if (head.getNode() != null) {
			curr = curr.getNode();
		}
		while (curr.getNode() != null) {
			Node next = curr.getNode();
			curr.setNode(prev);
			prev = curr;
			curr = next;
		}
		curr.setNode(prev);
		head = curr;
	}

	private static void reverseLinkedListPractise() {
		Node curr = head;
		Node prev = null;
		Node next = null;
		while (curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		curr = prev;
		while (curr != null) {
			System.out.println(curr.data);
			curr = curr.next;
		}
	}

	private static void findCyclic() {
		Node slowPointer = head;
		Node fastPointer = head;
		System.out.println("slow pointer : " + slowPointer.getData() + "and Fast pointer :" + fastPointer.getData());
		while (fastPointer.getNode() != null && fastPointer.getNode().getNode() != null) {
			slowPointer = slowPointer.getNode();
			fastPointer = fastPointer.getNode().getNode();
			if (slowPointer == fastPointer) {
				System.out.println("Gotcha its cyclic" + slowPointer + "::" + fastPointer);
				return;
			} else {
				System.out.println("slow pointer : " + slowPointer + "and Fast pointer :" + fastPointer);
			}
		}
	}

	private static void findNthNode(int n) {
		Node temp = head;
		Node nthNode = head;
		int index = 1;
		while (index < n) {
			temp = temp.getNode();
			index++;
		}

		while (temp.getNode() != null) {
			temp = temp.getNode();
			nthNode = nthNode.getNode();
		}

		System.out.println("Nth Node from end: " + nthNode.getData());

	}

	private static void printList() {
		Node temp = head;
		int index = 0;
		while (index < size) {
			System.out.println(temp.getData());
			temp = temp.getNode();
			index++;
		}
	}

	private static void addNode(int data) {
		Node node = new Node(data);
		if (head == null) {
			head = node;
			node.setNode(null);
		} else {
			Node temp = head;
			int index = 1;
			while (index < size) {
				temp = temp.getNode();
				index++;
			}
			temp.setNode(node);
			node.setNode(null);
		}
		size++;
	}
}
