package patterns.graphs.unionfind;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//https://leetcode.com/problems/graph-valid-tree/
/**
 * https://leetcode.com/problems/graph-valid-tree/
 * Problem: Check whether n nodes and the given undirected edges form a valid tree (connected and acyclic).
 *
 * Method: validTreeUF()
 *   Brute force idea: For every edge, run a DFS on the edges added so far to see if its endpoints are already connected (cycle), and finally check connectivity.
 *   Brute force: Time: O(E * (n + E)), Space: O(n + E)
 * Approach 1: Union Find
 * Algorithm:
 *  - Create UnionFind(n) with count = n.
 *  - For each edge, if uf.find(p) == uf.find(q) a cycle exists, return false.
 *  - Otherwise uf.union(p, q).
 *  - Return uf.count == 1 (all nodes connected).
 * Time: O(E * alpha(n)), Space: O(n)
 *
 * Method: validTree()
 * Approach 2: DFS
 * Algorithm:
 *  - Return false if edges.length > n - 1; build the undirected adj list.
 *  - Run dfs(0, -1, visit, adj) which returns false when it re-visits a node (cycle), skipping the parent.
 *  - Return visit.size() == n to ensure the graph is connected.
 * Time: O(n + E), Space: O(n + E)
 *
 * Follow-ups / Watch out:
 *  - A valid tree needs exactly n - 1 edges - a quick early check before any traversal.
 *  - Both conditions are needed: connected and acyclic (n - 1 edges plus connected implies acyclic).
 *  - In the undirected DFS skip the parent to avoid false cycle reports.
 *  - Directed version (is this a rooted tree?) needs in-degree checks.
 */
public class GraphValidTree {

    public boolean validTreeUF(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        int M = edges.length;
        for (int[] edge : edges) {
            int p = edge[0], q = edge[1];
            if (uf.find(p) == uf.find(q)) {
                return false;
            }
            uf.union(p, q);
        }

        return uf.count == 1;
    }

    public boolean validTree(int n, int[][] edges) {
        if (edges.length > n - 1) {
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Set<Integer> visit = new HashSet<>();
        if (!dfs(0, -1, visit, adj)) {
            return false;
        }

        return visit.size() == n;
    }

    private boolean dfs(int node, int parent, Set<Integer> visit, List<List<Integer>> adj) {
        if (visit.contains(node)) {
            return false;
        }

        visit.add(node);
        for (int nei : adj.get(node)) {
            if (nei == parent) {
                continue;
            }
            if (!dfs(nei, node, visit, adj)) {
                return false;
            }
        }
        return true;
    }

    static class UnionFind {
        int[] parent;
        int[] rank;
        int count;

        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            count = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int n) {
            if (parent[n] == n) return n;
            parent[n] = find(parent[n]);
            return parent[n];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY) return;

            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootY] > rank[rootX]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            count--;
        }

        public int getCount() {
            return count;
        }
    }
}
