package patterns.backtracking.gridsearch;

import java.util.HashSet;
import java.util.Set;


/**
 * Problem: Clean every reachable cell of an unknown room using only the robot API (move, turn, clean).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Without map access, the robot could be driven by random moves and cleaned until all cells appear covered.
 *  - Better brute force: always try all 4 headings from every cell without a visited set.
 *  - Clean the current cell each time it is entered.
 * Time: unbounded or exponential (revisits cells), Space: O(path length)
 * Why not enough: without a visited set the robot can loop forever; DFS tracks coordinates relative to the start so every cell is visited once.
 *
 * Approach 2: DFS Backtracking
 * Algorithm:
 *  - backtrack(r, c, d) marks "r,c" in visited and calls robot.clean().
 *  - For i in 0..3, compute newD = (d + i) % 4 and the next cell using DIRECTIONS[newD].
 *  - If the cell is unvisited and robot.move() succeeds, recurse, then goBack() (turn 180, move, turn 180).
 *  - Call robot.turnRight() each iteration to face the next direction.
 * Time: O(N - M) where N = cells, M = obstacles, Space: O(N - M)
 *
 * Follow-ups / Watch out:
 *  - The robot has no absolute coordinates; use positions relative to the starting cell (0, 0) and start direction 0.
 *  - Backtracking must physically move the robot back and restore its heading (turn 180, move, turn 180).
 *  - Obstacle cells are discovered only by a failed move(); do not mark them visited incorrectly.
 *  - Rooms with disconnected pockets cannot be cleaned; only the reachable component is.
 */
public class RoboCleaner {
    // Standard directions: 0: up, 1: right, 2: down, 3: left
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    private Set<String> visited = new HashSet<>();
    private Robot robot;

    public void cleanRoom(Robot robot) {
        this.robot = robot;
        backtrack(0, 0, 0);
    }

    private void backtrack(int r, int c, int d) {
        // 1. Mark and Clean
        visited.add(r + "," + c);
        robot.clean();

        // 2. Explore all 4 directions starting from the current orientation
        for (int i = 0; i < 4; ++i) {
            int newD = (d + i) % 4;
            int newR = r + DIRECTIONS[newD][0];
            int newC = c + DIRECTIONS[newD][1];

            if (!visited.contains(newR + "," + newC) && robot.move()) {
                backtrack(newR, newC, newD);
                // 3. Backtrack: Return to previous cell and original orientation
                goBack();
            }

            // Turn the robot to the next direction for the next iteration
            robot.turnRight();
        }
    }

    private void goBack() {
        robot.turnRight();
        robot.turnRight();
        robot.move();
        robot.turnRight();
        robot.turnRight();
    }

    interface Robot {
        // Returns true if the cell in front is open and robot moves into the cell.
        // Returns false if the cell in front is blocked and robot stays in the current cell.
        public boolean move();

        // Robot will stay in the same cell after calling turnLeft/turnRight.
        // Each turn will be 90 degrees.
        public void turnLeft();

        public void turnRight();

        // Clean the current cell.
        public void clean();
    }
}
