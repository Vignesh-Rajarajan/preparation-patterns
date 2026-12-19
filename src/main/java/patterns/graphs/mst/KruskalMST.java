package patterns.graphs.mst;

import patterns.graphs.unionfind.DisjointSetByRank;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Problem: Build the minimum spanning tree of a weighted undirected graph and report its edges and total weight.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all subsets of n - 1 edges.
 *  - Keep subsets that connect all vertices without cycles.
 *  - Return the one with minimum total weight.
 * Time: O(C(E, n-1) * n), Space: O(n)
 * Why not enough: combinatorial; sorting edges and skipping cycle-forming ones gives the MST greedily.
 *
 * Approach 2: Kruskal's with Union Find
 * Algorithm:
 *  - Copy graph into the edges list and sort it by weight (index 2).
 *  - Create DisjointSetByRank ds of size n.
 *  - For each edge {u, v, w}, if ds.findParent(u) != ds.findParent(v) call ds.union(u, v).
 *  - Add the edge to mst and w to sum; return mst as an array.
 * Time: O(E log E), Space: O(V + E)
 *
 * Follow-ups / Watch out:
 *  - Disconnected graph yields a minimum spanning forest, not a tree - check for n - 1 edges.
 *  - Ties in weights can give different but equally valid MSTs.
 *  - The MST is unique if all edge weights are distinct.
 *  - Directed graph: this does not apply (needs Chu-Liu/Edmonds minimum arborescence).
 *  - Kruskal's suits sparse graphs, Prim's suits dense graphs.
 */
public class KruskalMST {

    public static void main(String[] args) {
        KruskalMST kruskalMST = new KruskalMST();
        int[][] graph = new int[][]{
                {0, 3, 6},
                {0, 1, 2},
                {3, 1, 8},
                {1, 4, 5},
                {1, 2, 3},
                {4, 2, 7}
        };
        int[][] mst = kruskalMST.kruskalMST(graph, 5);
        for (int[] edge : mst) {
            System.out.println(edge[0] + " -> " + edge[1] + " : " + edge[2]);
        }
    }

    public int[][] kruskalMST(int[][] graph, int n) {
        List<int[]> edges = new ArrayList<>();
        for (int[] e : graph) {
            edges.add(new int[]{e[0], e[1], e[2]});
        }
        edges.sort(Comparator.comparingInt(a -> a[2]));

        DisjointSetByRank ds = new DisjointSetByRank(n);
        List<int[]> mst = new ArrayList<>();
        int sum = 0;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            if (ds.findParent(u) != ds.findParent(v)) {
                ds.union(u, v);
                mst.add(new int[]{u, v, w});
                sum += w;
            }
        }
        System.out.println("Sum of MST: " + sum);
        return mst.toArray(new int[0][]);

    }
}