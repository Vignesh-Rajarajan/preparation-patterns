package patterns.twopointers.fastslow;

/**
 * Problem: Detect a loop in a linked list and remove it (or find where the cycle begins).
 *
 * Method: detectAndRemoveLoop() / removeLoop()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Traverse the list storing every visited node in a HashSet.
 *  - The first node seen twice marks the loop; the previous node is the last node of the loop.
 *  - Set that previous node's next to null.
 * Time: O(n), Space: O(n)
 * Why not enough: extra memory; Floyd's uses O(1) space.
 * Approach 1: Floyd Cycle Detection with Brute-Force Removal
 * Algorithm:
 *  - Move slow one step and fast two steps until they meet (loop present) or fast hits null.
 *  - On meeting, call removeLoop(slow, node).
 *  - In removeLoop, start ptr1 at the head and for each ptr1 walk ptr2 around the loop from loop.
 *  - If ptr2.next == ptr1, the loop's last node is ptr2; otherwise move ptr1 = ptr1.next.
 *  - Set ptr2.next = null to break the loop.
 * Time: O(n^2) worst case, Space: O(1)
 *
 * Method: detectCycle()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Store visited nodes in a HashSet while traversing.
 *  - The first repeated node is the cycle start.
 * Time: O(n), Space: O(n)
 * Why not enough: extra memory; Floyd's phase two finds the start in O(1) space.
 * Approach 2: Floyd Cycle Start Detection
 * Algorithm:
 *  - Return null for an empty or single-node list.
 *  - Move fast two steps and slow one step until fast == slow.
 *  - Reset root = head and move slow and root one step each until they meet.
 *  - Return that node as the start of the cycle (null if fast reaches the end).
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why Floyd works: after meeting, the distance from head to the cycle start equals the distance from the meeting point to the start (modulo the cycle length).
 *  - Handle empty list, single node and a self-loop (node pointing to itself).
 *  - Follow-up: also find the cycle length by walking from the meeting point until you return to it.
 *  - If the loop includes the head, removal needs a special case.
 */
class DetectAndRemoveLoop { 
  
    static Node head; 
  
    static class Node { 
  
        int data; 
        Node next; 
  
        Node(int d) { 
            data = d; 
            next = null; 
        } 
    } 
  
    // Function that detects loop in the list 
    int detectAndRemoveLoop(Node node) { 
        Node slow = node, fast = node; 
        while (slow != null && fast != null && fast.next != null) { 
            slow = slow.next; 
            fast = fast.next.next; 
  
            // If slow and fast meet at same point then loop is present 
            if (slow == fast) { 
                removeLoop(slow, node); 
                return 1; 
            } 
        } 
        return 0; 
    }

    public Node detectCycle(Node head) {
        if(head==null || head.next==null) return null;

        Node root=head;
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                while(slow!=root){
                    slow=slow.next;
                    root=root.next;
                }
                return slow;
            }

        }

        return null;

    }
  
    // Function to remove loop 
    void removeLoop(Node loop, Node curr) { 
        Node ptr1 = null, ptr2 = null; 
  
        /* Set a pointer to the beging of the Linked List and 
         move it one by one to find the first node which is 
         part of the Linked List */
        ptr1 = curr; 
        while (true) {
  
            /* Now start a pointer from loop_node and check if it ever 
             reaches ptr2 */
            ptr2 = loop; 
            while (ptr2.next != loop && ptr2.next != ptr1) { 
                ptr2 = ptr2.next; 
            } 
  
            /* If ptr2 reahced ptr1 then there is a loop. So break the 
             loop */
            if (ptr2.next == ptr1) { 
                break; 
            } 
  
            /* If ptr2 did't reach ptr1 then try the next node after ptr1 */
            ptr1 = ptr1.next; 
        } 
  
        /* After the end of loop ptr2 is the last node of the loop. So 
         make next of ptr2 as NULL */
        ptr2.next = null; 
    } 
  
    // Function to print the linked list 
    void printList(Node node) { 
        while (node != null) { 
            System.out.print(node.data + " "); 
            node = node.next; 
        } 
    } 
  
    // Driver program to test above functions 
    public static void main(String[] args) { 
        DetectAndRemoveLoop list = new DetectAndRemoveLoop(); 
        list.head = new Node(1); 
        list.head.next = new Node(2); 
        list.head.next.next = new Node(3); 
        list.head.next.next.next = new Node(4); 
        list.head.next.next.next.next = new Node(5); 
  
        // Creating a loop for testing  
        head.next.next.next.next.next = head.next; 
        list.detectAndRemoveLoop(head); 
        System.out.println("Linked List after removing loop : "); 
        list.printList(head); 
    } 
} 