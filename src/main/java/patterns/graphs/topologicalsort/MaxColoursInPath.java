package patterns.graphs.topologicalsort;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//https://leetcode.com/problems/largest-color-value-in-a-directed-graph/
/**
 * https://leetcode.com/problems/largest-color-value-in-a-directed-graph/
 * Problem: Find the largest count of a single colour on any path in a directed graph, or -1 if it has a cycle.
 *
 * Method: largestPathValueTopologicalSort()
 *   Brute force idea: Enumerate every path in the DAG (DFS) and count colour frequencies on each, taking the maximum.
 *   Brute force: Time: exponential, Space: O(V)
 * Approach 1: Topological Sort (Kahn's BFS) with colour counts
 * Algorithm:
 *  - Build adj and indegree; count[node][26] stores the max colour frequencies along paths ending at node.
 *  - Enqueue all nodes with indegree 0.
 *  - Poll node, increment count[node][colorIndex], update res, and for each nei set count[nei][c] = max(count[nei][c], count[node][c]).
 *  - Decrement indegree[nei] and enqueue at 0; return res if visit == n, else -1.
 * Time: O(26 * (V + E)), Space: O(26 * V)
 *
 * Method: largestPathValueDFS()
 * Approach 2: DFS with cycle detection and memoization
 * Algorithm:
 *  - Use visit[] (memo) and path[] (current recursion stack).
 *  - dfs returns MAX_VALUE if path[node] is true (cycle) and 0 if already visited.
 *  - Set count[node][colorIndex] = 1 and for each nei merge count[node][c] = max(count[node][c], (c == colorIndex ? 1 : 0) + count[nei][c]).
 *  - After all nodes, take the max of count[i][c]; return -1 on cycle.
 * Time: O(26 * (V + E)), Space: O(26 * V)
 *
 * Follow-ups / Watch out:
 *  - Any cycle means the answer is -1 (path length would be infinite), even if it is in a separate component.
 *  - count[node][26] arrays are needed - tracking only the best single colour per node loses information.
 *  - Graph may be disconnected; start from all zero in-degree nodes.
 *  - Answer is the maximum frequency of one colour over all paths, not path length.
 */
public class MaxColoursInPath {
    private int n;
    private List<Integer>[] adj;
    private boolean[] visit, path;
    private int[][] count;

    public int largestPathValueTopologicalSort(String colors, int[][] edges) {
        int n = colors.length();
        List<Integer>[] adj = new ArrayList[n];
        int[] indegree = new int[n];
        int[][] count = new int[n][26];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            adj[edge[0]].add(edge[1]);
            indegree[edge[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int visit = 0, res = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            visit++;
            int colorIndex = colors.charAt(node) - 'a';
            count[node][colorIndex]++;
            res = Math.max(res, count[node][colorIndex]);

            for (int nei : adj[node]) {
                for (int c = 0; c < 26; c++) {
                    count[nei][c] = Math.max(count[nei][c], count[node][c]);
                }
                if (--indegree[nei] == 0) {
                    q.add(nei);
                }
            }
        }

        return visit == n ? res : -1;
    }

    public int largestPathValueDFS(String colors, int[][] edges) {
        this.n = colors.length();
        this.adj = new ArrayList[n];
        this.visit = new boolean[n];
        this.path = new boolean[n];
        this.count = new int[n][26];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            adj[edge[0]].add(edge[1]);
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            if (dfs(i, colors) == Integer.MAX_VALUE) return -1;
            for (int c = 0; c < 26; c++) {
                res = Math.max(res, count[i][c]);
            }
        }
        return res;
    }

    private int dfs(int node, String colors) {
        if (path[node]) return Integer.MAX_VALUE;
        if (visit[node]) return 0;

        visit[node] = true;
        path[node] = true;
        int colorIndex = colors.charAt(node) - 'a';
        count[node][colorIndex] = 1;

        for (int nei : adj[node]) {
            if (dfs(nei, colors) == Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            for (int c = 0; c < 26; c++) {
                count[node][c] = Math.max(
                        count[node][c],
                        (c == colorIndex ? 1 : 0) + count[nei][c]
                );
            }
        }

        path[node] = false;
        return 0;
    }
}
