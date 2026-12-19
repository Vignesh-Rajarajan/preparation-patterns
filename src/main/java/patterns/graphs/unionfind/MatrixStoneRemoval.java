package patterns.graphs.unionfind;


import java.util.Arrays;

/**
 * https://leetcode.com/problems/most-stones-removed-with-same-row-or-column
 */
/**
 * https://leetcode.com/problems/most-stones-removed-with-same-row-or-column
 * Problem: Find the maximum number of stones that can be removed when a stone can go if another shares its row or column.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly scan all pairs of remaining stones.
 *  - If two stones share a row or column and one of them still has a partner, remove one of them.
 *  - Stop when no stone can be removed and return the removed count.
 * Time: O(n^3) or worse, Space: O(n)
 * Why not enough: the greedy order is hard to justify; the key insight is that each connected component keeps exactly one stone.
 *
 * Approach 2: Union Find (connected components)
 * Algorithm:
 *  - Create UnionFind(n) over the stone indices.
 *  - For every pair (i, j) sharing a row (stones[i][0]) or column (stones[i][1]) call uf.union(i, j).
 *  - Each connected component can be reduced to a single stone.
 *  - Return n - uf.components.
 * Time: O(n^2 * alpha(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The answer is n - number of components; the components are via shared rows/columns.
 *  - Pairwise union is O(n^2); union rows with columns (row i with column j + offset) to get O(n * alpha(n)).
 *  - Coordinates can be up to 1e4 - offset column indices to avoid clashes.
 *  - Stones in a component can be removed down to one, never to zero.
 */
public class MatrixStoneRemoval {
    public static void main(String[] args) {
        MatrixStoneRemoval matrixStoneRemoval = new MatrixStoneRemoval();
        int[][] stones = new int[][]{
                {0, 0},
                {0, 1},
                {1, 0},
                {1, 2},
                {2, 1},
                {2, 2}
        };
        System.out.println(matrixStoneRemoval.removeStones(stones));
    }
    public int removeStones(int[][] stones) {
        int n = stones.length;
        UnionFind uf = new UnionFind(n);
        for (int i = 0; i < stones.length; i++) {
            for (int j = i + 1; j < stones.length; j++) {
                // if any two points are on the same column or row, they are connected as a
                // edge.
                // find connected component, and remove all but one.
                // count the number of disjoint components.
                System.out.println(Arrays.toString(stones[i]) + " " + Arrays.toString(stones[j]));
                if (stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]) {
                    uf.union(i, j);
                }
            }
        }

        /**
         * For each island, there will be only 1 stone left after removing the stones on the same island.
         * So the left stone after removing all stones is equal to the number of islands,
         * and the maximum removed stone number (Note: maximum) will be equal to #stone - #islands.
         *
         * Why it is the maximum? Considering an island with connecting stone a-b-c.
         * If you remove a and c, the maximum count you can remove is 2.
         * However, if you remove 2 first, the remove count will be only 1.
         */
        return n - uf.components;
    }

    static class UnionFind {
        int[] parent;
        int[] rank;
        int components = 0;

        public UnionFind(int size) {
            parent = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
            rank = new int[size];
            this.components = size;
        }

        public int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        public boolean union(int x, int y) {
            int xRank = find(x), yRank = find(y);
            if (xRank == yRank) {
                return false;
            } else if (rank[xRank] < rank[yRank]) {
                parent[xRank] = yRank;
            } else if (rank[xRank] > rank[yRank]) {
                parent[yRank] = xRank;
            } else {
                parent[yRank] = xRank;
                rank[xRank]++;
            }
            components--;
            return true;

        }
    }
}
