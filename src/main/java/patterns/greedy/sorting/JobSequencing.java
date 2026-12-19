package patterns.greedy.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Problem: Each job takes one unit of time with a deadline and profit; maximize the number of jobs done and total profit.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all subsets of jobs and all orderings of each subset.
 *  - Check every job in an ordering finishes by its deadline.
 *  - Return the max profit (and job count).
 * Time: O(n! * n), Space: O(n)
 * Why not enough: factorial; sort by profit with latest free slot is greedy-optimal.
 *
 * Approach 2: Max Heap by Profit + Latest Free Slot
 * Algorithm:
 *  - Push every Pair(deadline, profit, id) into maxQueue ordered by profit descending.
 *  - Keep a days[] array initialised to -1 as free slots.
 *  - Poll the most profitable job and scan i from temp.deadline - 1 down to 0 for a free slot.
 *  - On the first free days[i], schedule it: update maxProfit and maxJobs.
 *  - Return [maxJobs, maxProfit].
 * Time: O(n log n + n * maxDeadline), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why schedule at the latest free slot before the deadline? It keeps earlier slots open for tighter jobs.
 *  - Complexity can drop to O(n log n) with Union-Find on slots.
 *  - Ties: equal profit jobs any order, but job count objective needs clarity (maximize count vs profit).
 *  - Edge cases: deadline larger than n, all jobs the same deadline.
 */
public class JobSequencing {
    class Pair{
        int deadline;
        int profit;
        int id;

        Pair(int deadline, int profit, int id){
            this.id = id;
            this.profit = profit;
            this.deadline = deadline;
        }
    }

    public List<Integer> jobSequencing(int[] deadline, int[] profit) {

        PriorityQueue<Pair> maxQueue = new PriorityQueue<>((a, b)-> Integer.compare(b.profit,a.profit));

        for(int i=0;i<deadline.length;i++){
            maxQueue.offer(new Pair(deadline[i],profit[i],i));
        }

        int[] days = new int[deadline.length];
        Arrays.fill(days,-1);
        int maxJobs = 0;
        int maxProfit = 0;
        while(!maxQueue.isEmpty()){
            Pair temp = maxQueue.poll();

            for(int i=temp.deadline-1;i>=0;i--){
                if (days[i]==-1){
                    maxProfit+=temp.profit;
                    maxJobs++;
                    days[i] = temp.deadline;
                    break;
                }
            }
        }
        List<Integer> result = new ArrayList<Integer>(2);
        result.add(maxJobs);
        result.add(maxProfit);

        return result;

    }
}
