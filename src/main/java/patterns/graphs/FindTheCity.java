package patterns.graphs;

import java.util.*;

//https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
/**
 * Problem: Return the city with the fewest cities reachable within distanceThreshold (largest index on ties).
 * Link: https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
 *
 * Method: findTheCity()
 * Brute Force (not implemented here):
 *  - Run Bellman Ford or a plain DFS with relaxations from every city.
 *  - Count the cities within distanceThreshold.
 * Time: O(n * n * E), Space: O(n)
 * Why not enough: Bellman Ford per city is slower than Dijkstra with a heap.
 * Approach 1: Dijkstra from every city
 * Algorithm:
 *  - buildGraph() creates an undirected adjacency map of {neighbour, distance}.
 *  - For each city, run dijsktra(city, g, n) using a PriorityQueue to get costs[].
 *  - Count cities with cost <= distanceThreshold.
 *  - If count <= reachableCities, set result = city and reachableCities = count (ties go to larger index).
 * Time: O(n * E log n), Space: O(n + E)
 *
 * Method: findTheCityFloydWarshal()
 * Brute Force (not implemented here):
 *  - Compute each pairwise shortest distance independently with a brute force path search.
 * Time: exponential or O(n * n * E)
 * Why not enough: Floyd Warshall computes all pairs together in O(n^3).
 * Approach 2: Floyd Warshall
 * Algorithm:
 *  - Fill dis[][] with 10001, set dis[i][i] = 0, and set edge costs in both directions.
 *  - For each intermediate k, for each i, j: dis[i][j] = min(dis[i][j], dis[i][k] + dis[k][j]).
 *  - For each city i, count j with dis[i][j] <= distanceThreshold.
 *  - Keep the city with count <= smallest (largest index on ties).
 * Time: O(n^3), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Graph is undirected and weighted; add each edge in both directions.
 *  - Tie-break returns the largest city index, so use <= when comparing counts.
 *  - Choose by density: Dijkstra from every city for sparse graphs, Floyd Warshall for small dense n.
 *  - The INF sentinel (10001) must exceed any real path or additions can wrongly fall under the threshold.
 */
public class FindTheCity {
    /**
     * This problem is path finding with positive weighted edges,
     * so Dijkstras immediately pops into mind.
     * Dijkstras is a smallest path finding algorithm that works on graphs with positive weights.
     * Dijkstras is a SSSP (Single Source Shortest Path) algorithm,
     * so that means we will need to perform Dijkstras on every single vertex and treat it as the start because every city is a potential answer.
     * <p>
     * <p>
     * Build the graph using the edges input
     * Iterate over all the vertices and perform Dijkstras on that vertex as the start node
     * Dijkstra will tell you how many cities are <= distanceThreshold
     * Keep a count of the smallest count
     */
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        Map<Integer, List<int[]>> g = buildGraph(n, edges);
        int result = 0, reachableCities = n;
        for (int city = 0; city < n; city++) {
            int[] costs = dijsktra(city, g, n);

            int count = 0;
            for (int cost : costs) {
                if (cost <= distanceThreshold) {
                    count++;
                }
            }
            if (count <= reachableCities) {
                result = city;
                reachableCities = count;
            }
        }
        return result;
    }

    int[] dijsktra(int sourceCity, Map<Integer, List<int[]>> g, int n) {
        int[] costs = new int[n];
        Arrays.fill(costs, 10001);

        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        costs[sourceCity] = 0;
        queue.add(new int[]{0, sourceCity});
        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            int currentCity = temp[1];
            int currTime = temp[0];

            if (costs[currentCity] < currTime) continue;
            List<int[]> neighbours = g.get(currentCity);
            for (int[] c : neighbours) {
                int toCity = c[0], distance = c[1];
                if (costs[toCity] > currTime + distance) {
                    costs[toCity] = currTime + distance;
                    queue.add(new int[]{costs[toCity], toCity});
                }
            }
        }
        return costs;
    }

    Map<Integer, List<int[]>> buildGraph(int totalCities, int[][] edges) {
        Map<Integer, List<int[]>> g = new HashMap<>();

        for (int city = 0; city < totalCities; city++) {
            g.put(city, new ArrayList<>());
        }

        for (int[] e : edges) {
            int cityA = e[0], cityB = e[1], distance = e[2];
            g.get(cityA).add(new int[]{cityB, distance});
            g.get(cityB).add(new int[]{cityA, distance});
        }
        return g;
    }

    public int findTheCityFloydWarshal(int n, int[][] edges, int distanceThreshold) {

        int[][] dis = new int[n][n];
        int res = 0, smallest = n;

        for (int[] row : dis) {
            // the reason for 10001 is that if we put Integer.MAX_VALUE, we will get overflow while adding,
            // and we will get negative values which will mess up the comparison
            Arrays.fill(row, 10001);
        }
        for (int[] e : edges) {
            int cityA = e[0];
            int cityB = e[1];
            int cost = e[2];

            dis[cityA][cityB] = cost;
            dis[cityB][cityA] = cost;
        }


        for (int i = 0; i < n; ++i)
            dis[i][i] = 0;


        for (int k = 0; k < n; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    dis[i][j] = Math.min(dis[i][j], dis[i][k] + dis[k][j]);
                }
            }
        }


        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; ++j) {
                if (dis[i][j] <= distanceThreshold)
                    ++count;
            }
            if (count <= smallest) {
                res = i;
                smallest = count;
            }
        }
        return res;
    }

}
