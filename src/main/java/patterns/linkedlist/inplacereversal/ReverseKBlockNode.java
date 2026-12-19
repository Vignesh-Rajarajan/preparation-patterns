package patterns.linkedlist.inplacereversal;

import patterns.linkedlist.ListNode;

/**
 * https://leetcode.com/problems/reverse-nodes-in-k-group/
 * <p>
 * tricky
 */
/**
 * https://leetcode.com/problems/reverse-nodes-in-k-group/
 * Problem: Reverse the nodes of the list k at a time; leftover nodes (< k) stay as is.
 *
 * Method: reverseKNodes()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, reverse every full block of k inside the array and write values back.
 * Time: O(n), Space: O(n)
 * Why not enough: extra space and rewrites values instead of relinking nodes.
 * Approach 1: Recursion
 * Algorithm:
 *  - Advance root k nodes with count; if root becomes null before k nodes, return head.
 *  - Recursively solve the rest: prev = reverseKNodes(root, k).
 *  - Reverse the current k nodes: next = head.next, head.next = prev, prev = head, head = next.
 *  - Return prev as the new head of this block.
 * Time: O(n), Space: O(n/k) recursion
 *
 * Method: reverseKGroup()
 * Brute Force (not implemented here):
 *  - Same copy / reverse each block / write back approach.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array; in-place pointer reversal is O(1).
 * Approach 2: Iterative In-Place Reversal
 * Algorithm:
 *  - Use dummy and pointer (node before the current group).
 *  - Check that k nodes exist from pointer; otherwise break.
 *  - Reverse k nodes using prev, curr, next.
 *  - Reconnect: tail = pointer.next, tail.next = curr, pointer.next = prev, then pointer = tail.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - A trailing group shorter than k must stay as is; the recursive version checks k nodes exist before reversing.
 *  - k == 1 or k >= length: unchanged or a single full reversal; k <= 0 should be rejected.
 *  - Interviewers often forbid changing node values: relink nodes only.
 *  - Recursion costs O(n/k) stack; the iterative version with a dummy head keeps O(1) space.
 */
public class ReverseKBlockNode {

    static ListNode head;
    static int k = 3;

    public static void main(String[] args) {
        head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);
        head.next.next.next.next.next.next = new ListNode(7);
        head.next.next.next.next.next.next.next = new ListNode(8);
        head.next.next.next.next.next.next.next.next = new ListNode(9);
        head.next.next.next.next.next.next.next.next.next = new ListNode(10);

        reverseKNodes(head, 2);
        print(head);
    }


    private static void print(ListNode current) {
        ListNode node = current;
        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }

    public static ListNode reverseKNodes(ListNode head, int k) {
        if (head == null) return null;
        ListNode root = head;
        int count = 0;
        //1. test weather we have more then k node left, if less then k node left we just return head
        while (count < k) { // && root!=null add this condition to reverse remaining elements
            //base case: head listnode contains less than k nodes,
            // in this case, return the original listnode(aka head)
            if (root == null) return head;
            root = root.next;
            count++;
        }
        // 2.reverse k node at current level
        ListNode prev = reverseKNodes(root, k); //prev node point to the answer of sub-problem
        while (count > 0) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
            count--;

        }

        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode pointer = dummy;
        while (pointer != null) {
            ListNode node = pointer;
            // first check whether there are k nodes to reverse
            for (int i = 0; i < k && node != null; i++) {
                node = node.next;
            }
            if (node == null) break;

            // now we know that we have k nodes, we will start from the first node
            ListNode prev = null, curr = pointer.next, next = null;
            //step1: 0 (pointer) -> 1      2 -> 3 -> 4 -> 5 -> 6 -> 7
            //step2: 0 (pointer) -> 1 <- 2      3 -> 4 -> 5 -> 6 -> 7
            //step3: 0 (pointer) -> 1 <- 2 <- 3      4 -> 5 -> 6 -> 7
            // link from 3 to 4 will be cut (as shown in step3).
            for (int i = 0; i < k; i++) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            // You will figure out that at step3, the 3 is the prev node, 4 is the curr node.
            //	step3: 0 (pointer) -> 1 <- 2 <- 3 (prev)    4 (curr) -> 5 -> 6 -> 7
            //	after first line:   0 (pointer) -> 1 (tail) <- 2 <- 3 (prev)    4 (curr) -> 5 -> 6 -> 7
            //	after second line:  0 (pointer) -> 1 (tail) <- 2 <- 3 (prev)    4 (curr) -> 5 -> 6 -> 7
            //								       |____________________________↑
            //	after third line:
            //								|-----------------------↓
            //						0 (pointer)    1 (tail) <- 2 <- 3 (prev)    4 (curr) -> 5 -> 6 -> 7
            //									   |____________________________↑
            //
            //	after forth line:	0 -> 3 -> 2 -> 1 (pointer) -> 4 -> 5 -> 6 -> 7
            ListNode tail = pointer.next;
            tail.next = curr;
            pointer.next = prev;
            pointer = tail;
        }
        return dummy.next;
    }

}
