package patterns.graphs.mst;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Given an undirected graph with n nodes labeled 1..n. Some of the nodes are already connected.
 * The i-th edge connects nodes edges[i][0] and edges[i][1] together.
 * Your task is to augment this set of edges with additional edges to connect all the nodes.
 * Find the minimum cost to add new edges between the nodes such that all the nodes are accessible from each other.
 * Input: n = 6, edges = [[1, 4], [4, 5], [2, 3]], newEdges = [[1, 2, 5], [1, 3, 10], [1, 6, 2], [5, 6, 5]]
 * Output: 7
 * Explanation:
 * There are 3 connected components [1, 4, 5], [2, 3] and [6].
 * We can connect these components into a single component by connecting node 1 to node 2 and node 1 to node 6 at a minimum cost of 5 + 2 = 7.
 */
/**
 * Problem: Find the minimum cost of new roads to add so that all nodes become connected.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every subset of the new roads.
 *  - Add each subset to the existing roads and check connectivity with a DFS.
 *  - Return the cheapest subset that connects all nodes.
 * Time: O(2^N * (n + E)), Space: O(n + E)
 * Why not enough: exponential; unioning the existing roads and then greedily adding the cheapest new roads is optimal.
 *
 * Approach 2: Kruskal's MST on components
 * Algorithm:
 *  - Create UF(n + 1) and union every existing edge.
 *  - Put all newEdges into a min-heap pq ordered by cost (index 2).
 *  - Poll edge while uf.count != 2 (one component plus unused index 0).
 *  - If !uf.connected(edge[0], edge[1]), union them and add edge[2] to totalCost; return totalCost.
 * Time: O((E + N) log N), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Existing roads cost nothing and are unioned first.
 *  - Nodes are 1-indexed here (UF size n + 1), hence the stopping condition of two components.
 *  - If the new roads cannot connect everything, return -1 - check that case.
 *  - Cycle-forming new roads must be skipped even if they are cheap.
 */
public class NewRoadsMST {
    public static void main(String[] args) {
        int n = 6;
        int[][] edges = {{1, 4}, {4, 5}, {2, 3}};
        int[][] newEdges = {{1, 2, 5}, {1, 3, 10}, {1, 6, 2}, {5, 6, 5}};
        System.out.println(minCost(n, edges, newEdges));
    }

    public static int minCost(int n, int[][] edges, int[][] newEdges) {
        UF uf = new UF(n + 1); // + 1 because nodes are 1-based
        for (int[] edge : edges) {
            uf.union(edge[0], edge[1]);
        }

        Queue<int[]> pq = new PriorityQueue<>(newEdges.length, Comparator.comparingInt(e -> e[2]));
        pq.addAll(Arrays.asList(newEdges));

        int totalCost = 0;
        // 2 because nodes are 1-based, and we have 1 unused component at index 0
        while (!pq.isEmpty() && uf.count != 2) {
            int[] edge = pq.poll();
            if (!uf.connected(edge[0], edge[1])) {
                uf.union(edge[0], edge[1]);
                totalCost += edge[2];
            }
        }
        return totalCost;
    }

    private static class UF {
        private int[] parent;  // parent[i] = parent of i
        private byte[] rank;   // rank[i] = rank of subtree rooted at i (never more than 31)
        public int count;      // number of connected components

        public UF(int n) {
            if (n < 0) throw new IllegalArgumentException();
            parent = new int[n];
            rank = new byte[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
            count = n;
        }

        public int find(int n) {
            if (parent[n] == n) return n;
            parent[n] = find(parent[n]);
            return parent[n];
        }

        public void union(int p, int q) {
            int pr = find(p);
            int qr = find(q);
            if (pr == qr) return;
            if (rank[pr] < rank[qr]) {
                parent[pr] = qr;
            } else {
                parent[qr] = pr;
                if (rank[pr] == rank[qr]) rank[pr]++;
            }
            count--;
        }

        public boolean connected(int p, int q) {
            return find(p) == find(q);
        }
    }
}


