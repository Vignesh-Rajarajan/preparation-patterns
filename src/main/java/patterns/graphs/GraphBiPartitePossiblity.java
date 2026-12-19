package patterns.graphs;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/possible-bipartition
 * https://youtu.be/KG5YFfR0j8A
 */
/**
 * Problem: Split N people into two groups so that no pair in dislikes ends up in the same group.
 * Link: https://leetcode.com/problems/possible-bipartition
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all 2^N ways to split the people into two groups.
 *  - For each split check every dislike pair is separated.
 *  - Return true if some split works.
 * Time: O(2^N * E), Space: O(N)
 * Why not enough: exponential; colouring each connected component alternately decides it in linear time.
 *
 * Approach 2: DFS 2-coloring
 * Algorithm:
 *  - Build an undirected adjacency list graph from dislikes.
 *  - Keep Integer[] colors (null = uncolored); for each uncolored i in 1..N call dfs(graph, colors, i, 1).
 *  - In dfs, set colors[currNode] = currColor and visit each adjacentNode.
 *  - If adjacentNode is uncolored, recurse with currColor * -1; fail if that returns false.
 *  - If colors[adjacentNode] == currColor, return false (conflict).
 * Time: O(N + E), Space: O(N + E)
 *
 * Follow-ups / Watch out:
 *  - People are 1-indexed, so size the arrays N + 1.
 *  - The graph can be disconnected, so loop over all people as start nodes.
 *  - Dislike edges are undirected; add both directions.
 *  - Union Find with a dummy opposite node per person is another valid approach.
 */
public class GraphBiPartitePossiblity {
    public boolean possibleBipartition(int N, int[][] dislikes) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] dislike : dislikes) {
            graph.get(dislike[0]).add(dislike[1]);
            graph.get(dislike[1]).add(dislike[0]);
        }

        Integer[] colors = new Integer[N + 1];
        for (int i = 1; i <= N; i++) {
            if (colors[i] == null && !dfs(graph, colors, i, 1)) return false;
        }
        return true;
    }

    private boolean dfs(List<List<Integer>> graph, Integer[] colors, int currNode, int currColor) {
        colors[currNode] = currColor;
        // Color all uncolored adjacent nodes.
        for (Integer adjacentNode : graph.get(currNode)) {
            if (colors[adjacentNode] == null && (!dfs(graph, colors, adjacentNode, currColor * -1))) {
                return false;
            }
            if (colors[adjacentNode] == currColor) {
                return false;
            }
        }
        return true;
    }
}
