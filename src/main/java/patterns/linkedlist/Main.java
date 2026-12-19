package patterns.linkedlist;

import java.util.*;

class MyStack {
	Stack<Integer> s;
	Integer minEle;

	MyStack() {
		s = new Stack<Integer>();
	}

	void getMin() {
		if (s.isEmpty()) {
			System.out.println("Stack is empty");
		} else {
			System.out.println("Minimum Element in the " + " stack is: " + minEle);
		}
	}

	void peek() {
		if (s.isEmpty()) {
			System.out.println("Stack is empty ");
			return;
		}

		Integer t = s.peek();
		System.out.print("Top Most Element is: ");

		if (t < minEle) {
			System.out.println(minEle);
		} else {
			System.out.println(t);
		}
	}

	void pop() {
		if (s.isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}

		System.out.print("Top Most Element Removed: ");
		Integer t = s.pop();
		if (t < minEle) {
			System.out.println(minEle);
			minEle = 2 * minEle - t;
		} else {
			System.out.println(t);
		}
	}

	void push(Integer x) {
		if (s.isEmpty()) {
			minEle = x;
			s.push(x);
			System.out.println("Number Inserted: " + x);
			return;
		}
		if (x < minEle) {
			s.push(2 * x - minEle);
			minEle = x;
		} else {
			s.push(x);
		}

		System.out.println("Number Inserted: " + x);
	}
};

/**
 * Problem: Design a stack that supports push, pop, peek and getMin in O(1) using MyStack.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Keep a normal stack of values.
 *  - push/pop/peek work on the stack directly in O(1).
 *  - getMin scans every element in the stack to find the smallest.
 * Time: push/pop/peek O(1), getMin O(n), Space: O(n)
 * Why not enough: getMin is linear; the encoded or two-stack variant makes it O(1).
 *
 * Approach 2: Encoded Minimum (single stack)
 * Algorithm:
 *  - Track minEle alongside stack s.
 *  - push(x): if x < minEle, push 2 * x - minEle and set minEle = x; otherwise push x.
 *  - pop(): if popped t < minEle, the real top is minEle and restore minEle = 2 * minEle - t.
 *  - peek() returns minEle when s.peek() < minEle, else s.peek().
 *  - getMin() returns minEle.
 * Time: O(1) per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - 2 * x - minEle can overflow int near Integer.MIN_VALUE/MAX_VALUE; use long for the stored encoding.
 *  - Two-stack variant (value stack + min stack) is simpler and avoids the encoding trick at the cost of O(n) extra space.
 *  - Empty-stack operations must be guarded (they print a message here); duplicates of the current minimum need the encoded value to stay consistent.
 *  - Max-stack, or getMin in a queue, follow the same idea.
 */
public class Main {
	public static void main(String[] args) {
		MyStack s = new MyStack();
		s.push(7);
		s.push(5);
		s.push(2);
		s.pop();
		s.push(4);
		s.getMin();
		s.push(1);
		s.pop();
		s.getMin();
		s.pop();
		s.peek();
	}
}