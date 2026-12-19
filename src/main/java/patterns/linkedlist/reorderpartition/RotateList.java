package patterns.linkedlist.reorderpartition;

import patterns.linkedlist.ListNode;

// https://leetcode.com/problems/rotate-list/
/**
 * https://leetcode.com/problems/rotate-list/
 * Problem: Rotate the list by k places (right in rotateRight, left in rotateLeft).
 *
 * Method: rotateRight()
 * Brute Force (not implemented here):
 *  - Repeat k times: walk to the tail, detach it and put it in front of head.
 * Time: O(n * k), Space: O(1)
 * Why not enough: k can be much larger than n; the ring-and-cut approach is O(n).
 * Approach 1: Fast-Slow Pointers (Make Ring and Cut)
 * Algorithm:
 *  - Move fast to the tail while counting len; return null if len == 0.
 *  - Set k %= len and move slow len - k nodes from fake.
 *  - Connect the tail to the old head: fast.next = fake.next.
 *  - New head is slow.next; cut the ring with slow.next = null.
 * Time: O(n), Space: O(1)
 *
 * Method: rotateLeft()
 * Brute Force (not implemented here):
 *  - Repeat k times: move the head node to the tail.
 * Time: O(n * k), Space: O(1)
 * Why not enough: same as above, k mod length removes redundant rotations.
 * Approach 2: Circular List and Cut
 * Algorithm:
 *  - Walk temp to the tail while computing len; use k = k % len (return head if 0).
 *  - Link the tail to head: temp.next = head.
 *  - Move temp k - 1 steps from head.
 *  - newHead = temp.next; break the cycle with temp.next = null.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Always reduce k modulo the length; k % len == 0 returns the list unchanged.
 *  - Empty list (len 0) must not divide by zero; this code returns early.
 *  - Rotating left by k equals rotating right by len - k.
 *  - Break the temporary ring (set tail.next = null) or the list becomes a cycle.
 */
public class RotateList {
    public ListNode rotateRight(ListNode head, int k) {
        ListNode fake = new ListNode(-1), slow = fake, fast = fake;
        fake.next = head;

        int len = 0;
        while (fast.next != null) {   // fast REACH tail && Count len
            fast = fast.next;
            len++;
        }
        if (len == 0) return null;   // CHECK null

        k %= len;
        for (int i = 0; i < len - k; i++)  // slow REACH before the rotated point
            slow = slow.next;

        fast.next = fake.next;      // CONNECT
        fake.next = slow.next;
        slow.next = null;

        return fake.next;
    }

    public ListNode rotateLeft(ListNode head, int k) {
        // Handle edge cases
        if (head == null || k == 0) return head;
        // Calculate the length of the list
        ListNode temp = head;
        int len = 1;
        while (temp.next != null) {
            temp = temp.next;
            len++;
        }

        k = k % len;
        if (k == 0) return head;
        temp.next = head;

        // Find the new head and break point
        // For left rotation, we move k steps
        temp = head;
        for (int i = 0; i < k - 1; i++) {
            temp = temp.next;
        }
        // Set the new head
        ListNode newHead = temp.next;
        // Break the circular list
        temp.next = null;
        return newHead;
    }
}

