package patterns.stack.simulation;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * https://leetcode.com/problems/asteroid-collision
 */
/**
 * https://leetcode.com/problems/asteroid-collision
 *
 * Problem: Simulate asteroid collisions (sign = direction, abs = size) and return survivors.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat passes over the array.
 *  - Find an adjacent pair where the left is positive and the right is negative.
 *  - Resolve it: smaller explodes, equal both explode.
 *  - Stop when no such pair remains.
 * Time: O(n^2), Space: O(n)
 * Why not enough: Repeated passes are quadratic; a stack resolves all in one pass.
 *
 * Approach 2: Stack
 * Algorithm:
 *  - Push every positive asteroid onto the stack.
 *  - For a negative asteroid, pop while the top is positive and smaller in size.
 *  - If the stack is empty or top is negative, push the asteroid; if sizes are equal, pop the top (both explode).
 *  - Otherwise the negative one is destroyed. Pop the stack into output from the back.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Equal sizes destroy each other.
 *  - Negative asteroids on the left of positives never collide.
 *  - Same direction asteroids never collide.
 *  - Use a while loop: one asteroid can destroy many.
 */
public class AsteroidCollision {

    public int[] asteroidCollision(int[] asteroids) {
        if (asteroids.length <= 1) return asteroids;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int asteroid : asteroids) {
            if (asteroid > 0) { // Pushing all +ve asteroid
                stack.push(asteroid);
            } else {
                // This loop removes all positive asteroids from the stack that are smaller than the current negative asteroid.
                while (!stack.isEmpty() && stack.peek() > 0 && Math.abs(stack.peek()) < Math.abs(asteroid)) {
                    stack.pop();
                }
                // Checking if the stack is empty or the recent asteroid is negative!
                if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(asteroid);
                } else if (stack.peek() == Math.abs(asteroid)) {
                    stack.pop();  // This ensures that when two asteroids of equal size collide, both are destroyed, and neither is added to the stack.
                }
            }
        }
        int[] output = new int[stack.size()];
        for (int i = output.length - 1; i >= 0; i--)
            output[i] = stack.pop();

        return output;
    }
}
