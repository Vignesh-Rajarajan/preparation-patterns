package patterns.linkedlist;

/**
 * Problem: Remove duplicates from an unsorted linked list without extra buffer.
 *
 * Approach 1: Brute Force (Runner Technique)
 * Algorithm:
 *  - Iterate current over the list.
 *  - For each current, start runner = current.
 *  - While runner.next != null, remove runner.next if runner.next.val == current.val, else advance runner.
 *  - Move current = current.next.
 * Time: O(n^2), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - O(n) time with a HashSet of seen values, trading O(n) space for speed; the runner approach is the O(1) space answer.
 *  - Keep the first occurrence of each value; the runner only deletes later duplicates of current.
 *  - Empty list returns immediately; the head node is never deleted.
 *  - Sorted input needs only one pointer (see RemoveDuplicates.deleteDuplicatesFromSorted).
 */
class LinkedListRemoveDuplicate{
    /**
	 * Method to remove duplicates from Linked list
	 * when no additional buffer is allowed.
	 * 
	 * Time Complexity : O(n^2)
	 * Space Complexity : O(1)
	 * 
	 * @param head
	 */
	public static void removeDuplicatesWithoutBuffer(ListNode head) {
		/* If head is null, stop processing */
		if (head == null) {
			return;
		}
		/* We will need two pointers here i.e current and runner.
		 * When current is pointing to a node, move runner through
		 * rest of the list, checking for duplicates */
		ListNode current = head;
		while (current != null) {
			/* Have runner point to current node */
			ListNode runner = current;
			while (runner.next != null) {
				/* If it is duplicate, jump runner over the node */
				if (runner.next.val == current.val) {
					runner.next = runner.next.next;
				} else {
					runner = runner.next; 
				}
			}
			current = current.next;
		}
	}
}