package patterns.linkedlist;

/**
 * https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/discuss/150321/Easy-Understanding-Java-beat-95.7-with-Explanation
 */
/**
 * https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/discuss/150321/Easy-Understanding-Java-beat-95.7-with-Explanation
 * Problem: Flatten a multilevel doubly linked list (child pointers) into a single level.
 *
 * Method: flatten()
 * Brute Force (not implemented here):
 *  - Traverse the structure in pre-order (node, then child, then next) and collect nodes in a list.
 *  - Relink next/prev along the list and set every child to null.
 * Time: O(n), Space: O(n)
 * Why not enough: extra list; splicing child lists in place needs O(1) space.
 * Approach 1: Iterative (splice child lists)
 * Algorithm:
 *  - Walk p through the list; skip nodes with p.child == null.
 *  - Find the tail temp of p.child.
 *  - Link temp.next = p.next and p.next.prev = temp if p.next exists.
 *  - Set p.next = p.child, p.child.prev = p and p.child = null.
 * Time: O(n), Space: O(1)
 *
 * Method: flattenRecur()
 * Brute Force (not implemented here):
 *  - Same pre-order collection into a list, then relink.
 * Time: O(n), Space: O(n)
 * Why not enough: extra list and recursion; the iterative splice is O(1).
 * Approach 2: Recursion
 * Algorithm:
 *  - Find the first node root that has a child.
 *  - Flatten its child list: transformedList = flattenRecur(root.child).
 *  - Link root.next = transformedList and transformedList.prev = root.
 *  - Walk to the tail of transformedList, attach next, set root.child = null.
 * Time: O(n), Space: O(depth)
 *
 * Follow-ups / Watch out:
 *  - Fix prev pointers when splicing and null out every child, otherwise the result is not a valid doubly list.
 *  - Fixed: flattenRecur() used to process only the first node with a child at each level; it now also recurses on the remainder after the spliced part, so later nodes with children are flattened too.
 *  - Iterative with an explicit stack is the safe alternative to deep recursion (children nested thousands of levels).
 *  - Empty list and a list with no children should return the head unchanged.
 */
class FlattenMultiLevelLinkedList {

    public Node flatten(Node head) {
        if (head == null) {
            return head;
        }
        // Pointer
        Node p = head;
        while (p != null) {
            if (p.child == null) {
                p = p.next;
                continue;
            }
            /* CASE 2: got child, find the tail of the child and link it to p.next */
            Node temp = p.child;

            while (temp.next != null) {
                temp = temp.next;
            }
            // Connect tail with p.next, if it is not null
            temp.next = p.next;
            if (p.next != null) {
                p.next.prev = temp;
            }
            // Connect p with p.child, and remove p.child
            p.next = p.child;
            p.child.prev = p;
            p.child = null;
        }
        return head;
    }

    /**
     * tricky recursion
     *
     */
    public Node flattenRecur(Node head) {
        if (head == null) return head;

        Node root = head;
        while (root != null && root.child == null) {
            root = root.next;
        }
        if (root == null) return head;

        Node transformedList = flattenRecur(root.child);

        Node next = root.next;

        root.next = transformedList;
        transformedList.prev = root;

        while (transformedList.next != null) {
            transformedList = transformedList.next;
        }
        transformedList.next = next;

        if (next != null) next.prev = transformedList;
        root.child = null;

        // flatten any later nodes that also have children
        if (next != null) flattenRecur(next);

        return head;
    }

    static class Node {
        long data;
        Node next;
        Node prev;
        Node child;

        public Node(long id) {
            this.data = id;
        }
    }
}