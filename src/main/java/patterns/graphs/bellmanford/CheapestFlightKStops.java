package patterns.graphs.bellmanford;

import java.util.*;

/**
 * https://leetcode.com/problems/cheapest-flights-within-k-stops/
 * DFS: O(n^k) recursion depth is k, at most n flights from each city. You can have visited set but it does not change the complexity.
 * Dijkstra: O(V + logV)
 * BF: O(m*k)
 */
/**
 * https://leetcode.com/problems/cheapest-flights-within-k-stops/
 * Problem: Find the cheapest price from src to dst using at most k stops, or -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every path from src using plain DFS/backtracking, tracking the number of flights used.
 *  - Abandon a path once it uses more than k + 1 flights.
 *  - Whenever a path reaches dst, update the minimum total price.
 *  - Return the minimum, or -1 if dst was never reached.
 * Time: O(n^k), Space: O(k) recursion
 * Why not enough: exponential in k; findCheapestPriceDFS() only adds a little pruning on top of this.
 *
 * Method: findCheapestPrice() - Approach 2: Dijkstra with stops
 * Algorithm:
 *  - Build adjList from flights and increment k so the destination hop is counted.
 *  - Keep costs[] and stops[] arrays; push {src, 0, 0} into a PriorityQueue ordered by cost.
 *  - Poll {current, cost, stop}; return cost if current == dst, skip if stop == k.
 *  - For each neighbor, enqueue if cost + costNext < costs[next] OR stop + 1 < stops[next], updating both arrays.
 *  - Return -1 if the queue empties.
 * Time: O(E log V) roughly, Space: O(V + E)
 *
 * Method: findCheapestPriceBellman() - Approach 3: Bellman-Ford
 * Algorithm:
 *  - Initialize cheapestPrices[] to MAX_VALUE with cheapestPrices[src] = 0.
 *  - Repeat k + 1 times: clone cheapestPrices into prevCheapestPrices.
 *  - For each flight, if prevCheapestPrices[source] is reachable, relax cheapestPrices[dest] with prevCheapestPrices[source] + price.
 *  - Return cheapestPrices[dst], or -1 if unreachable.
 * Time: O(K * E), Space: O(V)
 *
 * Method: findCheapestPriceDFS() - Approach 4: DFS with pruning
 * Algorithm:
 *  - Build map of source -> {dest, price} and call dfs() with K + 1 hops left.
 *  - In dfs(), stop if k < 0; if src == dst record cost in ans_dfs.
 *  - For each outgoing flight, skip if cost + price already exceeds ans_dfs (pruning).
 *  - Otherwise recurse with k - 1 and the accumulated cost.
 * Time: O(n^k), Space: O(k) recursion + O(E)
 *
 * Follow-ups / Watch out:
 *  - Stops vs edges: k stops means k + 1 flights, hence the k++ / k + 1 adjustments.
 *  - Do not use a plain visited array or standard Dijkstra: a pricier path with fewer stops can be the only valid one.
 *  - In Bellman-Ford, relax from a copy of the previous round, otherwise one round can use several flights.
 *  - Return the actual itinerary? Store the parent city along with each (cost, stops) state.
 */
public class CheapestFlightKStops {
    int ans_dfs;

    // We don't use a visited array because a node might be visited multiple times with different numbers of stops,
    // potentially leading to a cheaper overall path.
    //A -> B (cost: 100)
    //A -> C -> B (cost: 50 + 40 = 90)
    //If we marked B as visited after the direct flight from A, we'd miss the cheaper path through C.
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // K doesn't include destination,
        // because that's how it is for flights, hence K++ to account a hop for destination
        k++;
        Map<Integer, List<int[]>> adjList = new HashMap<>();

        for (int[] flight : flights) {
            adjList.computeIfAbsent(flight[0], x -> new ArrayList<>()).add(new int[]{flight[1], flight[2]});
        }

        int[] costs = new int[n];
        int[] stops = new int[n];

        Arrays.fill(costs, Integer.MAX_VALUE);
        Arrays.fill(stops, Integer.MAX_VALUE);

        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        costs[src] = 0;
        stops[src] = 0;

        queue.offer(new int[]{src, 0, 0});

        while (!queue.isEmpty()) {

            int[] node = queue.poll();
            int current = node[0], cost = node[1], stop = node[2];


            if (current == dst) return cost;

            //Imagine you have a special "Transit Visa" that only allows you to board a plane k times.
            //You have just landed at an airport.
            //You check your visa stamp. It says you have used k out of k allowed flights.
            //Even if there is a flight to your destination leaving right now for 1, you cannot board it.
            // You have used up your travel allowance.
            if (stop == k) continue; // if enqueued enough stops, skip

            for (int[] adj : adjList.getOrDefault(current, new ArrayList<>())) {

                int next = adj[0];
                int costNext = adj[1];

                //3. if (cost + costNext < costs[next] || hops + 1 < stops[next])
                //The Analogy: The "Bargain Hunter" vs. The "Strategic Traveler"
                //This is the most critical part. Standard Dijkstra only cares about the cheapest price.
                //This condition cares about two different types of "value."
                //Part A: cost + costNext < costs[next] (The Bargain Hunter)
                //"I found a way to get to Paris for $200. The previous best was $300. This is a clear win. Update the records!"
                //Part B: hops + 1 < stops[next] (The Strategic Traveler)
                //This is the tricky one. Why would you accept a path that is more expensive?
                //Scenario:
                //Path A (Existing Best): Costs $100, but uses 3 flights. (Cheap, but exhausted your allowance).
                //Path B (Current): Costs $150, but uses only 1 flight.
                //The Logic: Even though Path B is more expensive ($150), it is "fresher." It has only used 1 flight.
                //Why it matters: Maybe to reach the final destination, you need 2 more flights.
                //Path A (3 flights used) might hit the k limit and fail. Path B (1 flight used),
                // despite being pricier, has enough "fuel" left to finish the journey.
                if (cost + costNext < costs[next] || stop + 1 < stops[next]) {
                    queue.offer(new int[]{next, cost + costNext, stop + 1});
                    costs[next] = cost + costNext;
                    stops[next] = stop + 1;
                }
            }

        }
        return -1;
    }

    /**
     * // BELLMON FORD: Relax all edges |V| - 1 times. A simple shortest path from src to any other vertex can have
     * // at-most |V| - 1 edges since there will not be any multiple flights between two cities.
     * // Here we will relax K times.
     * // Much like BFS, run the algorithm K times, if the answer exists, it should be stored in the helper matrix
     * // O(K⋅E)
     */
    public int findCheapestPriceBellman(int n, int[][] flights, int src, int dst, int k) {
        int[] cheapestPrices = new int[n];
        Arrays.fill(cheapestPrices, Integer.MAX_VALUE);
        cheapestPrices[src] = 0;

        for (int i = 0; i < k + 1; i++) { // k = 1 means # edges <= 2

            // Copy to ensure one vertex doesn't go through multiple relaxation in same iteration
            // If there was not a limit on K stops (intermediary nodes), then we DO NOT need copy
            // other way would be to use 2D array to track K as well which won't require copy.
            int[] prevCheapestPrices = cheapestPrices.clone();

            for (int[] flight : flights) {
                int source = flight[0];
                int dest = flight[1];
                int price = flight[2];

                if (prevCheapestPrices[source] != Integer.MAX_VALUE) {
                    cheapestPrices[dest] = Math.min(cheapestPrices[dest], prevCheapestPrices[source] + price);
                }
            }
        }

        return cheapestPrices[dst] == Integer.MAX_VALUE ? -1 : cheapestPrices[dst];
    }

    public int findCheapestPriceDFS(int n, int[][] flights, int src, int dst, int K) {
        ans_dfs = Integer.MAX_VALUE;
        Map<Integer, List<int[]>> map = new HashMap<>();
        for (int[] flight : flights) {
            map.computeIfAbsent(flight[0], x -> new ArrayList<>()).add(new int[]{flight[1], flight[2]});
        }
        dfs(map, src, dst, K + 1, 0);
        return ans_dfs == Integer.MAX_VALUE ? -1 : ans_dfs;
    }

    public void dfs(Map<Integer, List<int[]>> map, int src, int dst, int k, int cost) {
        if (k < 0)
            return;
        if (src == dst) {
            ans_dfs = cost;
            return;
        }

        if (!map.containsKey(src))
            return;

        for (int[] i : map.get(src)) {
            if (cost + i[1] > ans_dfs)               //Pruning, check the sum of current price and next cost. If it's greater then the ans so far, continue
                continue;
            dfs(map, i[0], dst, k - 1, cost + i[1]);
        }
    }

}
