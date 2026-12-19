package patterns.linkedlist;

/**
 * tricky linked list sort
 *
 * Sort a linked list using insertion sort.
 * Algorithm of Insertion Sort:
 * Insertion sort iterates,
 * consuming one input element each repetition, and growing a sorted output list.
 * At each iteration, insertion sort removes one element from the input data, finds the location it belongs within the sorted list, and inserts it there.
 * It repeats until no input elements remain.
 */
/**
 * Problem: Sort a linked list using insertion sort.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all node values into an array.
 *  - Sort the array with a standard sort.
 *  - Write the sorted values back node by node (or build a new list).
 * Time: O(n log n), Space: O(n)
 * Why not enough: uses O(n) extra space and rewrites values; relinking nodes in place keeps O(1) space.
 *
 * Approach 2: Insertion Sort with Dummy Node
 * Algorithm:
 *  - Start a sorted list at dummy and iterate curr over the input.
 *  - For each curr, move prev while prev.next.val < curr.val to find the insert position.
 *  - Save next = curr.next, then link curr.next = prev.next and prev.next = curr.
 *  - Move curr = next; return dummy.next.
 * Time: O(n^2), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Insertion sort is O(n^2); the O(n log n) follow-up is merge sort on lists (see MergeSortLinkedList).
 *  - Optimisation: keep a tail pointer and skip the scan when curr.val >= tail.val, making nearly sorted input O(n).
 *  - The strict < in the inner loop keeps the sort stable.
 *  - Empty/single node returns immediately via the dummy node; main discards the returned head.
 */
public class InsertionSortList {
    public static ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode curr = head;

        while (curr != null) {
            // At each iteration, we insert an element into the resulting list.
            ListNode prev = dummy;

            // find the position to insert the current node
            while (prev.next != null && prev.next.val < curr.val) {
                prev = prev.next;
            }

            ListNode next = curr.next;

            // this means given me what ever you have in next so that i(curr) can keep as next items
            curr.next = prev.next;
            // i(curr) got your next items, let me(curr) attach as your next item.
            // this is the insertion part of the algo
            prev.next = curr;

            // moving on to the next iteration
            curr = next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode node = new ListNode(7);
        node.next = new ListNode(3);
        node.next.next = new ListNode(2);
        node.next.next.next = new ListNode(8);
        node.next.next.next.next = new ListNode(9);
        node.next.next.next.next.next = new ListNode(1);

        insertionSortList(node);
    }
}