package patterns.twopointers.fixedseparation;

import patterns.linkedlist.ListNode;

// https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
// https://leetcode.com/problems/remove-nth-node-from-end-of-list/
/**
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * Problem: Remove nodes from a linked list: the n-th from the end, or the middle node.
 *
 * Method: removeNthFromEnd()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Traverse once to count the length L.
 *  - Traverse again to node L - n - 1 and unlink the next node.
 * Time: O(L), Space: O(1)
 * Why not enough: two passes; the fixed gap method does it in a single pass.
 * Approach 1: Fixed Gap Two Pointers
 * Algorithm:
 *  - Create a dummy newHead pointing to head and set fast = slow = newHead.
 *  - Move fast forward n + 1 steps to create a gap of n nodes.
 *  - Move fast and slow together until fast == null.
 *  - Unlink with slow.next = slow.next.next.
 *  - Return newHead.next.
 * Time: O(L), Space: O(1)
 *
 * Method: deleteMiddle()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Count nodes L in a first pass.
 *  - Walk to node L / 2 - 1 and unlink the next node.
 * Time: O(L), Space: O(1)
 * Why not enough: two passes versus one pass with fast and slow pointers.
 * Approach 2: Fast-Slow Pointers
 * Algorithm:
 *  - Return null if head is null or has a single node.
 *  - Start slow = fast = head and prev = null.
 *  - While fast != null && fast.next != null, set prev = slow, slow = slow.next, fast = fast.next.next.
 *  - Unlink the middle with prev.next = slow.next.
 *  - Return head.
 * Time: O(L), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The dummy node handles removing the head without special code.
 *  - Validate n: n greater than the length is invalid.
 *  - For deleteMiddle, a single-node list becomes empty (null).
 *  - Even length: the middle is index floor(L / 2) (second middle).
 */
public class RemoveNthNode {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        //start is a just a dummy node ,appended to the front of LL just to make the deletion process uniform ,
        // otherwise you may have to handle the case where n=length_of(linked_list) separately
        ListNode newHead = new ListNode(0);
        newHead.next = head;
        ListNode fast = newHead;
        ListNode slow = newHead;

        for (int i = 1; i <= n + 1; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return newHead.next;
    }

    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null; // Handle edge cases of empty list or single node
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = slow.next;
        return head;
    }
}
