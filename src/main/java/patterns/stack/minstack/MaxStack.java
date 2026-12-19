package patterns.stack.minstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Design a stack supporting push, pop, top, peekMax and popMax.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Use one plain stack.
 *  - peekMax scans the whole stack for the largest value.
 *  - popMax scans to find the topmost max, removes it and shifts the rest.
 *  - push, pop, top are simple stack operations.
 * Time: O(1) push/pop/top, O(n) peekMax/popMax, Space: O(n)
 * Why not enough: peekMax in O(n) is too slow when called often; a parallel max stack makes it O(1).
 *
 * Approach 2: Two Stacks (stack + max stack)
 * Algorithm:
 *  - push(x): push x on stack and Math.max(x, maxStack.peek()) on maxStack.
 *  - pop(): pop from both stacks; top() peeks stack; peekMax() peeks maxStack.
 *  - popMax(): pop elements into buffer until top() == max, pop the max.
 *  - Push the buffer elements back so maxStack is rebuilt.
 * Time: O(1) for push/pop/top/peekMax, O(n) for popMax, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - popMax must remove the topmost occurrence when the max is duplicated.
 *  - An O(log n) popMax needs a TreeMap plus doubly linked list.
 *  - Empty stack operations should be defined (throw or sentinel).
 *  - maxStack.peek() on first push needs an empty check.
 */
public class MaxStack {
    Deque<Integer> stack;
    Deque<Integer> maxStack;

    public MaxStack() {
        stack = new ArrayDeque<>();
        maxStack = new ArrayDeque<>();
    }

    public void push(int x) {
        int max = maxStack.isEmpty() ? x : maxStack.peek();
        maxStack.push(Math.max(max, x));
        stack.push(x);
    }

    public int pop() {
        maxStack.pop();
        return stack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int peekMax() {
        return maxStack.peek();
    }

    public int popMax() {
        int max = peekMax();
        Deque<Integer> buffer = new ArrayDeque<>();
        while (top() != max) buffer.push(pop());
        pop();
        while (!buffer.isEmpty()) push(buffer.pop());
        return max;
    }

    public static void main(String[] args) {
        MaxStack stack = new MaxStack();
        stack.push(3);
        stack.push(7);
        System.out.println(stack.peekMax());
        stack.push(2);
        System.out.println(stack.popMax());
        stack.push(4);
        System.out.println(stack.top());
        stack.push(6);
        System.out.println(stack.popMax());
        stack.push(9);
        System.out.println(stack.peekMax());

    }
}
