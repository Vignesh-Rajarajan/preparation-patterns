package patterns.graphs;

//https://leetcode.com/problems/bus-routes/
// tricky variant of bfs where we have to track both visited stops and visited routes (buses)

import java.util.*;

/**
 * Problem: Find the minimum number of buses needed to travel from source to target stop (-1 if impossible).
 * Link: https://leetcode.com/problems/bus-routes/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat every stop as a node and connect two stops if some bus serves both.
 *  - Run BFS from source over stops where each edge costs one bus.
 *  - Return the BFS distance when target is reached, else -1.
 * Time: O(R * S^2) to build the stop graph, Space: O(R * S^2)
 * Why not enough: a bus with S stops adds S^2 edges and BFS on stops blows up; BFS over routes avoids it.
 *
 * Approach 2: BFS over stops with visited routes
 * Algorithm:
 *  - Build stopToRoutes: map each stop to the list of bus routes passing through it.
 *  - Push source into queue; track visitedStops and visitedRoutes[], busCount = 0.
 *  - Process the queue level by level; for each currentStop, take every unvisited busId from stopToRoutes.
 *  - For each nextStop in routes[busId], return busCount+1 if it equals target, else enqueue unseen stops; mark the route visited.
 *  - After each level, increment busCount; return -1 if the queue empties.
 * Time: O(R * S) (R routes, S stops per route), Space: O(R * S)
 *
 * Follow-ups / Watch out:
 *  - Stops can be up to 10^6 so use a HashMap/Set, not an array indexed by stop id.
 *  - source == target must return 0 before any BFS.
 *  - Count buses not stops: the answer increments per level of routes, and marking a route visited (not just stops) is what keeps it linear.
 *  - Follow-up: return the actual sequence of buses - store the parent route for each stop.
 */
public class BusStops {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        // Edge case: If start and end are the same, no bus needed.
        if (source == target) {
            return 0;
        }

        // 1. Map Stops to Routes
        // Key: Stop ID, Value: List of Bus Routes (indices) passing through this stop
        //You must realize that a "Bus Route" acts as a hyper-edge or a node in the graph, rather than just a collection of edges.
        Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();

        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                stopToRoutes.computeIfAbsent(stop, k -> new ArrayList<>()).add(i);
            }
        }

        // 2. BFS Setup
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(source);

        // Track visited stops to avoid cycles in stop traversal
        Set<Integer> visitedStops = new HashSet<>();
        visitedStops.add(source);

        // Track visited routes to prevent checking the same bus multiple times (CRITICAL for performance)
        boolean[] visitedRoutes = new boolean[routes.length];

        int busCount = 0;

        // 3. Run BFS
        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process level by level
            for (int i = 0; i < size; i++) {
                int currentStop = queue.poll();
                for (int busId : stopToRoutes.getOrDefault(currentStop, new ArrayList<>())) {
                    if (visitedRoutes[busId]) continue; // Skip if we've already taken this bus

                    // Check all stops reachable by this bus
                    for (int nextStop : routes[busId]) {
                        if (nextStop == target) {
                            return busCount + 1;
                        }

                        if (visitedStops.add(nextStop)) {
                            queue.offer(nextStop);
                        }
                    }

                    // Mark bus as visited so we don't process its stops again
                    visitedRoutes[busId] = true;
                }
            }
            busCount++;
        }

        return -1;
    }
}
