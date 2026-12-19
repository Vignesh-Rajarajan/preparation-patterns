package patterns.twopointers.converging;

import patterns.linkedlist.Node;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/**
 * Problem: Work on a sorted doubly linked list: find all pairs with a given sum and remove duplicate nodes.
 *
 * Method: findPairsWithGivenSum()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - For every node p1, traverse the rest of the list with p2.
 *  - Check whether p1.data + p2.data == target.
 *  - Add matching pairs to the result.
 * Time: O(n^2), Space: O(1)
 * Why not enough: the list is sorted, so converging pointers are O(n); a hash set also gives O(n) with extra space.
 * Approach 1: Converging Two Pointers on DLL
 * Algorithm:
 *  - Set ptr1 = head and move ptr2 to the tail.
 *  - While ptr1 != ptr2 && ptr2.next != ptr1, compute sum = ptr1.data + ptr2.data.
 *  - If sum == target, add the pair to result, then ptr1 = ptr1.next and ptr2 = ptr2.prev.
 *  - If sum < target do ptr1 = ptr1.next; otherwise do ptr2 = ptr2.prev.
 * Time: O(n), Space: O(1)
 *
 * Method: removeDuplicates()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - For every node, scan the following nodes and unlink those with equal data.
 * Time: O(n^2), Space: O(1)
 * Why not enough: the list is sorted, so duplicates are adjacent and one pass suffices without a hash set.
 * Approach 2: Hash Set
 * Algorithm:
 *  - Traverse the list with curr from head, keeping a HashSet<Integer>.
 *  - If hashSet contains curr.data, relink curr.prev.next and curr.next.prev to skip curr.
 *  - Otherwise add curr.data to hashSet.
 *  - Move curr = curr.next and return head.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Stop condition ptr2.next == ptr1 handles even-length crossing; ptr1 == ptr2 handles the same node.
 *  - On a sorted list, removeDuplicates can compare with the previous node and use O(1) space instead of a HashSet.
 *  - Duplicate values can produce repeated pairs - clarify whether to report each pair once.
 *  - Removal must update head if the first node is removed.
 */
public class DLLFindSumPairs {
    public static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(int target, Node head) {
        Node ptr1 = head;
        Node ptr2 = head;

        while (ptr2.next != null) {
            ptr2 = ptr2.next;
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();


        //ptr1 != ptr2: Prevents continuing when pointers meet or cross
        //ptr2.next != ptr1: Handles cases where pointers are adjacent
        // 1 <-> 2 <-> 3 <-> 4 <-> 5 <-> 6
        // If target is 7
        //ptr1 at 2 (value 2)
        //ptr2 at 5 (value 5)
        //Sum = 7, but algorithm shouldn't stop here
        // ptr1 at 3 (value 3)
        // ptr2 at 4 (value 4)
        //Sum = 7, but algorithm needs to stop here
        // so ptr2.next != ptr1 stops the algorithm
        while (ptr1 != ptr2 && ptr2.next != ptr1) {
            int sum = ptr1.data + ptr2.data;

            if (sum == target) {
                result.add(new ArrayList<>(Arrays.asList(ptr1.data, ptr2.data)));
                ptr1 = ptr1.next;
                ptr2 = ptr2.prev;
            } else if (sum < target) {
                ptr1 = ptr1.next;
            } else {
                ptr2 = ptr2.prev;
            }

        }

        return result;

    }

    public Node removeDuplicates(Node head) {
        HashSet<Integer> hashSet = new HashSet<>();
        Node curr = head;

        while (curr != null) {
            if (hashSet.contains(curr.data)) {
                if (curr.prev != null)
                    curr.prev.next = curr.next;

                if (curr.next != null)
                    curr.next.prev = curr.prev;
                curr = curr.next;
            } else {
                hashSet.add(curr.data);
                curr = curr.next;
            }
        }
        return head;

    }
}
