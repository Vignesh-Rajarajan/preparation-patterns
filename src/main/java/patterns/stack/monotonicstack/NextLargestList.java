package patterns.stack.monotonicstack;

import patterns.linkedlist.ListNode;

import java.util.Stack;

/**
 * https://leetcode.com/problems/next-greater-node-in-linked-list/
 */
/**
 * https://leetcode.com/problems/next-greater-node-in-linked-list/
 *
 * Problem: For each node of a linked list, find the value of the next strictly greater node (0 if none).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy the list values into an array.
 *  - For each i scan j from i + 1 to the end.
 *  - The first value strictly greater than arr[i] is its answer, else 0.
 *  - Return the result array.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Quadratic; a monotonic stack gives O(n).
 *
 * Approach 2: Monotonic Stack (reverse list)
 * Algorithm:
 *  - Get the list size and reverse the list so we can walk from the tail.
 *  - Push the first (last original) value and set result[size - 1] = 0.
 *  - For each following node pop while stack.peek() <= head.val.
 *  - result[i] = stack empty ? 0 : stack.peek(); push head.val and decrement i.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Reversing the list mutates the input; copying to an array avoids that.
 *  - Equal values are not greater, so pop on <=.
 *  - Empty list returns an empty array.
 *  - A forward pass with a stack of indices avoids reversing.
 */
class NextLargestList {

    public int[] nextLargerNodes(ListNode head) {

        if (head == null) {
            return new int[0];
        }
        int size = getSize(head);
        int[] result = new int[size];
        head = reverse(head);
        Stack<Integer> stack = new Stack<>();
        stack.push(head.val);
        head = head.next;
        int i = size - 2;
        result[size - 1] = 0;
        while (head != null) {

            while (!stack.isEmpty() && stack.peek() <= head.val) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? 0 : stack.peek();
            stack.push(head.val);
            head = head.next;
            i--;
        }

        return result;
    }

    public int getSize(ListNode head) {
        int size = 0;
        ListNode root = head;
        while (root != null) {
            root = root.next;
            size++;
        }
        return size;
    }

    public ListNode reverse(ListNode head) {
        ListNode root = head;
        ListNode prev = null;
        while (root != null) {
            ListNode next = root.next;
            root.next = prev;
            prev = root;
            root = next;
        }
        return prev;
    }
}