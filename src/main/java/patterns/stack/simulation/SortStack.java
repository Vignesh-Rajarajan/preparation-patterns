package patterns.stack.simulation;

import java.util.Stack;

/**
 * Problem: Sort a stack so the smallest elements end up on top, using only another stack.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Pop all elements into a list or array.
 *  - Sort that list.
 *  - Push the elements back onto the stack in the right order.
 *  - Return the stack.
 * Time: O(n log n), Space: O(n)
 * Why not enough: Uses extra storage other than a stack, which the problem forbids.
 *
 * Approach 2: Auxiliary Stack (insertion sort)
 * Algorithm:
 *  - Pop item from stack.
 *  - While tempStack.peek() > item, move tempStack elements back to stack.
 *  - Push item onto tempStack (kept in sorted order).
 *  - Finally move everything from tempStack back to stack.
 * Time: O(n^2), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Only one extra stack is allowed, so no arrays.
 *  - Duplicates should be handled with a strict comparison.
 *  - A recursive insertion sort is another option using the call stack.
 *  - Empty stack should return immediately.
 */
public class SortStack {
    // Input : [34, 3, 31, 98, 92, 23]
    // Output : [3, 23, 31, 34, 92, 98]
    public static void stackSorting(Stack<Integer> stack) {
        Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()) {
            int item = stack.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > item) {
                stack.push(tempStack.pop());
            }
            tempStack.push(item);
        }
        while (!tempStack.isEmpty()) stack.push(tempStack.pop());
    }
}