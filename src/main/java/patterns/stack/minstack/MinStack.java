package patterns.stack.minstack;

class Node {
    int min;
    int data;
    Node next;

    public Node(int data, int min) {
        this.data = data;
        this.min = min;
    }

    public Node(int data, int min, Node next) {
        this.data = data;
        this.min = min;
        this.next = next;
    }
}

/**
 * Problem: Design a stack supporting push, pop, top and retrieving the minimum in constant time.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a normal stack of values.
 *  - push and pop are normal.
 *  - getMin scans all elements and returns the smallest.
 * Time: O(1) push/pop/top, O(n) getMin, Space: O(n)
 * Why not enough: getMin in O(n) defeats the requirement of constant time.
 *
 * Approach 2: Linked List with Running Min
 * Algorithm:
 *  - Each Node stores data, the min so far and next.
 *  - push(x): new head with min = Math.min(x, head.min) (or x if empty), pointing to the old head.
 *  - pop(): head = head.next.
 *  - top() returns head.data, getMin() returns head.min.
 * Time: O(1) per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Operations on an empty stack must be defined.
 *  - Duplicates of the minimum are handled because each node stores its own running min.
 *  - O(1) extra space variant stores differences, but overflow must be considered.
 */
public class MinStack {

    Node head;

    public MinStack() {

    }

    public void push(int x) {
        if (head == null) {
            head = new Node(x, x);
        } else {
            head = new Node(x, Math.min(x, head.min), head);
        }
    }

    public void pop() {
        if (head == null) return;
        head = head.next;
    }

    public int top() {
        return head.data;
    }

    public int getMin() {
        return head.min;
    }
}
