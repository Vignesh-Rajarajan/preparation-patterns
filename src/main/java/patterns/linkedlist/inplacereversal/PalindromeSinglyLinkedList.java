package patterns.linkedlist.inplacereversal;

import patterns.linkedlist.ListNode;


/**
 * Problem: Check whether a singly linked list is a palindrome.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Copy all node values into an array or list.
 *  - Use two indices from both ends and compare while moving inwards.
 *  - Return false on the first mismatch, otherwise true.
 * Time: O(n), Space: O(n)
 * Why not enough: needs O(n) extra space; reversing the second half in place gives O(1).
 *
 * Approach 2: Fast-Slow Pointers + Reverse Second Half
 * Algorithm:
 *  - Move s one step and f two steps (tracking prev) until f reaches the end to find the middle.
 *  - Cut the first half with prev.next = null.
 *  - Reverse the second half starting at s using reverseList(s).
 *  - Walk temp (first half) and s (reversed half) together, returning false on a val mismatch.
 *  - Return true if all values match.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - The in-place version mutates the list (cuts at the middle and reverses the second half); restore it afterwards if callers need the original.
 *  - For odd length the middle node lands in the second half, so the comparison loop must stop when the first half ends.
 *  - Empty and single-node lists are palindromes.
 *  - A recursive check with a front pointer is O(n) space but leaves the list intact.
 */
public class PalindromeSinglyLinkedList {

    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode curr = head;
        ListNode prev = null;
        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode s = head;
        ListNode f = head;
        ListNode prev = null;
        while (f != null && f.next != null) {
            prev = s;
            s = s.next;
            f = f.next.next;
        }
        prev.next = null;
        s = reverseList(s);
        ListNode temp = head;
        while (temp != null && s != null) {
            if (temp.val != s.val) return false;
            temp = temp.next;
            s = s.next;
        }
        return true;
    }

}
