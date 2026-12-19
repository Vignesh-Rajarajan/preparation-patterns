package patterns.graphs;

/**
 * https://leetcode.com/problems/is-graph-bipartite/
 * https://youtu.be/mev55LTubBY
 */
/**
 * Problem: Determine whether an undirected graph is bipartite (2-colorable).
 * Link: https://leetcode.com/problems/is-graph-bipartite/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every possible assignment of the n nodes into two groups (2^n assignments).
 *  - For each assignment verify that no edge has both endpoints in the same group.
 *  - Return true if some assignment is valid.
 * Time: O(2^n * E), Space: O(n)
 * Why not enough: exponential; 2-coloring forces each node colour from its neighbour so one traversal suffices.
 *
 * Approach 2: DFS 2-coloring
 * Algorithm:
 *  - Keep color[n] where 0 = uncolored, 1 and -1 are the two colors.
 *  - For each uncolored node i, call dfs(graph, color, i, 1).
 *  - In dfs, color node i with c and loop over each neighbour nei.
 *  - If color[nei] == c, return false; if uncolored, recurse with -c and propagate failure.
 *  - Return true if every component is colored without conflict.
 * Time: O(V + E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Graph may be disconnected, so start a colouring from every uncoloured node (already done in the outer loop).
 *  - Equivalent condition: the graph has no odd length cycle.
 *  - Deep recursion on a long path can overflow the stack; BFS or iterative DFS is an alternative.
 *  - Self loops make the graph non-bipartite (the colour check catches them).
 */
public class GraphBiPartite {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n]; // Map node i -> odd=1, even=-1

        for (int i = 0; i < n; i++) {
            if (color[i] == 0 && !dfs(graph,color, i, 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int[][] graph,int[] color, int i, int c) {
        color[i] = c;
        for (int nei : graph[i]) {
            if (color[nei] == c) {
                return false;
            }
            if (color[nei] == 0 && !dfs(graph,color, nei, -c)) {
                return false;
            }
        }
        return true;
    }
}