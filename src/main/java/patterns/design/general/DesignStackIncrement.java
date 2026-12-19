package patterns.design.general;

/**
 * tricky sweep line
 * https://leetcode.com/problems/design-a-stack-with-increment-operation
 */
/**
 * https://leetcode.com/problems/design-a-stack-with-increment-operation
 * Problem: Design a stack with a max size supporting push, pop and increment of the bottom k elements.
 *
 * Approach 1: Brute Force - Array-Based Stack with Linear Increment
 * Algorithm:
 *  - Store elements in the array st with top as the next free index and maxSize as the capacity.
 *  - pushAlter(x): if top < maxSize, set st[top++] = x.
 *  - popAlter(): return -1 if top <= 0, else return st[--top].
 *  - incrementAlter(k, val): let l = min(k, top) and add val to st[0..l-1] in a loop.
 * Time: push/pop O(1), increment O(k), Space: O(maxSize)
 *
 * Follow-ups / Watch out:
 *  - increment is O(k) per call; for many increments use a lazy array inc[i] applied on pop (propagate to inc[i-1]) for O(1).
 *  - Pop must return -1 on empty and push must be ignored when full.
 *  - k can be larger than the current size - clamp with min(k, top).
 *  - Values may overflow int after many increments - ask about limits.
 */
public class DesignStackIncrement {
    int[] st;
    int top;
    int maxSize;

    public DesignStackIncrement(int maxSize) {
        this.maxSize = maxSize;
        st = new int[maxSize];
        top = 0;
    }

    public void pushAlter(int x) {
        if (top < maxSize) {
            st[top++] = x;
        }
    }

    public int popAlter() {
        if (top <= 0)
            return -1;
        return st[--top];
    }

    public void incrementAlter(int k, int val) {
        int l = Math.min(k, top);
        for (int i = 0; i < l; i++)
            st[i] += val;
    }
}