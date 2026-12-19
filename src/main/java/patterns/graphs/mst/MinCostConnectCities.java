package patterns.graphs.mst;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Problem: Connect n cities with minimum total cost using the given connections, or return -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every subset of connections.
 *  - Check with a DFS whether the subset connects all n cities.
 *  - Return the cheapest connecting subset, or -1 if none.
 * Time: O(2^E * (n + E)), Space: O(n + E)
 * Why not enough: exponential; Kruskal's picks the cheapest safe edges greedily.
 *
 * Approach 2: Kruskal's MST with Union Find
 * Algorithm:
 *  - If connections.length < n - 1 return -1 immediately.
 *  - Sort connections by cost (index 2).
 *  - For each connection call uf.union(connection[0]-1, connection[1]-1); on success add connection[2] to result.
 *  - Return result once uf.components == 1; if the loop ends without that return -1.
 * Time: O(E log E), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Fewer than n - 1 connections means -1 immediately (cannot connect).
 *  - Connections are bidirectional, 1-indexed cities.
 *  - Graph may still be disconnected even with enough edges - check components == 1.
 *  - Parallel and repeated edges are fine.
 */
public class MinCostConnectCities {
    public int minimumCost(int n, int[][] connections) {
        // Check edge case, we need at least n - 1 connections to
        // connect all cities
        if (connections.length < n - 1) {
            return -1;
        }
        // We need to first sort by the cost to ensure every time we join
        // we are picking the minimum cost (Greedy Approach)
        Arrays.sort(connections, Comparator.comparingInt(a -> a[2]));

        int result = 0;

        UnionFind uf = new UnionFind(n);

        // Since the connections are sorted with cost from min to max
        // Every single time if we found we can union one connection,
        // we add that optimal cost to our totalCost
        // Whenever there is only one component left, a.k.a all cities are connected.
        // then we are done, just return the totalCost.
        for (int[] connection : connections) {
            // Remember to subtract 1 since the cities are 1-indexed while our
            // Uf class is 0-indexed.
            if (uf.union(connection[0]-1, connection[1]-1)) {
                result += connection[2];
            }

            if (uf.components == 1) return result;
        }

        return -1;
    }

    static class UnionFind {
        int[] parent;
        int[] rank;
        int components;

        public UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            this.components = n ;
            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
            }
        }

        public boolean union(int x, int y) {
            int xRank = find(x), yRank = find(y);
            if (xRank == yRank) {
                return false;
            } else if (rank[xRank] < rank[yRank]) {
                parent[xRank] = yRank;
            } else if (rank[xRank] > rank[yRank]) {
                parent[yRank] = xRank;
            } else {
                parent[yRank] = xRank;
                rank[xRank]++;
            }
            components--;
            return true;
        }

        public int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
    }
}
