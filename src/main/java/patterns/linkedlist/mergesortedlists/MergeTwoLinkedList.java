package patterns.linkedlist.mergesortedlists;

import patterns.linkedlist.ListNode;

/**
 * https://www.geeksforgeeks.org/merge-two-sorted-linked-lists/
 */
/**
 * https://www.geeksforgeeks.org/merge-two-sorted-linked-lists/
 * Problem: Merge two sorted linked lists into one sorted list.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Collect the values of both lists into an array.
 *  - Sort the array.
 *  - Build a new list from the sorted values.
 * Time: O((m + n) log(m + n)), Space: O(m + n)
 * Why not enough: ignores that both lists are sorted and allocates new nodes; the two-pointer merge is O(m + n) in place.
 *
 * Approach 2: Two Pointers with Dummy Node
 * Algorithm:
 *  - If l1 or l2 is null, return the other list.
 *  - Create dummy and curr = dummy.
 *  - While both lists are non-null, link curr.next to the smaller of l1 / l2 (l1.val <= l2.val) and advance it.
 *  - Attach the remaining list: curr.next = l1 == null ? l2 : l1; return dummy.next.
 * Time: O(m + n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Merging relinks existing nodes (no new nodes besides the dummy); the <= keeps it stable (l1 first on ties).
 *  - One or both lists may be null: return the other.
 *  - Recursive merge is shorter but uses O(m + n) stack.
 *  - For k lists use a min-heap or divide and conquer (see MergeKSortedLists).
 */
public class MergeTwoLinkedList {

    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = l1 == null ? l2 : l1;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);
        l1.next.next.next = new ListNode(4);

        ListNode l2 = new ListNode(1);
        //        l2.next = new ListNode(7);

        ListNode head = mergeTwoLists(l1, l2);

        while (head != null) {
            System.out.println(head.val);
            head = head.next;
        }
    }
}
