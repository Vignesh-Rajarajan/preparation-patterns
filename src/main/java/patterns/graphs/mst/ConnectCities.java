package patterns.graphs.mst;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Input: N = 3, connections = [[1,2,5],[1,3,6],[2,3,1]]
 * Output: 6
 * Explanation:
 * Choosing any 2 edges will connect all cities so we choose the minimum 2.
 */
/**
 * Problem: Given N cities and weighted connections, find the minimum cost to connect all cities.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate every subset of connections that spans all N cities.
 *  - Check connectivity of each subset with a DFS.
 *  - Keep the cheapest connected subset.
 * Time: O(2^E * (N + E)), Space: O(N + E)
 * Why not enough: exponential; greedy edge picking by weight (Kruskal) is provably optimal.
 *
 * Approach 2: Kruskal's MST with Union Find
 * Algorithm:
 *  - Sort the connections list B by cost (index 2) in ascending order.
 *  - Create UnionSet(A) with parent[] and rank[] arrays.
 *  - For each row call us.union(row.get(0), row.get(1)).
 *  - If the union merges two different sets, add row.get(2) to result; return result.
 * Time: O(E log E), Space: O(N)
 *
 * Follow-ups / Watch out:
 *  - If the graph is disconnected there is no spanning tree - check that exactly N - 1 unions succeeded.
 *  - Cities are 1-indexed here; size parent arrays accordingly.
 *  - Parallel edges between the same cities are fine - the cheaper one wins after sorting.
 *  - Sorting dominates; for dense graphs Prim's is an alternative.
 */
public class ConnectCities {
    public int solve(int A, ArrayList<ArrayList<Integer>> B) {

        // greedy-ly we're looking from low-cost roads to minimise the cost
        B.sort((Comparator.comparingInt(a -> a.get(2))));

        UnionSet us = new UnionSet(A);
        int result = 0;
        for (List<Integer> row : B) {
            if (us.union(row.get(0), row.get(1))) {
                result += row.get(2);
            }
        }
        return result;
    }

    static class UnionSet {
        int[] parent;
        int[] rank;
        int count;

        public UnionSet(int n) {
            this.count = count;
            this.parent = new int[n + 1];
            this.rank = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                this.parent[i] = i;
                this.rank[i] = 1;
            }
        }

        public int find(int n) {
            if (parent[n] == n) return n;
            parent[n] = find(parent[n]);
            return parent[n];
        }

        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) return false;

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            count--;
            return true;
        }
    }
}
