package patterns.design.general;

/**
 * https://leetcode.com/problems/design-browser-history/
 *
 * tricky linkedlist
 */
/**
 * https://leetcode.com/problems/design-browser-history/
 * Problem: Design a browser history supporting visit(url), back(steps) and forward(steps).
 *
 * Approach 1: Brute Force - ArrayList of Pages + Truncate on Visit (not implemented here)
 * Algorithm:
 *  - Keep an ArrayList of urls and an int cur index.
 *  - visit(url): remove all entries after cur, add url and set cur to the last index.
 *  - back(steps): cur = max(0, cur - steps); return list.get(cur).
 *  - forward(steps): cur = min(size - 1, cur + steps); return list.get(cur).
 * Time: visit O(n) for the removal, back/forward O(1), Space: O(n)
 * Why not enough: truncating the list on every visit is O(n) and the list grows unbounded.
 *
 * Approach 2: Doubly Linked List
 * Algorithm:
 *  - Keep a dummy head node and currentNode pointing at the current page (Node has url, next, prev).
 *  - visit(url): create a new Node, link it as the newest page and make currentNode point to it.
 *  - back(steps): move curr via next while steps > 0 and curr.next != null; set currentNode and return its url.
 *  - forward(steps): move curr via prev while steps > 0 and the previous node is not the dummy; set currentNode and return its url.
 * Time: visit O(1), back/forward O(steps), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - visit must discard the forward history; verify forward() after a visit returns the same page.
 *  - Clamp back/forward at the first/last page instead of throwing.
 *  - Bound history size (e.g. keep last N pages) - a circular buffer or array with a size pointer avoids O(n) truncation.
 *  - Per-tab/per-user histories would need one instance per tab; persistence needs serialisation of the list and cursor.
 */
public class BrowserHistory {

    Node head;
    Node currentNode;

    public BrowserHistory(String homepage) {
        head = new Node("dummy");

        Node newNode = new Node(homepage);
        head.next = newNode;
        newNode.prev = head;
        currentNode = newNode;
    }

    public void visit(String url) {
        Node newNode = new Node(url);
        head.next = newNode;
        newNode.prev = head;

        currentNode.prev = newNode;
        newNode.next = currentNode;
        currentNode = newNode;
    }

    public String back(int steps) {
        Node curr = currentNode;

        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        currentNode = curr;
        return curr.url;
    }

    public String forward(int steps) {
        Node curr = currentNode;
        while (!curr.prev.url.equals("dummy") && steps > 0) {
            curr = curr.prev;
            steps--;
        }
        currentNode = curr;
        return currentNode.url;

    }

    static class Node {
        String url;
        Node next;
        Node prev;

        public Node(String url) {
            this.url = url;
        }

        @Override
        public String toString() {
            return prev + " " + url + " " + next;
        }
    }
}

