package patterns.heap.topk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/top-k-frequent-elements/discuss/445815/Java8-Lambda-solution-3-lines-code
 */
/**
 * https://leetcode.com/problems/top-k-frequent-elements/discuss/445815/Java8-Lambda-solution-3-lines-code
 * Problem: Return the k most frequent elements of nums.
 *
 * Method: topKFrequentBucket()
 * Brute Force (not implemented here):
 *  - Count frequencies in a map.
 *  - Sort all distinct elements by frequency descending and take the first k.
 * Time: O(n + u log u), Space: O(u)
 * Why not enough: sorting all distinct values is more than needed.
 * Approach 1: Bucket Sort
 * Algorithm:
 *  - Count frequencies in frequencyMap.
 *  - Put each key into bucket[frequency].
 *  - Walk pos from bucket.length - 1 down to 0, adding bucket[pos] to res.
 *  - Stop when res.size() >= k.
 * Time: O(n), Space: O(n)
 *
 * Method: topKFrequent()
 * Brute Force (not implemented here):
 *  - Count frequencies in a map.
 *  - Repeat k times: scan the whole map for the entry with the highest count, record it and remove it.
 * Time: O(n + k * u), Space: O(u)
 * Why not enough: rescans the map k times; the heap cuts each pick to O(log u).
 * Approach 2: Max-Heap
 * Algorithm:
 *  - Count frequencies in map.
 *  - Add all map entries to pq ordered by value descending.
 *  - Remove the top of pq k times, adding each key to result.
 * Time: O(n + u log u), Space: O(u)
 *
 * Follow-ups / Watch out:
 *  - If k > number of distinct values, the bucket version returns an array padded with nulls (new Integer[k]); guard against it.
 *  - Ties at the k-th frequency: any choice is valid unless the problem demands an order.
 *  - QuickSelect on the frequency list gives O(u) average time; for streams use a count-min sketch plus a size-k heap.
 *  - Bucket array has size n + 1 because a frequency can equal n.
 */
public class TopKFrequentElements {

    public Integer[] topKFrequentBucket(int[] nums, int k) {

        List<Integer>[] bucket = new ArrayList[nums.length + 1];
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int n : nums) {
            frequencyMap.put(n, frequencyMap.getOrDefault(n, 0) + 1);
        }

        for (int key : frequencyMap.keySet()) {
            int frequency = frequencyMap.get(key);
            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(key);
        }

        List<Integer> res = new ArrayList<>();

        for (int pos = bucket.length - 1; pos >= 0 && res.size() < k; pos--) {
            if (bucket[pos] != null) {
                res.addAll(bucket[pos]);
            }
        }
        return res.toArray(new Integer[k]);
    }

    public List<Integer> topKFrequent(int[] nums, int k) {
        if (nums.length == 0) {
            return Collections.emptyList();
        }

        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>(
                (obj1, obj2) -> obj2.getValue() - obj1.getValue());
        Map<Integer, Integer> map = new HashMap<>();

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> mapEntry : map.entrySet()) {
            pq.add(mapEntry);
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            result.add(pq.remove().getKey());
        }
        return result;
    }
}
