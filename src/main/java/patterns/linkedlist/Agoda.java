package patterns.linkedlist;

import java.util.Deque;
import java.util.LinkedList;

/**
 * Problem: Collection of linked list / array interview snippets.
 *
 * Method: slidingWindow()
 * Brute Force (not implemented here):
 *  - For every window start scan its k elements to find the maximum.
 * Time: O(n * k), Space: O(1)
 * Why not enough: re-scans each window; the monotonic deque is O(n).
 * Approach 1: Monotonic Deque
 * Algorithm:
 *  - Keep indices in deque with decreasing arr values (remove last while arr[deque.peekLast()] < arr[index]).
 *  - Fill the first k indices, then for each next index print arr[deque.peekFirst()] as the window max.
 *  - Remove the front index when index - k >= deque.peekFirst().
 *  - Add the new index to the back of deque.
 * Time: O(n), Space: O(k)
 *
 * Method: reverseKNode()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, reverse each group of 3 inside the array and write the values back.
 * Time: O(n), Space: O(n)
 * Why not enough: uses extra space and rewrites values instead of relinking nodes.
 * Approach 2: Recursion (Reverse in Groups of 3)
 * Algorithm:
 *  - Reverse up to 3 nodes from node using prev, curr, next.
 *  - Link the previous group (link.next = prev) or set head = prev for the first group.
 *  - If curr != null, recurse with reverseKNode(curr, node).
 *  - Print the final list.
 * Time: O(n), Space: O(n/k)
 *
 * Method: reversePairNodes()
 * Brute Force (not implemented here):
 *  - Copy the values into an array, swap each adjacent pair and write them back.
 * Time: O(n), Space: O(n)
 * Why not enough: extra array and rewrites values instead of relinking nodes.
 * Approach 3: Iterative Pair Swap
 * Algorithm:
 *  - For each pair, set temp = head.next, head.next = head.next.next, temp.next = head.
 *  - Link the previous pair's tail via temp.next.next = head.next.
 *  - Remember realHead as the first temp.
 *  - Move head = head.next and print from realHead.
 * Time: O(n), Space: O(1)
 *
 * Method: findNthNodeFromEnd()
 * Brute Force (not implemented here):
 *  - Pass 1: count the length L.
 *  - Pass 2: walk L - n nodes from head.
 * Time: O(n) two passes, Space: O(1)
 * Why not enough: two passes; the fixed-gap pointers do it in one.
 * Approach 4: Two Pointers (Fixed Gap)
 * Algorithm:
 *  - Advance fastPointer n steps from head.
 *  - Move slowPointer and fastPointer together until fastPointer.next == null.
 *  - slowPointer is the nth node from the end; print its data.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Fixed: slidingWindow() used to skip the last window's maximum because printing happens at the top of the next iteration; one print after the loop now covers it.
 *  - reverseKNode() reverses a trailing partial group too and consumes the global head while printing.
 *  - Fixed: findNthNodeFromEnd() was off by one (it printed the (n+1)th node from the end and threw a NullPointerException when n >= length); the gap loop now runs until fastPointer is null and n > length returns without printing.
 *  - Iterative vs recursive: recursion in reverseKNode uses O(n/k) stack; reversePairNodes is already O(1) space.
 */
public class Agoda {

    Node head;

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);

        Agoda agoda = new Agoda();
        agoda.slidingWindow();
    }

    private void slidingWindow() {
        int[] arr = {6, 4, 5, 2, 1, 9, 8};
        int index = 0;
        int k = 3;
        Deque<Integer> deque = new LinkedList<Integer>();
        for (; index < k; index++) {
            while (!deque.isEmpty() && arr[deque.peekLast()] < arr[index])
                deque.removeLast();
            deque.addLast(index);
        }

        for (; index < arr.length; index++) {
            System.out.println(arr[deque.peekFirst()]);
            while (!deque.isEmpty() && index - k >= deque.peekFirst())
                deque.removeFirst();

            while (!deque.isEmpty() && arr[deque.peekLast()] < arr[index])
                deque.removeLast();

            deque.addLast(index);
        }
        System.out.println(arr[deque.peekFirst()]); // maximum of the last window

    }

    private void reverseKNode(Node node, Node link) {

        Node curr = node;
        Node prev = null;
        Node next = null;

        int index = 0;
        while (curr != null && index < 3) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            index++;
        }

        if (link == null)
            head = prev;
        else
            link.next = prev;

        if (curr != null)
            reverseKNode(curr, node);

        while (head != null) {
            System.out.println(head.data);
            head = head.next;
        }
    }

    private void reversePairNodes(Node head) {
        Node temp = null;
        Node realHead = null;
        while (head != null && head.next != null) {
            if (temp != null)
                temp.next.next = head.next;

            temp = head.next;
            head.next = head.next.next;
            temp.next = head;
            if (realHead == null)
                realHead = temp;
            head = head.next;
        }
        while (realHead != null) {
            System.out.println(realHead.data);
            realHead = realHead.next;
        }
    }

    private void findNthNodeFromEnd(Node head, int n) {
        if (head == null || head.next == null)
            return;
        Node slowPointer = head;
        Node fastPointer = head;
        int index = 0;
        while (n > index && fastPointer != null) {
            fastPointer = fastPointer.next;
            index++;
        }
        if (index < n)
            return; // n is larger than the list length

        while (fastPointer != null) {
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next;
        }
        System.out.println(slowPointer.data);
    }

}
