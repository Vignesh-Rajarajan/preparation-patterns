package patterns.linkedlist;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list
 */
/**
 * https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list
 * Problem: Remove duplicates from a linked list (sorted, sorted keeping only unique values, and unsorted).
 *
 * Method: deleteDuplicatesFromSorted()
 * Brute Force (not implemented here):
 *  - For each node scan all later nodes and delete those with an equal value.
 * Time: O(n^2), Space: O(1)
 * Why not enough: ignores sortedness, in a sorted list duplicates are adjacent.
 * Approach 1: Single Pointer Skip
 * Algorithm:
 *  - Walk list through the sorted list.
 *  - If list.val == list.next.val, skip it: list.next = list.next.next.
 *  - Otherwise advance list = list.next.
 * Time: O(n), Space: O(1)
 *
 * Method: deleteDuplicatesFromSortedII()
 * Brute Force (not implemented here):
 *  - Count frequencies in a map.
 *  - Rebuild the list keeping only nodes whose value occurs exactly once.
 * Time: O(n), Space: O(n)
 * Why not enough: extra map; the sentinel + predecessor technique is O(1) space.
 * Approach 2: Sentinel + Predecessor
 * Algorithm:
 *  - Add sentinel before head and keep pred just before the duplicates sublist.
 *  - If head.val == head.next.val, move head to the end of the duplicate run.
 *  - Skip the whole run: pred.next = head.next.
 *  - Otherwise advance pred = pred.next, then head = head.next.
 * Time: O(n), Space: O(1)
 *
 * Method: deleteDuplicatesUnsorted()
 * Brute Force (not implemented here):
 *  - For each node scan the whole list counting its value occurrences.
 *  - Keep nodes whose count is 1.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; a frequency map makes it O(n).
 * Approach 3: HashMap Frequency Count
 * Algorithm:
 *  - Count each curr.val in map.
 *  - Walk head again and append nodes with map.get(head.val) == 1 to curr (dummy list).
 *  - Set curr.next = null and return dummy.next.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Use a sentinel/dummy node because the head itself may be removed (Remove Duplicates II).
 *  - deleteDuplicatesUnsorted() removes every value that appears more than once; a 'keep one copy' variant uses a seen-set instead.
 *  - O(1) space on an unsorted list needs sorting first (O(n log n)) or the quadratic scan.
 *  - Compare object values with equals if the payload is not an int; end the rebuilt list with next = null.
 */
public class RemoveDuplicates {

    public ListNode deleteDuplicatesFromSorted(ListNode head) {
        ListNode list = head;

        while(list != null) {
            if (list.next == null) {
                break;
            }
            if (list.val == list.next.val) {
                list.next = list.next.next;
            } else {
                list = list.next;
            }
        }

        return head;
    }

    public ListNode deleteDuplicatesFromSortedII(ListNode head) {
        // sentinel
        ListNode sentinel = new ListNode(0);
        sentinel.next = head;
        // predecessor = the last node before the sublist of duplicates
        // this will be always one node behind
        ListNode pred = sentinel;

        while (head != null) {
            // if it's a beginning of duplicates sublist
            // skip all duplicates
            if (head.next != null && head.val == head.next.val) {
                // move till the end of duplicates sublist
                while (head.next != null && head.val == head.next.val) {
                    head = head.next;
                }
                // skip all duplicates
                pred.next = head.next;
                // otherwise, move predecessor
            } else {
                pred = pred.next;
            }

            // move forward
            head = head.next;
        }
        return sentinel.next;
    }

    public ListNode deleteDuplicatesUnsorted(ListNode head) {
        // Key: val  Value: its frequency
        Map<Integer, Integer> map = new HashMap<>();
        ListNode curr = head;
        while (curr != null) {
            map.put(curr.val, map.getOrDefault(curr.val, 0) + 1);
            curr = curr.next;
        }

        ListNode dummy = new ListNode(0);
        curr = dummy;
        while (head != null) {
            if (map.get(head.val) == 1) {
                curr.next = head;
                curr = curr.next;
            }

            head = head.next;
        }

        curr.next = null;
        return dummy.next;
    }
}
