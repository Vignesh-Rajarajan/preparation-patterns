package patterns.graphs;


import java.util.*;

//https://leetcode.com/problems/minimum-cost-to-convert-string-i/
// tricky dijkstra
/**
 * Problem: Find the minimum total cost to convert source to target using given character conversion rules (-1 if impossible).
 * Link: https://leetcode.com/problems/minimum-cost-to-convert-string-i/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each index i where source[i] != target[i], search all conversion chains from source[i] to target[i] with DFS.
 *  - Take the cheapest chain for that character.
 *  - Sum the costs over all indices; return -1 if any is impossible.
 * Time: O(n * paths), exponential in the worst case, Space: O(26)
 * Why not enough: chains are recomputed per index; there are only 26 letters, so precompute all pairs once.
 *
 * Approach 2: Dijkstra from every character
 * Algorithm:
 *  - Build adjacencyList[26] with edges original[i] -> changed[i] of weight cost[i].
 *  - For each of the 26 characters, run dijkstra(i, adjacencyList) with a PriorityQueue to fill minConversionCosts[i].
 *  - In dijkstra, skip stale entries and relax each conversion when newTotalCost is smaller than minCosts[targetChar].
 *  - For each index i where source and target chars differ, add minConversionCosts[src][tgt] to totalCost.
 *  - Return -1 if any needed conversion cost is -1.
 * Time: O(26 * (E log 26) + n), Space: O(26^2 + E)
 *
 * Follow-ups / Watch out:
 *  - Conversions are directed (original -> changed) and can have duplicates with different costs; keep the minimum.
 *  - Use long for the total cost, it can overflow int.
 *  - With only 26 nodes Floyd Warshall (26^3) is simpler than 26 Dijkstra runs.
 *  - Chained conversions (a -> b -> c) can be cheaper than a direct one.
 */
public class MinCostToConvertString {

    public long minimumCost(
            String source,
            String target,
            char[] original,
            char[] changed,
            int[] cost
    ) {
        // Create a graph representation of character conversions
        List<int[]>[] adjacencyList = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with character conversions
        int conversionCount = original.length;
        for (int i = 0; i < conversionCount; i++) {
            adjacencyList[original[i] - 'a'].add(new int[]{changed[i] - 'a', cost[i]});
        }

        // Calculate shortest paths for all possible character conversions
        long[][] minConversionCosts = new long[26][26];
        for (int i = 0; i < 26; i++) {
            minConversionCosts[i] = dijkstra(i, adjacencyList);
        }

        // Calculate the total cost of converting source to target
        long totalCost = 0;
        int stringLength = source.length();
        for (int i = 0; i < stringLength; i++) {
            if (source.charAt(i) != target.charAt(i)) {
                long charConversionCost = minConversionCosts[source.charAt(i) - 'a'][target.charAt(i) - 'a'];
                if (charConversionCost == -1) {
                    return -1; // Conversion not possible
                }
                totalCost += charConversionCost;
            }
        }
        return totalCost;
    }

    // Find minimum conversion costs from a starting character to all other characters
    private long[] dijkstra(int startChar, List<int[]>[] adjacencyList) {
        // Priority queue to store characters with their conversion cost, sorted by cost
        PriorityQueue<Pair<Long, Integer>> priorityQueue = new PriorityQueue<>(
                Comparator.comparingLong(Pair::key)
        );

        // Initialize the starting character with cost 0
        priorityQueue.add(new Pair<>(0L, startChar));

        // Array to store the minimum conversion cost to each character
        long[] minCosts = new long[26];
        // Initialize all costs to -1 (unreachable)
        Arrays.fill(minCosts, -1L);

        while (!priorityQueue.isEmpty()) {
            Pair<Long, Integer> currentPair = priorityQueue.poll();
            long currentCost = currentPair.key();
            int currentChar = currentPair.value();

            if (minCosts[currentChar] != -1L && minCosts[currentChar] < currentCost) continue;

            // Explore all possible conversions from the current character
            for (int[] conversion : adjacencyList[currentChar]) {
                int targetChar = conversion[0];
                long conversionCost = conversion[1];
                long newTotalCost = currentCost + conversionCost;

                // If we found a cheaper conversion, update its cost
                if (
                        minCosts[targetChar] == -1L ||
                                newTotalCost < minCosts[targetChar]
                ) {
                    minCosts[targetChar] = newTotalCost;
                    // Add the updated conversion to the queue for further exploration
                    priorityQueue.add(new Pair<>(newTotalCost, targetChar));
                }
            }
        }
        // Return the array of minimum conversion costs from the starting character to all others
        return minCosts;
    }
}
