package patterns.heap.topk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

//https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/
/**
 * https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/
 * Problem: After removing exactly k elements, find the number of distinct integers left (minimized in findLeastNumOfUniqueInts).
 *
 * Method: maxDistinctNum()
 * Brute Force (not implemented here):
 *  - Count frequencies in a map.
 *  - Repeat k times: scan the map for the largest frequency and decrement it.
 *  - Count the entries with frequency > 0.
 * Time: O(n + k * u), Space: O(u)
 * Why not enough: rescans the map k times; a max-heap makes each step O(log u).
 * Approach 1: Max-Heap of frequencies
 * Algorithm:
 *  - Count the frequency of each element in map and push all frequencies into the max-heap pq.
 *  - Repeat k times: poll the largest frequency temp and decrement it.
 *  - If temp is still > 0, push it back into pq.
 *  - The number of entries left in pq is the result.
 * Time: O(n + k log n), Space: O(n)
 *
 * Method: findLeastNumOfUniqueInts()
 * Brute Force (not implemented here):
 *  - Try every way to choose k elements to delete (C(n, k) choices).
 *  - Count distinct values left and keep the minimum.
 * Time: O(C(n, k) * n), Space: O(n)
 * Why not enough: combinatorial; removing smallest frequency groups first is greedy O(u log u).
 * Approach 2: Min-Heap of frequencies (greedy)
 * Algorithm:
 *  - Count frequencies in freqMap and build minQueue from freqMap.values().
 *  - While k >= minQueue.peek(), subtract minQueue.poll() from k (fully removes that number).
 *  - Return minQueue.size().
 * Time: O(n + u log u), Space: O(u)
 *
 * Follow-ups / Watch out:
 *  - The two methods optimise opposite goals (decrementing the largest frequencies vs deleting whole smallest groups); read the target (max or min distinct) carefully.
 *  - If k >= n everything is removed; maxDistinctNum polls an empty heap and throws when k > n, so guard it.
 *  - Sorting the frequency values instead of using a heap gives the same bound and is simpler.
 *  - Counting sort on frequencies makes it O(n) because frequencies are at most n.
 */
public class MaxDistinctElementAfterKRemoval {
    // after removing k elements

    /**
     * Create a hash table to store the frequency of each element.
     * Insert frequency of each element in a max heap.
     * Now, perform the following operation k times.
     * Remove an element from the max heap. Decrement its value by 1. After this if element is not equal to 0, then again push the element in the max heap.
     */
    static int maxDistinctNum(int[] arr, int n, int k) {
        // hash map to store
        // frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        // priority_queue 'pq' implemented as
        // max heap
        PriorityQueue<Integer> pq =
                new PriorityQueue<>(Collections.reverseOrder());

        // storing frequency of each element in map
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // inserting frequency of each element in 'pq'
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            pq.add(entry.getValue());
        }

        while (k > 0) {
            // get the top element of 'pq'
            int temp = pq.poll();

            // decrement the popped element by 1
            temp--;

            // if true, then push the element in 'pq'
            if (temp > 0)
                pq.add(temp);
            k--;
        }

        // Count all those elements that appear
        // once after above operations.
        int res = 0;
        while (!pq.isEmpty()) {
            pq.poll();
            res++;
        }

        return res;
    }


    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> minQueue = new PriorityQueue<>(freqMap.values());
        while (!minQueue.isEmpty() && k >= minQueue.peek()) {
            k -= minQueue.poll();
        }
        return minQueue.size();
    }
}