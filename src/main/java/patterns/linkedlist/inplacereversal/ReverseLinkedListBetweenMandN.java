package patterns.linkedlist.inplacereversal;

import patterns.linkedlist.ListNode;


/**
 * Problem: Reverse the nodes of the list from position m to n.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy the node values into an array.
 *  - Reverse the sub-array from index m - 1 to n - 1.
 *  - Write the values back into the nodes in order.
 * Time: O(n), Space: O(n)
 * Why not enough: uses O(n) extra space and rewrites values; in-place relinking is O(1) space and one pass.
 *
 * Approach 2: Iterative In-Place Reversal
 * Algorithm:
 *  - Use fakeHead and move prev/curr until i reaches m - 1, then save node = prev.
 *  - Reverse nodes from i = m to n with tmp, curr.next = prev, prev = curr, curr = tmp.
 *  - Reconnect the tail of the reversed part: node.next.next = curr.
 *  - Reconnect the head: node.next = prev; return fakeHead.next.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Positions are 1-indexed; m == n is a no-op and m == 1 needs the dummy head (fakeHead here).
 *  - n larger than the length would cause a NullPointerException; clamp or validate.
 *  - Reconnect both ends: the node before m points to the new sublist head and the old m node points to the node after n.
 *  - A recursive version exists but uses O(n) stack.
 */
public class ReverseLinkedListBetweenMandN {

    public ListNode reverseBetween(ListNode head, int m, int n) {
        ListNode fakeHead = new ListNode(-1);
        fakeHead.next = head;
        ListNode prev = fakeHead;
        ListNode curr = fakeHead.next;
        int i = 1;
        while (i < m) { // i travels till m-1 to store prev
            prev = curr;
            curr = curr.next;
            i++;
        }
        ListNode node = prev;
        while (i <= n) { // normal reverse linkedlist
            ListNode tmp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = tmp;
            i++;
        }

        //   for 1->2->3->4->5->null, m = 2, n = 4,
        //   after the second while, we got 1<->2<-3<-4 5->null
      //    now cur = 5, pre = 4, node = 1,
     //    so node.next = 2, node.next.next = cur means 2->5
    //  node.next = pre means 1->4, then we get the result 1->4->3->2->5->null.

        node.next.next = curr;
        node.next = prev;
        return fakeHead.next;
    }
}
