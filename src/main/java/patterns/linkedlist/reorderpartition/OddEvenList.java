package patterns.linkedlist.reorderpartition;

import patterns.linkedlist.ListNode;

// https://leetcode.com/problems/odd-even-linked-list/
/**
 * https://leetcode.com/problems/odd-even-linked-list/
 * Problem: Group all nodes at odd positions followed by nodes at even positions, in place.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Walk the list and collect the odd-position nodes' values in one list and the even-position values in another.
 *  - Concatenate the odd values followed by the even values.
 *  - Write them back into the nodes in order.
 * Time: O(n), Space: O(n)
 * Why not enough: uses extra space and rewrites values; relinking two chains is O(1) space.
 *
 * Approach 2: Two Pointers (odd / even chains)
 * Algorithm:
 *  - Set odd = head, even = head.next and remember evenHead = head.next.
 *  - While even != null && even.next != null, link odd.next = even.next and advance odd.
 *  - Link even.next = odd.next and advance even.
 *  - Finally attach the even chain: odd.next = evenHead.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Odd/even refers to node positions (1-indexed), not node values.
 *  - Preserve the relative order inside both groups; empty, one and two node lists return unchanged.
 *  - Stop with even != null && even.next != null so the last odd node attaches evenHead correctly.
 *  - Target is O(n) time, O(1) space.
 */
public class OddEvenList {

    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode odd = head;
        ListNode evenHead = head.next;
        ListNode even = head.next;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
