package patterns.graphs.bfscomponents;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

//https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges
/**
 * https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges
 * Problem: Minimum days to eat n oranges, where each day you eat 1, or n/2 if even, or 2*(n/3) if divisible by 3.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively try the three moves: eat 1, eat n/2 (if even), eat 2*(n/3) (if divisible by 3).
 *  - Take 1 + min over all the branches; return n when n <= 1.
 *  - Without memoization this explores the same n values many times.
 * Time: O(3^n) worst case, Space: O(n) recursion
 * Why not enough: exponential overlap; BFS or memoized DP visits each value once
 *
 * Approach 2: BFS over remaining-orange states
 * Algorithm:
 *  - Offer n into queue and add it to visited; days = 0.
 *  - For each level, poll curr; if curr == 0 return days.
 *  - Generate next states: curr - 1, curr / 2 (if curr % 2 == 0), curr / 3 (if curr % 3 == 0).
 *  - Offer each state not already in visited and mark it visited.
 *  - Increment days after each level.
 * Time: O(log n) states roughly, Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - n up to 2 * 10^9: never use an array of size n, use a visited set or memoized map.
 *  - Eating 1 is always allowed, so the BFS always terminates.
 *  - Memoized DFS min(1 + f(n / 2) + n % 2, 1 + f(n / 3) + n % 3) works because only the divide moves matter.
 *  - Return the sequence of moves? Keep a parent map for the states.
 */
public class EatOranges {

    public int minDays(int n) {
        // BFS initialization
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(n);
        visited.add(n);
        int days = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process all states reachable in the current number of 'days'
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                // If we have 0 oranges, we are done
                if (curr == 0) {
                    return days;
                }

                // Try all 3 possible moves

                // 1. Eat one orange (Current - 1)
                // We assume this is always a valid move to reach a number divisible by 2 or 3
                if (!visited.contains(curr - 1)) {
                    visited.add(curr - 1);
                    queue.offer(curr - 1);
                }

                // 2. If divisible by 2, eat n/2 (Remaining: Current / 2)
                if (curr % 2 == 0 && !visited.contains(curr / 2)) {
                    visited.add(curr / 2);
                    queue.offer(curr / 2);
                }

                // 3. If divisible by 3, eat 2*(n/3) (Remaining: Current / 3)
                if (curr % 3 == 0 && !visited.contains(curr / 3)) {
                    visited.add(curr / 3);
                    queue.offer(curr / 3);
                }
            }
            // Increment days after finishing the current level
            days++;
        }
        return -1; // Should not reach here
    }
}
