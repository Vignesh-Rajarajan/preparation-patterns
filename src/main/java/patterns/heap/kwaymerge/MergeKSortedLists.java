package patterns.heap.kwaymerge;

import patterns.linkedlist.ListNode;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem: Merge k sorted linked lists into one sorted list.
 *
 * Method: mergeKLists()
 * Brute Force (not implemented here):
 *  - Collect all node values from every list into one array and sort it.
 *  - Build a brand new sorted list from the sorted values.
 * Time: O(N log N), Space: O(N)
 * Why not enough: ignores that every list is already sorted.
 * Approach 1: Min-Heap
 * Algorithm:
 *  - Offer the head of every non-null list into queue ordered by val.
 *  - Poll temp and link it: head.next = temp (head starts at dummy).
 *  - If temp.next != null, offer temp.next.
 *  - Move head = head.next; return dummy.next.
 * Time: O(N log k), Space: O(k)
 *
 * Method: mergeKListsEfficient()
 * Brute Force (not implemented here):
 *  - Merge the lists one after another: result = merge(result, lists[i]).
 *  - Each merge walks the growing result again.
 * Time: O(k * N), Space: O(1)
 * Why not enough: the accumulated list is re-scanned k times; pairing halves it to log k levels.
 * Approach 2: Divide and Conquer
 * Algorithm:
 *  - merge(lists, start, end) splits at mid = (start + end) / 2.
 *  - Recursively merge the left and right halves.
 *  - Combine the two results with mergeTwo(left, right), which walks node1/node2 and links the smaller val.
 * Time: O(N log k), Space: O(log k)
 *
 * Follow-ups / Watch out:
 *  - Both fast approaches are O(N log k); the heap needs O(k) extra space, divide and conquer only O(log k) recursion.
 *  - Handle an empty array of lists and null entries (a list may itself be null).
 *  - Nodes are relinked in place (no new nodes except dummies); mergeTwo takes node2 on ties so equal values are not stable across lists.
 *  - Streaming/unknown k: the heap approach adapts; recursion on huge lists is safe here because depth is log k, not N.
 */
public class MergeKSortedLists {

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) return null;
        PriorityQueue<ListNode> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));

        for (ListNode list : lists) {
            if (list != null) queue.offer(list);
        }

        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;

        while (!queue.isEmpty()) {
            ListNode temp = queue.poll();
            head.next = temp;
            if (temp.next != null) queue.offer(temp.next);
            head = head.next;
        }

        return dummy.next;
    }

    public ListNode mergeKListsEfficient(ListNode[] lists) {
        return merge(lists, 0, lists.length - 1);
    }

    public ListNode merge(ListNode[] lists, int start, int end) {
        if (start == end) return lists[start];
        if (start > end) return null;
        int mid = (start + end) / 2;
        ListNode left = merge(lists, start, mid);
        ListNode right = merge(lists, mid + 1, end);
        return mergeTwo(left, right);
    }

    public ListNode mergeTwo(ListNode node1, ListNode node2) {
        if (node1 == null) return node2;
        if (node2 == null) return node1;

        ListNode head = new ListNode(0), tail = head;
        while (node1 != null && node2 != null) {
            if (node1.val < node2.val) {
                tail.next = node1;
                node1 = node1.next;
            } else {
                tail.next = node2;
                node2 = node2.next;
            }
            tail = tail.next;
        }

        if (node1 != null) {
            tail.next = node1;
        }
        if (node2 != null) {
            tail.next = node2;
        }
        return head.next;
    }
}
