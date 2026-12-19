package patterns.linkedlist;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/copy-list-with-random-pointer/
 */
/**
 * https://leetcode.com/problems/copy-list-with-random-pointer/
 * Problem: Deep copy a linked list where each node also has a random pointer.
 *
 * Method: copyRandomList()
 * Brute Force (not implemented here):
 *  - Create the cloned list with only next pointers.
 *  - For each original node walk from head to find the index of its random target and walk the clone list to the same index.
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: quadratic lookups; interleaving gives O(n).
 * Approach 1: Interleave Clones In Place
 * Algorithm:
 *  - For each head, insert newNode after it: newNode.next = head.next, head.next = newNode.
 *  - Set head.next.random = head.random.next (or null) for every original node.
 *  - Split the lists: oldHead.next = oldHead.next.next and newHead.next = newHead.next.next.
 *  - Return the cloned head newTemp.
 * Time: O(n), Space: O(1)
 *
 * Method: copyRandomListExtraSpace()
 * Brute Force (not implemented here):
 *  - Same quadratic index lookup as above, without any map.
 * Time: O(n^2), Space: O(1) extra
 * Why not enough: a HashMap replaces the lookups with O(1) accesses.
 * Approach 2: HashMap
 * Algorithm:
 *  - First pass: put (cur, new Node(cur.data)) into map for every node.
 *  - Second pass: for each entry set newNode.next = map.get(key.next).
 *  - Set newNode.random = map.get(key.random).
 *  - Return map.get(head).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Null head returns null; random may be null or point to the node itself.
 *  - The interleaving method must restore the original list (done in the split loop); an interviewer may check that.
 *  - HashMap uses node identity: it relies on Node not overriding equals/hashCode.
 *  - A recursive DFS with a map also works but risks stack overflow on long lists.
 */
class CloneRandomPointerLinkedList {

    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Node dummy = new Node(-1);
        dummy.next = head;

        while (head != null) {
            Node newNode = new Node(head.data);
            newNode.next = head.next;
            head.next = newNode;
            head = newNode.next;
        }

        head = dummy.next;

        while (head != null && head.next != null) {
            head.next.random = head.random != null ? head.random.next : null;
            head = head.next.next;
        }

        Node oldHead = dummy.next;
        Node newHead = dummy.next.next;
        Node newTemp = newHead;

        while (oldHead != null) {
            oldHead.next = oldHead.next.next;
            newHead.next = newHead.next == null ? null : newHead.next.next;

            oldHead = oldHead.next;
            newHead = newHead.next;
        }

        return newTemp;
    }

    public Node copyRandomListExtraSpace(Node head) {
        if (head == null) {
            return null;
        }

        final Map<Node, Node> map = new HashMap<>();

        Node cur = head;
        while (cur != null) {
            map.put(cur, new Node(cur.data));
            cur = cur.next;
        }

        for (Map.Entry<Node, Node> entry : map.entrySet()) {
            final Node newNode = entry.getValue();
            newNode.next = map.get(entry.getKey().next);
            newNode.random = map.get(entry.getKey().random);
        }

        return map.get(head);
    }

    // Structure of linked list Node
    static class Node {
        int data;
        Node next, random;

        Node(int x) {
            data = x;
            next = random = null;
        }
    }
}
