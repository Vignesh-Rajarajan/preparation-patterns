package patterns.backtracking.gridsearch;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Problem: Print all paths (as U/D/L/R strings) from the top-left to the bottom-right of a binary matrix moving only through 1-cells.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all strings of moves U/D/L/R of length up to n * m - 1 (4^(n*m) strings).
 *  - Simulate each from (0, 0).
 *  - Keep strings that stay inside the grid, only use 1-cells, never revisit a cell and end at (n-1, m-1).
 * Time: O(4^(n*m) * n * m), Space: O(n * m)
 * Why not enough: it simulates invalid move strings to completion; DFS abandons a path the moment it hits a wall, a 0-cell or a visited cell.
 *
 * Approach 2: DFS Backtracking
 * Algorithm:
 *  - Return an empty result if the matrix is empty or mat[0][0] == 0; create the visited array.
 *  - In recursionHelper, return if the cell is out of bounds, blocked or visited; add sb to result at the bottom-right cell.
 *  - Mark visited[i][j] and try Up, Left, Down, Right: append the direction char, recurse, then deleteCharAt the last char.
 *  - Unmark visited[i][j]; finally sort result lexicographically.
 * Time: O(4^(n*m)), Space: O(n * m)
 *
 * Follow-ups / Watch out:
 *  - Start or destination cell equal to 0, or an empty matrix: return an empty list.
 *  - With only right/down moves the visited array is unnecessary and count is C(n+m-2, n-1) in the open grid.
 *  - Paths may revisit cells only if unmarked after returning; forgetting the unmark is the classic bug.
 *  - Shortest path only: BFS instead of DFS.
 */
public class PrintMatrixPath {

    public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
        ArrayList<String> result = new ArrayList<>();

        // Check if the matrix is empty or the starting cell is blocked
        if (mat == null || mat.isEmpty() || mat.get(0).isEmpty() || mat.get(0).get(0) == 0) {
            return result;
        }

        // Initialize visited array
        boolean[][] visited = new boolean[mat.size()][mat.get(0).size()];

        // Start recursion from the top-left corner (0, 0)
        recursionHelper(mat, 0, 0, result, new StringBuilder(), visited);
        Collections.sort(result);
        return result;
    }

    public void recursionHelper(ArrayList<ArrayList<Integer>> mat, int i, int j, ArrayList<String> result,
                                StringBuilder sb, boolean[][] visited) {
        // Check if the current cell is out of bounds, blocked, or already visited
        if (i < 0 || i >= mat.size() || j < 0 || j >= mat.get(0).size() || mat.get(i).get(j) == 0 || visited[i][j]) {
            return;
        }

        // If we reach the bottom-right corner, add the path to the result
        if (i == mat.size() - 1 && j == mat.get(0).size() - 1) {
            result.add(sb.toString());
            return;
        }

        // Mark the current cell as visited
        visited[i][j] = true;

        if (i - 1 >= 0 && mat.get(i - 1).get(j) == 1) { // Up
            sb.append("U");
            recursionHelper(mat, i - 1, j, result, sb, visited);
            sb.deleteCharAt(sb.length() - 1); // Backtrack
        }

        if (j - 1 >= 0 && mat.get(i).get(j - 1) == 1) { // Left
            sb.append("L");
            recursionHelper(mat, i, j - 1, result, sb, visited);
            sb.deleteCharAt(sb.length() - 1); // Backtrack
        }

        if (i + 1 < mat.size() && mat.get(i + 1).get(j) == 1) { // Down
            sb.append("D");
            recursionHelper(mat, i + 1, j, result, sb, visited);
            sb.deleteCharAt(sb.length() - 1); // Backtrack
        }

        // Explore all four directions: Right, Down, Left, Up
        if (j + 1 < mat.get(0).size() && mat.get(i).get(j + 1) == 1) { // Right
            sb.append("R");
            recursionHelper(mat, i, j + 1, result, sb, visited);
            sb.deleteCharAt(sb.length() - 1); // Backtrack
        }
        // Unmark the current cell to allow other paths to explore it
        visited[i][j] = false;
    }
}
