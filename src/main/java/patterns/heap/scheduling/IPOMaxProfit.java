package patterns.heap.scheduling;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/ipo/
 */


/**
 * https://leetcode.com/problems/ipo/
 * Problem: Pick at most `steps` projects to maximize final capital, starting with initialCapital.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeat up to `steps` times.
 *  - Scan all unfinished projects and pick the one with capital <= current capital and the largest profit.
 *  - If none is affordable stop; otherwise add its profit and mark it finished.
 * Time: O(steps * n), Space: O(n)
 * Why not enough: rescans every project each round; two heaps give O((n + steps) log n).
 *
 * Approach 2: Two Heaps (Greedy)
 * Algorithm:
 *  - Push every {capital[i], profits[i]} into minQueue ordered by capital.
 *  - Repeat `steps` times: move all projects with capital <= initialCapital from minQueue into maxQueue (ordered by profit).
 *  - Break if maxQueue is empty.
 *  - Poll the most profitable project and add its profit to initialCapital.
 * Time: O(n log n + steps log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Equivalent variant: sort projects by capital once and use only a max-heap of affordable profits.
 *  - steps may exceed n or no project may be affordable: break as soon as the max-heap is empty.
 *  - Profits are non-negative, so doing more projects never hurts; take them greedily.
 *  - Fixed: the running capital is a long (result saturates at Integer.MAX_VALUE since the return type is int).
 */
public class IPOMaxProfit {

    // Create (capital, profit) pairs and put them into PriorityQueue pqCap.
    // This PriorityQueue sort by capital increasingly.
    // Keep polling pairs from pqCap until the project out of current capital capability. Put them into
    // PriorityQueue pqPro which sort by profit decreasingly.
    // Poll one from pqPro, it's guaranteed to be the project with max profit and within current capital capability. 
    //Add the profit to capital W.
    //Repeat step 2 and 3 till finish k steps or no suitable project (pqPro.isEmpty()).
    public int findMaximizedCapital(int steps, int initialCapital, int[] profits, int[] capital) {

        PriorityQueue<int[]> minQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        PriorityQueue<int[]> maxQueue = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));

        for (int i = 0; i < profits.length; i++) {
            minQueue.offer(new int[]{capital[i], profits[i]});
        }
        long currentCapital = initialCapital;
        for (int i = 0; i < steps; i++) {
            while (!minQueue.isEmpty() && minQueue.peek()[0] <= currentCapital) {
                maxQueue.offer(minQueue.poll());
            }

            if (maxQueue.isEmpty()) break;

            currentCapital += maxQueue.poll()[1];

        }
        return (int) Math.min(currentCapital, Integer.MAX_VALUE);

    }
}