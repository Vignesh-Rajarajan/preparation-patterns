package patterns.linkedlist.inplacereversal;

import patterns.linkedlist.ListNode;

/**
 * Problem: Reverse a linked list (singly in reverseList / reverseList1, doubly in reverseDLL).
 *
 * Method: reverseList()
 * Brute Force (not implemented here):
 *  - Push every node on a stack.
 *  - Pop the nodes and relink them in popped order (last next = null).
 * Time: O(n), Space: O(n)
 * Why not enough: extra stack; the pointer reversal is O(1) space.
 * Approach 1: Recursion
 * Algorithm:
 *  - Base case: head == null or head.next == null returns head.
 *  - temp = reverseList(head.next) returns the new head.
 *  - Point the next node back: head.next.next = head.
 *  - Set head.next = null and return temp.
 * Time: O(n), Space: O(n)
 *
 * Method: reverseList1()
 * Brute Force (not implemented here):
 *  - Copy the values into an array and write them back in reverse order.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array and rewrites values.
 * Approach 2: Iterative Pointer Reversal
 * Algorithm:
 *  - Keep root = head and prev = null.
 *  - Store temp = root.next, then set root.next = prev.
 *  - Move prev = root and root = temp.
 *  - Return prev when root becomes null.
 * Time: O(n), Space: O(1)
 *
 * Method: reverseDLL()
 * Brute Force (not implemented here):
 *  - Copy the nodes into an array and rebuild next/prev in reverse index order.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array; swapping next/prev in place is O(1).
 * Approach 3: Iterative Swap of next/prev (Doubly Linked List)
 * Algorithm:
 *  - Store next = root.next.
 *  - Set root.next = prev and root.prev = next.
 *  - Move prev = root and root = next.
 *  - Return prev as the new head.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Recursive reverseList() needs O(n) stack and can overflow on very long lists; the iterative one is O(1).
 *  - Empty and single-node lists return the head unchanged; set the old head's next to null to avoid a cycle.
 *  - For the doubly list the new head's prev must be null and the old head's next must be null (the loop handles both).
 *  - Variants: reverse a sub-range (see ReverseLinkedListBetweenMandN) or in groups of k.
 */
public class ReverseLinkedList {

    public static void main(String[] args) {
        ListNode node = new ListNode(1);
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);
        new ReverseLinkedList().reverseList(node);
    }

    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        // for 1 -> 2 -> 3 -> 4 -> null
        // reverseList(4): The function returns 4
        // 3.next.next = 3 (i.e., 4.next = 3) and 3.next = null.
        // We return the new head, which is 4.
        // reverseList(3): The function returns 4.
        //We update the pointers: 2.next.next = 2 (i.e., 3.next = 2) and 2.next = null.
        //We return the new head, which is 4
        ListNode temp = reverseList(head.next);
        head.next.next = head;
        head.next = null;
        return temp;

    }

    public ListNode reverseList1(ListNode head) {
        if (head == null) return null;
        ListNode root = head;
        ListNode prev = null;
        while (root != null) {
            ListNode temp = root.next;
            root.next = prev;
            prev = root;
            root = temp;
        }
        return prev;

    }

    public DLLNode reverseDLL(DLLNode head) {
        DLLNode root = head;
        DLLNode prev = null;

        while (root != null) {
            DLLNode next = root.next; // We store the next node in next
            root.next = prev; // We update the next and prev pointers of the current node to reverse the links
            root.prev = next;
            prev = root;
            root = next;
        }

        return prev;
    }
}

class DLLNode {
    int val;
    DLLNode prev;
    DLLNode next;

    public DLLNode(int key, int val) {
        this.val = val;
    }
}
