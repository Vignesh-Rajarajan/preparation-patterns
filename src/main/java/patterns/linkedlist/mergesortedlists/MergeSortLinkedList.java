package patterns.linkedlist.mergesortedlists;

import patterns.linkedlist.ListNode;

/**
 * tricky linked list
 * revise
 * https://www.geeksforgeeks.org/merge-sort-for-linked-list/
 */
/**
 * https://www.geeksforgeeks.org/merge-sort-for-linked-list/
 * Problem: Sort a linked list.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all node values into an array.
 *  - Sort the array with a standard sort.
 *  - Write the values back into the nodes in order.
 * Time: O(n log n), Space: O(n)
 * Why not enough: extra O(n) space; list merge sort needs only O(log n) stack (or O(1) bottom-up).
 *
 * Approach 2: Merge Sort (Fast-Slow Pointers + Merge)
 * Algorithm:
 *  - Base case: head == null or head.next == null returns head.
 *  - Move slow one step and fast two steps (tracking prev) to find the middle.
 *  - Cut the list with prev.next = null and recursively sort both halves: l1 = sortList(head), l2 = sortList(slow).
 *  - merge(l1, l2) links the smaller val through temp using a dummy node.
 * Time: O(n log n), Space: O(log n) recursion
 *
 * Follow-ups / Watch out:
 *  - Bottom-up merge sort gives O(1) extra space with no recursion.
 *  - Fixed: the merge used to take l2 when values were equal (strict <), which was not stable; it now uses <= so equal elements keep their original order.
 *  - Single node/empty returns early; the cut prev.next = null relies on at least two nodes.
 *  - Quicksort on lists degrades to O(n^2) on sorted input; merge sort is the right fit for lists.
 */
public class MergeSortLinkedList {

    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // step 1. cut the list to two halves
        ListNode prev = null;
        ListNode slow = head;
        ListNode fast = head;
        // find the mid node
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        // step 2. sort each half
        ListNode l1 = sortList(head);
        ListNode l2 = sortList(slow);
        // step 3. merge l1 and l2
        return merge(l1, l2);
    }

    static ListNode merge(ListNode l1, ListNode l2) {
        ListNode node = new ListNode(0);
        ListNode temp = node;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }
        if (l1 != null) {
            temp.next = l1;
        }
        if (l2 != null) {
            temp.next = l2;
        }
        return node.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(5);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next.next.next.next = new ListNode(4);
        ListNode listNode = sortList(head);
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
    }
}

