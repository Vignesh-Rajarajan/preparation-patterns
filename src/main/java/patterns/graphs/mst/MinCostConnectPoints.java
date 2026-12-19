package patterns.graphs.mst;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * https://leetcode.com/problems/min-cost-to-connect-all-points
 */
/**
 * https://leetcode.com/problems/min-cost-to-connect-all-points
 * Problem: Connect all points with minimum total Manhattan distance.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all spanning trees over the points.
 *  - Sum Manhattan distances for each.
 *  - Return the minimum.
 * Time: O(n^(n-2) * n), Space: O(n)
 * Why not enough: astronomical count; Kruskal's/Prim's give the MST directly.
 *
 * Approach 2: Kruskal's MST with DSU
 * Algorithm:
 *  - Build an Edge for every pair (i, j) using Manhattan distance and add it to edges.
 *  - Sort edges by dist.
 *  - For each edge call dsu.union(edge.p1, edge.p2) and add edge.dist to minCost on success.
 *  - Stop early when dsu.componentSize(edge.p1) == points.length; return minCost.
 * Time: O(n^2 log n), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - The graph is complete: n^2 edges, so Kruskal's needs O(n^2) memory - Prim's O(n^2) without a heap uses O(n) memory.
 *  - Duplicate points cost 0 to connect.
 *  - One point costs 0.
 *  - Early stop when n - 1 edges are used saves time.
 */
public class MinCostConnectPoints {

    public int minCostConnectPoints(int[][] points) {
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                edges.add(new Edge(i, j, Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1])));
            }
        }

        edges.sort(Comparator.comparingInt(e -> e.dist));

        DSU dsu = new DSU(points.length);
        int minCost = 0;

        for (Edge edge : edges) {
            if (dsu.union(edge.p1, edge.p2)) {
                minCost += edge.dist;
            }
            if (dsu.componentSize(edge.p1) == points.length) {
                return minCost;
            }
        }

        return minCost;
    }

    public static class DSU {
        public int[] parent;
        public int[] rank;

        public DSU(int N) {
            parent = new int[N];
            for (int i = 0; i < N; i++) {
                parent[i] = i;
            }
            rank = new int[N];
            Arrays.fill(rank, 1);
        }

        public int find(int x) {
            if (x != parent[x]) parent[x] = find(parent[x]);
            return parent[x];
        }

        public boolean union(int x, int y) {
            int xp = find(x) ;
            int yp = find(y);

            if (xp == yp) return false;

            if (rank[xp] < rank[yp]) {
                int t = xp;
                xp = yp;
                yp = t;
            }

            parent[yp] = xp;
            rank[xp] += rank[yp];
            return true;
        }

        public int componentSize(int x) {
            return rank[find(x)];
        }
    }

    static class Edge {
        public int p1;
        public int p2;
        public int dist;

        public Edge(int x, int y, int dist) {
            this.p1 = x;
            this.p2 = y;
            this.dist = dist;
        }
    }
}
