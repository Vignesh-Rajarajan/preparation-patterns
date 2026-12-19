package patterns.graphs.dfscomponents;

// https://leetcode.com/problems/flood-fill/
/**
 * https://leetcode.com/problems/flood-fill/
 * Problem: Starting at (sr, sc), recolor all 4-directionally connected cells having the same colour with the new colour.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Repeatedly scan the whole image.
 *  - In each pass, recolor any cell with the original colour that is adjacent to an already recolored cell.
 *  - Stop when a full pass changes nothing.
 * Time: O((m*n)^2) worst case, Space: O(1)
 * Why not enough: many full passes are needed for a snake-like region; one DFS/BFS from the start touches each cell once.
 *
 * Approach 2: Recursive DFS
 * Algorithm:
 *  - Remember parentColor = image[sr][sc] and create a vis matrix.
 *  - In helper(), return if out of bounds, already visited, or image[sr][sc] != parentColor.
 *  - Otherwise set image[sr][sc] = targetColor and mark vis.
 *  - Recurse into the up, down, left and right neighbours; return image.
 * Time: O(m*n), Space: O(m*n)
 *
 * Follow-ups / Watch out:
 *  - If the new colour equals the original colour, return immediately - otherwise the naive version loops forever (the vis matrix here also protects against it).
 *  - Only 4-directional connectivity; confirm whether diagonals count.
 *  - Deep recursion on a large uniform image can overflow the stack - use BFS or an explicit stack.
 *  - The image can be modified in place instead of using a visited matrix.
 */
public class FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean[][] vis = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, vis, image[sr][sc]);
        return image;
    }

    public void helper(int[][] image, int sr, int sc, int targetColor, boolean[][] vis, int parentColor) {
        if (sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || vis[sr][sc] || image[sr][sc] != parentColor) {
            return;
        }
        image[sr][sc] = targetColor;
        vis[sr][sc] = true;
        helper(image, sr - 1, sc, targetColor, vis, parentColor);
        helper(image, sr + 1, sc, targetColor, vis, parentColor);
        helper(image, sr, sc - 1, targetColor, vis, parentColor);
        helper(image, sr, sc + 1, targetColor, vis, parentColor);

    }
}
