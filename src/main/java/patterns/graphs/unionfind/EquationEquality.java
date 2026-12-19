package patterns.graphs.unionfind;


/**
 * tricky UF
 *
 * https://leetcode.com/problems/satisfiability-of-equality-equations/
 * <p>
 * Intuition:
 * We have 26 nodes in the graph.
 * All "==" equations actually represent the connection in the graph.
 * The connected nodes should be in the same color/union/set.
 * <p>
 * Then we check all inequations.
 * Two inequal nodes should be in the different color/union/set.
 * <p>
 * Explanation
 * We can solve this problem by DFS or Union Find.
 * <p>
 * Firt pass all "==" equations.
 * Union equal letters together
 * Now we know which letters must equal to the others.
 * <p>
 * Second pass all "!=" inequations,
 * Check if there are any contradict happens.
 */
/**
 * https://leetcode.com/problems/satisfiability-of-equality-equations/
 * Problem: Check whether variable equations of the form "a==b" and "a!=b" can all be satisfied.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try all 2^26 groupings / assignments of values to the letters.
 *  - Check every equation against the assignment.
 *  - Return true if one assignment satisfies all of them.
 * Time: exponential, Space: O(1)
 * Why not enough: exponential; unioning the == letters and checking != afterwards is near linear.
 *
 * Approach 2: Union Find
 * Algorithm:
 *  - Create UnionFind(26), one node per lowercase letter.
 *  - First pass: for each "==" equation union equation.charAt(0) - 'a' with equation.charAt(3) - 'a'.
 *  - Second pass: for each "!=" equation check uf.isSameComponent of its two letters.
 *  - If they are in the same component return false; otherwise return true at the end.
 * Time: O(n * alpha(26)), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Process all '==' first; checking '!=' in the same pass gives wrong answers.
 *  - 'a!=a' is always unsatisfiable.
 *  - Only 26 lowercase letters - use an array of size 26 instead of a hash map.
 *  - Variants with multi-character variables or numeric constants need a map-based DSU.
 */
public class EquationEquality {

    public boolean equationsPossible(String[] equations) {

        UnionFind uf = new UnionFind(26);

        for (String equation : equations) {
            if (equation.charAt(1) == '=' && equation.charAt(2) == '=') {
                uf.union(equation.charAt(0) - 'a', equation.charAt(3) - 'a');
            }
        }

        for (String equation : equations) {
            if (equation.charAt(1) == '!') {
                if (uf.isSameComponent(equation.charAt(0) - 'a', equation.charAt(3) - 'a')) {
                    return false;
                }
            }
        }

        return true;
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

        public boolean isSameComponent(int p, int q) {
            return find(p) == find(q);
        }
    }
}