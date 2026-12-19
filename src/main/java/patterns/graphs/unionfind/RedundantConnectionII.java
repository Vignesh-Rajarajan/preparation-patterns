package patterns.graphs.unionfind;


/**
 *
 There are 3 cases for Redundant Connection:

 case 1: two-parent problem such that an error node is with two parents

 1
 / \
 v   v
 2-->3     remove the second parentEdge of the node with two parents

 case 2: cyclic problem such that there is a cycle in the graph

 1
 / ^
 v   \
 2-->3     remove the edge that forms the cycle

 case 3: two-parent and cyclic problem

 1
 / ^
 v   \
 2-->3 <- 4     remove [2, 3] (to explain)

 Explanation for case 3:
 We do union only if it is not the second parentEdge. Why?
 We assume we always remove the second parentEdge.
 If there is still cycle remained - that means we made the wrong choice, that is,
 we should remove the first parentEdge instead.

 If [[1, 2], [2, 3], [4, 3], [3, 1]], [2, 3] comes before [4, 3],
 we remove [4,3], then we union [1, 2], [2, 3], [3, 1], there is still cycle -- so we should remove [2, 3].

 If [[1, 2], [4, 3], [2, 3], [3, 1]], [4, 3] comes before [2, 3],
 we remove [2, 3], then we union [1, 2], [4, 3], [3, 1], there is not cycle -- so we should remove [2, 3].


 */
/**
 * https://leetcode.com/problems/redundant-connection-ii/
 * Problem: Find the edge to remove from a directed graph so it becomes a rooted tree.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each edge in reverse order, remove it from the graph.
 *  - Check whether the remaining graph is a rooted tree (one root, every other node has in-degree 1, all reachable, no cycle).
 *  - Return the first (latest) edge whose removal yields a valid rooted tree.
 * Time: O(n^2), Space: O(n)
 * Why not enough: O(n) check for each of n edges; Union Find with a two-parent detection solves it in one pass.
 *
 * Approach 2: Union Find with two-parent detection
 * Algorithm:
 *  - Scan edges filling parent[v] = u; if parent[v] is already set record edgeHasMultipleParent = i (the second parent edge).
 *  - Run UnionFind skipping edgeHasMultipleParent; the first failed union sets edgeMakesCycle.
 *  - If there is no node with two parents return edges[edgeMakesCycle].
 *  - If a cycle still exists, the first parent edge {parent[v], v} is the answer; otherwise return edges[edgeHasMultipleParent].
 * Time: O(n * alpha(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Three cases: a node with two parents (no cycle), a cycle only, or both.
 *  - When both exist, the right answer is the earlier of the two parent edges (the one that is in the cycle).
 *  - If several answers are valid return the one that appears last in the input.
 *  - The undirected version (Redundant Connection I) is a plain Union Find.
 */
public class RedundantConnectionII {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int numNodes = edges.length, edgeHasMultipleParent = -1, edgeMakesCycle = -1;
        int[] parent = new int[numNodes + 1];

        for (int i = 0; i < numNodes; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            if (parent[v] != 0) {

                /* Assume we removed the second edge. */
                edgeHasMultipleParent = i;
                break;
            } else
                parent[v] = u;
        }

        UnionFind uf = new UnionFind(numNodes + 1);
        for (int i = 0; i < numNodes; i++) {
            if (i == edgeHasMultipleParent) // without this condition it might give a cyclic condition
                continue;
            int u = edges[i][0];
            int v = edges[i][1];
            if (!uf.union(u, v)) {
                edgeMakesCycle = i;
                break;
            }
        }

        /* Handle with the cyclic problem only. */
        if (edgeHasMultipleParent == -1) {
            return edges[edgeMakesCycle];
        }

        /* Handle with the cyclic problem when we remove the wrong edge. */
        if (edgeMakesCycle != -1) {
            int v = edges[edgeHasMultipleParent][1];
            int u = parent[v];
            return new int[]{u, v};
        }

        /* CHandle with the cyclic problem when we remove the right edge. */
        return edges[edgeHasMultipleParent];
    }

    static class UnionFind {
        int[] parent;
        int[] rank;

        public UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];

            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
            }
        }

        public boolean union(int x, int y) {

            int parentX = find(x);
            int parentY = find(y);

            if (parentX == parentY) return false;

            if (rank[parentX] > rank[parentY]) {
                parent[parentY] = parentX;
            } else if (rank[parentY] > rank[parentX]) {
                parent[parentX] = parentY;
            } else {
                parent[parentY] = parentX;
                rank[parentX]++;
            }

            return true;
        }

        public int find(int x) {
            if (parent[x] == x) return x;

            parent[x] = find(parent[x]);
            return parent[x];
        }
    }
}
