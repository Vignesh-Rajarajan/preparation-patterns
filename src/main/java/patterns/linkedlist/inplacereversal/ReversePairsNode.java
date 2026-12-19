package patterns.linkedlist.inplacereversal;

import patterns.linkedlist.Node;

import patterns.linkedlist.ListNode;

/**
 * Problem: Swap every two adjacent nodes of the list.
 *
 * Method: reversePairs()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, swap each adjacent pair and write the values back.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array and rewrites values; relinking uses O(1) space.
 * Approach 1: Iterative with Dummy Node
 * Algorithm:
 *  - Create dummy -> head and set current = dummy.
 *  - While current.next and current.next.next exist, take first, second and third = second.next.
 *  - Rewire: current.next = second, first.next = third, second.next = first.
 *  - Move current = first; return dummy.next.
 * Time: O(n), Space: O(1)
 *
 * Method: reversePairsRec()
 * Brute Force (not implemented here):
 *  - Same value-copy-and-swap approach.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array; the recursion adds O(n) stack.
 * Approach 2: Recursion
 * Algorithm:
 *  - Base case: head == null or head.next == null returns head.
 *  - Keep next = head.next and temp = head.next.next.
 *  - Point next.next = head and set head = next.
 *  - Attach the rest: head.next.next = reversePairsRec(temp); return head.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Swap nodes, not values (the usual constraint); a dummy head simplifies the first pair.
 *  - Odd length leaves the last node in place; empty and single-node lists return as is.
 *  - Recursion depth n/2: use the iterative method for long lists.
 *  - Generalises to reversing in groups of k (see ReverseKBlockNode).
 */
public class ReversePairsNode {
    public ListNode reversePairs(ListNode head) {
        if (head == null) return head;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode current = dummy;


        // dummy->1->2->3->4->null
        //explanation for one loop rest are same.
        while (current.next != null && current.next.next != null) {
            // current points to dummy in the beginning.
            // first -> 1
            ListNode first = current.next;
            //second -> 2
            ListNode second = current.next.next;
            // temp-> 3
            ListNode third = second.next;

            // dummy->2
            current.next = second;

            //1->3
            first.next = third;
            //2->1
            second.next = first;
            // curr=1
            current = first;
            // now  dummy->2->1->3->4
        }

        return dummy.next;
    }
    // 1->2->3->4->5->null
    public Node reversePairsRec(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node next = head.next; // next= 2
        Node temp = head.next.next; // temp= 3

        next.next = head; // 2->1
        head = next;// head=2->1

        head.next.next = reversePairsRec(temp); // the rest will be taken care by recursion
        return head;
    }

}
