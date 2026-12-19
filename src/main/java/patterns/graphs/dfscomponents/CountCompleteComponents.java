package patterns.graphs.dfscomponents;

//https://leetcode.com/problems/count-the-number-of-complete-components/
/**
 * https://leetcode.com/problems/count-the-number-of-complete-components/
 * Problem: Count connected components in which every pair of vertices is directly connected.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find every connected component with a DFS/BFS over an adjacency list.
 *  - For each component collect its vertex count v and sum the degrees of its vertices.
 *  - The component is complete if degreeSum / 2 == v * (v - 1) / 2 (or every vertex has degree v - 1).
 * Time: O(n + e), Space: O(n + e)
 * Why not enough: not worse in complexity, but needs an adjacency list and per-component bookkeeping; this file shows the Union Find alternative.
 *
 * Approach 2: Union Find with node/edge counts
 * Algorithm:
 *  - Create UnionFind(n) tracking nodeCount[] and edgeCount[] per root.
 *  - For each edge, union(edge[0], edge[1]); a merge sums counts and adds 1 edge, an edge inside a component only increments edgeCount[root].
 *  - Loop over all i; for roots (parent[i] == i) read v = nodeCount[i] and e = edgeCount[i].
 *  - If e == v * (v - 1) / 2 the component is complete, so increment count.
 * Time: O(n + e * alpha(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - A single isolated vertex is a complete component (0 edges == 1 * 0 / 2).
 *  - Watch out for duplicate edges - they would break the edge count formula.
 *  - Use long for v * (v - 1) / 2 when n is large to avoid overflow.
 *  - Edges are counted per root, so count them after all unions or on the final root.
 */
public class CountCompleteComponents {
    public int countCompleteComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);

        for (int[] edge : edges) {
            uf.union(edge[0], edge[1]);
        }

        int count = 0;
        // Iterate through all nodes to find the roots (representatives)
        for (int i = 0; i < n; i++) {
            if (uf.parent[i] == i) { // Found a root of a component
                int v = uf.nodeCount[i];
                int e = uf.edgeCount[i];

                // Mathematical property of a complete graph:
                // Edges = V * (V - 1) / 2
                if (e == v * (v - 1) / 2) {
                    count++;
                }
            }
        }
        return count;
    }

    class UnionFind {
        int[] parent;
        int[] rank;
        int[] nodeCount; // Track number of nodes in this component
        int[] edgeCount; // Track number of edges in this component

        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            nodeCount = new int[size];
            edgeCount = new int[size];

            for (int i = 0; i < size; i++) {
                parent[i] = i;
                nodeCount[i] = 1; // Each node starts as a component of size 1
                edgeCount[i] = 0; // Each node starts with 0 edges
            }
        }

        public int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            // Case 1: They are already in the same component
            if (rootX == rootY) {
                // Node Count = unchanged
                //Edge Count = edges + 1  ← Still count the edge even though it's internal to component
                edgeCount[rootX]++;
                return false;
            }

            // Case 2: We need to merge two different components
            // We add +1 to edges to account for the edge connecting x and y
            //Step 1: Union(0, 1)
            //Component 0: nodes=2, edges=1
            //  0
            //  |
            //  1
            //
            //Step 2: Union(1, 2)
            //Component 0: nodes=3, edges=2
            //  0
            //  |\
            //  1 2
            //
            //Step 3: Union(0, 2)  ← Already in same component!
            //Component 0: nodes=3, edges=3  ← Complete triangle
            //  0
            //  /\
            // 1--2
            if (rank[rootX] < rank[rootY]) {
                //New Node Count = countX + countY
                //New Edge Count = edgesX + edgesY + 1  ← The +1 is for the NEW edge connecting them
                parent[rootX] = rootY;
                nodeCount[rootY] += nodeCount[rootX];
                edgeCount[rootY] += edgeCount[rootX] + 1;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
                nodeCount[rootX] += nodeCount[rootY];
                edgeCount[rootX] += edgeCount[rootY] + 1;
            } else {
                parent[rootY] = rootX;
                nodeCount[rootX] += nodeCount[rootY];
                edgeCount[rootX] += edgeCount[rootY] + 1;
                rank[rootX]++;
            }
            return true;
        }
    }
}
