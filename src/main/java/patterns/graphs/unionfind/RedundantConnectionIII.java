package patterns.graphs.unionfind;

//https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/
/**
 * https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/
 * Problem: Remove the maximum number of edges so that both Alice and Bob can still traverse the whole graph.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try removing every subset of edges.
 *  - For each subset check with a DFS that Alice (types 1 and 3) and Bob (types 2 and 3) can each traverse the whole graph.
 *  - Keep the largest valid subset.
 * Time: O(2^E * (n + E)), Space: O(n + E)
 * Why not enough: exponential; shared edges first plus a spanning forest per person is greedy-optimal.
 *
 * Approach 2: Union Find with two DSUs
 * Algorithm:
 *  - Create separate DSU objects alice and bob.
 *  - First process type 3 (shared) edges, unioning in both and counting the edge as used if either union succeeds.
 *  - Then process type 1 edges for alice and type 2 edges for bob, adding each successful union to cnt.
 *  - If both alice.isConnected() and bob.isConnected() return edges.length - cnt, else -1.
 * Time: O(E * alpha(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Always process type 3 edges first because they serve both users with one edge.
 *  - If either Alice's or Bob's graph is disconnected return -1.
 *  - Answer is total edges minus edges actually used in both spanning trees.
 *  - Edge types 1/2/3 mean Alice-only, Bob-only, both.
 */
public class RedundantConnectionIII {

    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU alice = new DSU(n), bob = new DSU(n);
        int cnt = 0;

        for (int[] edge : edges) {
            if (edge[0] == 3) {
                // this | is because we return 1 if union is successful else 0
                // so if any of them is successful we can count this edge as used
                cnt += (alice.union(edge[1], edge[2]) | bob.union(edge[1], edge[2]));
            }
        }

        for (int[] edge : edges) {
            if (edge[0] == 1) {
                cnt += alice.union(edge[1], edge[2]);
            } else if (edge[0] == 2) {
                cnt += bob.union(edge[1], edge[2]);
            }
        }

        if (alice.isConnected() && bob.isConnected()) {
            return edges.length - cnt;
        }
        return -1;
    }

    class DSU {
        private int[] parent, size;
        private int n;

        public DSU(int n) {
            this.n = n;
            parent = new int[n + 1];
            size = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        public int union(int u, int v) {
            int pu = find(u), pv = find(v);
            if (pu == pv) {
                return 0;
            }
            if (size[pu] < size[pv]) {
                int temp = pu;
                pu = pv;
                pv = temp;
            }
            size[pu] += size[pv];
            parent[pv] = pu;
            n--;
            return 1;
        }

        public boolean isConnected() {
            return n == 1;
        }
    }
}
