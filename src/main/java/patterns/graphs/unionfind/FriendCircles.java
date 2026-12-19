package patterns.graphs.unionfind;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/number-of-provinces/
/**
 * https://leetcode.com/problems/number-of-provinces/
 * Problem: Count the number of provinces (connected groups of cities) from an adjacency matrix isConnected.
 *
 * Method: findCircleNumDFS()
 *   Brute force idea: Repeatedly merge circles: for every pair of cities that are directly connected, relabel the whole circle of one with the other's label.
 *   Brute force: Time: O(n^3), Space: O(n)
 * Approach 1: DFS
 * Algorithm:
 *  - Build adjList from every isConnected[i][j] == 1 with i != j.
 *  - For each i, if !visited[i], increment count and call dfs(adjList, i, visited).
 *  - dfs marks v as visited and recurses into unvisited neighbours.
 * Time: O(n^2), Space: O(n^2)
 *
 * Method: findCircleNum()
 * Approach 2: Union Find
 * Algorithm:
 *  - Create UnionFind(M.length) with count = n.
 *  - For every M[i][j] == 1 call uf.union(i, j); a successful merge decrements count.
 *  - Return uf.getCount().
 * Time: O(n^2 * alpha(n)) (O(n^2 * n) here as find has no path compression), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - isConnected is symmetric with 1s on the diagonal - skip i == j.
 *  - With an edge list instead of a matrix, Union Find or DFS runs in O(n + E).
 *  - Provinces equal connected components; dense matrix input makes the O(n^2) read unavoidable.
 *  - The Union Find here has no path compression - mention adding it (and union by rank) for near O(1) operations.
 */
public class FriendCircles {
    public int findCircleNumDFS(int[][] isConnected) {
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < isConnected.length; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < isConnected.length; i++) {
            for (int j = 0; j < isConnected[i].length; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }

        int count = 0;
        boolean[] visited = new boolean[isConnected.length];
        for (int i = 0; i < isConnected.length; i++) {
            if (!visited[i]) {
                count++;
                dfs(adjList, i, visited);
            }
        }
        return count;
    }

    public void dfs(List<List<Integer>> adjList, int v, boolean[] visited) {
        visited[v] = true;
        for (Integer adj : adjList.get(v)) {
            if (!visited[adj]) {
                dfs(adjList, adj, visited);
            }
        }
    }

    public int findCircleNum(int[][] M) {
        UnionFind uf = new UnionFind(M.length);
        for (int i = 0; i < M.length; i++) {
            for (int j = 0; j < M[0].length; j++) {
                if (M[i][j] == 1) {
                    uf.union(i, j);
                }
            }
        }
        return uf.getCount();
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

        public int find(int node) {
            while (node != parent[node]) {
                node = parent[node];
            }
            return node;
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
