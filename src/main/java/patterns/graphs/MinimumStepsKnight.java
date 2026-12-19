package patterns.graphs;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * https://www.geeksforgeeks.org/minimum-steps-reach-target-knight/
 * <p>
 * https://www.techiedelight.com/chess-knight-problem-find-shortest-path-source-destination/
 */
/**
 * Problem: Find the minimum number of knight moves to reach a target square.
 *
 * Method: minStepToReachTarget()
 * Brute Force (not implemented here):
 *  - Recursively try all 8 knight moves from the start, keeping track of steps.
 *  - Return the smallest step count that lands on the target.
 * Time: O(8^depth), Space: O(depth)
 * Why not enough: revisits the same squares; BFS with a visit matrix is O(N^2).
 * Approach 1: BFS on an N x N board
 * Algorithm:
 *  - Define the 8 knight moves in dx[] and dy[]; queue Cell(knightPos, 0) and mark visit[][].
 *  - Remove a cell; if it equals targetPos, return cell.steps.
 *  - For each of the 8 moves compute (x, y).
 *  - If isInside(x, y, N) and not visited, mark it and add Cell(x, y, cell.steps + 1).
 *  - Return Integer.MAX_VALUE if unreachable.
 * Time: O(N^2), Space: O(N^2)
 *
 * Method: minKnightMoves()
 * Brute Force (not implemented here):
 *  - Recursively try all 8 moves on an unbounded board with a depth limit.
 *  - Return the shortest depth that hits (x, y).
 * Time: O(8^depth), Space: O(depth)
 * Why not enough: no memoization; BFS with a seen set (or a DP with memo) is polynomial.
 * Approach 2: BFS on an infinite board restricted to the first quadrant
 * Algorithm:
 *  - Take x = abs(x), y = abs(y) by symmetry; return 2 for the special case (1, 1).
 *  - Start BFS from (0, 0) with a seen set of "x,y" strings.
 *  - Process the queue level by level, returning result when currPos equals (x, y).
 *  - For each of the 8 dirs add newX, newY if both are >= 0 and unseen.
 *  - Increment result after each level.
 * Time: O(x * y), Space: O(x * y)
 *
 * Follow-ups / Watch out:
 *  - Unreachable target on an N x N board returns Integer.MAX_VALUE here; clarify with a -1 convention.
 *  - On an infinite board symmetry allows abs(x), abs(y); (1, 1) is the special case needing 2 moves.
 *  - Pruning the infinite board to the first quadrant (with small negative slack) keeps it finite.
 *  - Coordinates up to 300 make the "x,y" string seen set heavy; encode as a long or use a boolean grid with offset.
 */
class MinimumStepsKnight {

    static class Cell {
        int x;
        int y;
        int steps;

        public Cell(int x, int y, int steps) {
            this.x = x;
            this.y = y;
            this.steps = steps;
        }

    }

    // Utility method returns true if (x, y) lies
    // inside Board
    static boolean isInside(int x, int y, int N) {
        if (x >= 1 && x <= N && y >= 1 && y <= N) {
            return true;
        }
        return false;
    }

    // Method returns minimum step
    // to reach target position
    static int minStepToReachTarget(int knightPos[], int targetPos[], int N) {
        // x and y direction, where a knight can move
        int dx[] = {-2, -1, 1, 2, -2, -1, 1, 2};
        int dy[] = {-1, -2, -2, -1, 1, 2, 2, 1};

        // queue for storing states of knight in board
        Queue<Cell> q = new LinkedList<>();

        // push starting position of knight with 0 distance
        q.add(new Cell(knightPos[0], knightPos[1], 0));

        Cell cell;
        int x, y;
        boolean visit[][] = new boolean[N + 1][N + 1];

        // make all cell unvisited
        for (int i = 1; i <= N; i++)
            for (int j = 1; j <= N; j++)
                visit[i][j] = false;

        // visit starting state
        visit[knightPos[0]][knightPos[1]] = true;

        // loop untill we have one element in queue
        while (!q.isEmpty()) {
            cell = q.remove();

            // if current cell is equal to target cell,
            // return its distance
            if (cell.x == targetPos[0] && cell.y == targetPos[1]) {
                return cell.steps;
            }

            // loop for all reachable states
            for (int i = 0; i < 8; i++) {
                x = cell.x + dx[i];
                y = cell.y + dy[i];

                // If reachable state is not yet visited and
                // inside board, push that state into queue
                if (isInside(x, y, N) && !visit[x][y]) {
                    visit[x][y] = true;
                    q.add(new Cell(x, y, cell.steps + 1));
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public int minKnightMoves(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);   // If we can reach x,y in one quadrant then we can do it for all others in the same number of moves too.
        if (x == 1 && y == 1)
            return 2;     // Special case for 1,1 because there is a more efficient way to reach it if we allow negative positions
        int[][] dirs = new int[][]{{-2, -1}, {-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}};
        Deque<int[]> queue = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        queue.addLast(new int[]{0, 0});
        seen.add("0,0");
        int result = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();    // Number of unique positions reachable with exactly result moves.
            for (int i = 0; i < size; ++i) {
                int[] currPos = queue.removeFirst();
                if (currPos[0] == x && currPos[1] == y) return result;
                for (int[] currDir : dirs) {
                    int newX = currPos[0] + currDir[0];
                    int newY = currPos[1] + currDir[1];
                    if (newX >= 0 && newY >= 0 && !seen.contains(newX + "," + newY)) {
                        seen.add(newX + "," + newY);
                        queue.addLast(new int[]{newX, newY});
                    }
                }
            }
            result++;
        }
        return -1;    // Can't be reached on an infinite chess board.
    }

    public static void main(String[] args) {
        int N = 30;
        int[] knightPos = {1, 1};
        int[] targetPos = {30, 30};
        System.out.println(minStepToReachTarget(knightPos, targetPos, N));
    }
}