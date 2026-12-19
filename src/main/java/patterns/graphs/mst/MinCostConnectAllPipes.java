package patterns.graphs.mst;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Problem: Supply water to n houses with minimum cost by either digging a well in a house or laying pipes between houses.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each house decide to build a well or connect via pipes, trying all 2^n well subsets.
 *  - For each subset compute the cheapest way to connect the remaining houses to the wells.
 *  - Return the minimum total cost.
 * Time: O(2^n * P log P), Space: O(n + P)
 * Why not enough: exponential; modelling wells as edges from a virtual node 0 turns it into a plain MST.
 *
 * Approach 2: Kruskal's MST with virtual node 0
 * Algorithm:
 *  - Add an edge {0, i + 1, wells[i]} for every house so wells become normal edges to a virtual node 0.
 *  - Add all pipes to edges and sort them by cost (index 2).
 *  - For each edge, skip it if uf.find(x) == uf.find(y).
 *  - Otherwise uf.union(x, y) and add edge[2] to res; return res.
 * Time: O((n + P) log(n + P)), Space: O(n + P)
 *
 * Follow-ups / Watch out:
 *  - The virtual node trick: a well in house i is an edge (0, i) with the well cost.
 *  - At least one well must exist, which is guaranteed because the virtual node must connect to the tree.
 *  - Pipes are bidirectional and may have duplicate pairs.
 *  - With one house the answer is just its well cost.
 */
public class MinCostConnectAllPipes {

    /**
     * I take it this way:
     * We cannot build any well.
     * There is one and only one hidding well in my house (house 0).
     * The cost to lay pipe between house[i] and my house is wells[i].
     * In order to supply water to the whole village,
     * we need to make the village a connected graph.
     */
    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        UnionFind uf = new UnionFind(n + 1);

        List<int[]> edges = new ArrayList<>();
        // build an imaginary edge between node 0 to all other houses so that
        // even the wells are converted into edges. Now it's a proper MST problem
        for (int i = 0; i < n; i++) {
            edges.add(new int[]{0, i + 1, wells[i]});
        }

        Collections.addAll(edges, pipes);

        /// Sort edges in increasing order of edge value
        edges.sort(Comparator.comparingInt(a -> a[2]));

        int res = 0;
        for (int[] edge : edges) {
            int x = edge[0], y = edge[1];
            if (uf.find(x) == uf.find(y)) {
                continue;
            }
            uf.union(x, y);
            res += edge[2];
        }

        return res;
    }

    static class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int n) {
            if (parent[n] == n) return n;
            parent[n] = find(parent[n]);
            return parent[n];
        }

        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            /// same root - no need to merge (since both are part of same tree)
            if (rootX == rootY) return false;

            /// merge if they have different root
            if (parent[rootX] > parent[rootY]) {
                parent[rootY] = rootX;
            } else if (parent[rootX] < parent[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            return true;
        }
    }
}