package patterns.misc.recursion;

import java.util.Stack;

/**
 * Problem: Sort a stack of integers using only stack operations (and recursion or one extra stack).
 *
 * Method: sort()
 * Brute Force (not implemented here):
 *  - Pop all elements into an array or list.
 *  - Sort the list with a standard sort.
 *  - Push the elements back in sorted order.
 * Time: O(n log n), Space: O(n)  (not allowed when only stack operations are permitted)
 * Approach 1: Auxiliary Stack
 * Algorithm:
 *  - While s is not empty, pop currentElem.
 *  - While tempStack.peek() > currentElem, pop from tempStack and push back onto s.
 *  - Push currentElem onto tempStack.
 *  - Return tempStack (sorted, largest on top).
 * Time: O(n^2), Space: O(n)
 *
 * Method: sortRecursion()
 * Brute Force (not implemented here):
 *  - Same: dump to a list, sort, and push back; recursion avoids the extra container.
 * Time: O(n log n), Space: O(n)
 * Approach 2: Recursion
 * Algorithm:
 *  - If s is not empty, pop temp and recursively sort the remaining stack.
 *  - Call rec(s, temp) to insert temp in sorted position.
 *  - rec(): if stack is empty or stack.peek() <= n, push n.
 *  - Otherwise pop top, recurse rec(stack, n), then push the popped top back.
 * Time: O(n^2), Space: O(n) recursion
 *
 * Follow-ups / Watch out:
 *  - Follow-up: no explicit extra stack and no loops - the recursion (insert in sorted position) uses call stack space O(n).
 *  - Edge: empty stack, single element, duplicates (peek <= n keeps it stable-ish).
 *  - Pitfall: the sort-to-auxiliary-stack version leaves the biggest element on top; mind the required order.
 *  - Pitfall: deep recursion can cause StackOverflowError for very large stacks.
 */
public class SortStack {
    public Stack<Integer> sort(Stack<Integer> s) {
        Stack<Integer> tempStack = new Stack<>();
        while (!s.isEmpty()) {
            int currentElem = s.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > currentElem) {
                s.push(tempStack.pop());
            }
            tempStack.push(currentElem);
        }
        return tempStack;
    }

    // example stack: [34, 3, 31]
    // First Iteration (Removing 31)
    //Remove 31 from the stack
    //Recursively sort [34, 3]
    //Remove 3 from the stack
    //Recursively sort [34]
    //Stack is now [34]
    public Stack<Integer> sortRecursion(Stack<Integer> s) {
        if (!s.isEmpty()) {
            int temp = s.pop();
            sortRecursion(s);
            rec(s, temp);

        }
        return s;
    }

    private void rec(Stack<Integer> stack, int n) {
        if (stack.isEmpty() || stack.peek() <= n) {
            stack.push(n);
        } else {
            // If top element is > current element
            int temp = stack.pop();     // Remove top element
            rec(stack, n);              // Recursively find right position
            stack.push(temp);           // Put back the removed element
        }
    }
}
