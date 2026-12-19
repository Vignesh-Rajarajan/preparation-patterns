package patterns.linkedlist;

/**
 * Problem: Node for a linked list with an extra random pointer.
 *
 * Approach 1: Data Structure (no algorithm)
 * Algorithm:
 *  - Holds double data plus next and random references.
 *  - The constructor RandomListNode(double d) sets data = d.
 *  - Getters and setters expose each field.
 * Time: O(1) per node, Space: O(1)
 */
public class RandomListNode {
	RandomListNode next;
	RandomListNode random;
	double data;

	public RandomListNode(double d) {
		data = d;
	}

	public RandomListNode getNext() {
		return next;
	}

	public void setNext(RandomListNode next) {
		this.next = next;
	}

	public RandomListNode getRandom() {
		return random;
	}

	public void setRandom(RandomListNode random) {
		this.random = random;
	}

	public double getData() {
		return data;
	}

	public void setData(double data) {
		this.data = data;
	}
}
