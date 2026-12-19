package patterns.linkedlist;

/**
 * Problem: Basic singly linked list node used across linked list problems.
 *
 * Approach 1: Data Structure (no algorithm)
 * Algorithm:
 *  - Holds an int val and a next reference to the following ListNode.
 *  - The constructor ListNode(int x) sets val = x.
 *  - Used by the other solutions to build and traverse lists.
 * Time: O(1) per node, Space: O(1)
 */
public class ListNode {

    public ListNode next;
    public int val;

    public ListNode(int x) {
        val = x;
    }
}
