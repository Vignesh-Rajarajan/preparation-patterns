package patterns.linkedlist.reorderpartition;

import patterns.linkedlist.ListNode;

//https://leetcode.com/problems/split-linked-list-in-parts/
/**
 * https://leetcode.com/problems/split-linked-list-in-parts/
 * Problem: Split the list into k consecutive parts whose sizes differ by at most one (earlier parts larger).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all nodes into an array list.
 *  - Compute the part sizes (len / k, with the first len % k parts one longer).
 *  - Use the array indices to find each part's first and last node and set last.next = null.
 * Time: O(n + k), Space: O(n)
 * Why not enough: uses an O(n) array; walking the list twice (count, then cut) needs O(1) extra.
 *
 * Approach 2: Length Count + Cut
 * Algorithm:
 *  - Compute len with size(root); minNoOfElements = len / k and extraRoomForElement = len % k.
 *  - For each part i, set partsOfRoot[i] = head.
 *  - Advance head minNoOfElements (+1 while extraRoomForElement > 0) nodes, tracking prev.
 *  - Cut the part with prev.next = null.
 * Time: O(n + k), Space: O(1) extra (O(k) for the result)
 *
 * Follow-ups / Watch out:
 *  - If k > length the trailing parts are null; if the list is empty all k parts are null.
 *  - Earlier parts must never be smaller than later ones and sizes differ by at most one.
 *  - The cut prev.next = null is what really separates the parts; forgetting it leaves one long list.
 *  - Return array size is k even when the list has fewer nodes.
 */
class SplitLinkedList {

    public ListNode[] splitListToParts(ListNode root, int k) {
        ListNode[] partsOfRoot = new ListNode[k];
        ListNode head = root;
        int len = size(root);
        int minNoOfElements = len / k;
        int extraRoomForElement = len % k;
        ListNode prev = null;
        for (int i = 0; i < k && head != null; i++, extraRoomForElement--) {
            partsOfRoot[i] = head;
            for (int j = 0; j < minNoOfElements + (extraRoomForElement > 0 ? 1 : 0); j++) {
                prev = head;
                head = head.next;
            }
            prev.next = null; // segregating the list
        }
        return partsOfRoot;

    }

    public int size(ListNode root) {
        int len = 0;
        while (root != null) {
            root = root.next;
            len++;
        }
        return len;
    }

    public static void main(String[] args) {
        ListNode root = new ListNode(1);
        root.next = new ListNode(2);
        root.next.next = new ListNode(3);
        root.next.next.next = new ListNode(4);
        root.next.next.next.next = new ListNode(5);
        root.next.next.next.next.next = new ListNode(6);
        root.next.next.next.next.next.next = new ListNode(7);
        root.next.next.next.next.next.next.next = new ListNode(8);
        root.next.next.next.next.next.next.next.next = new ListNode(9);
        root.next.next.next.next.next.next.next.next.next = new ListNode(10);
        new SplitLinkedList().splitListToParts(root, 3);
    }
}
