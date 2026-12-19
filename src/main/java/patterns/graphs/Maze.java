package patterns.graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/the-maze/
//https://leetcode.com/problems/the-maze-ii/
//https://leetcode.com/problems/the-maze-iii/
/**
 * Problem: A ball rolls in a maze until it hits a wall; solve the reachability, shortest distance and shortest lexicographic path variants.
 * Links: https://leetcode.com/problems/the-maze/
 *        https://leetcode.com/problems/the-maze-ii/
 *        https://leetcode.com/problems/the-maze-iii/
 *
 * Method: hasPath()
 * Brute Force (not implemented here):
 *  - Simulate every possible roll sequence recursively from the start without remembering stops.
 *  - Return true if some sequence stops at the destination.
 * Time: exponential (cycles), Space: O(depth)
 * Why not enough: no visited set means the same stop is revisited endlessly.
 * Approach 1: BFS over stopping points
 * Algorithm:
 *  - Queue the start; mark visited[][] only for cells where the ball stops.
 *  - Poll currentPos and roll in each direction of directions until the next cell is a wall or boundary.
 *  - If (rollRow, rollCol) equals destination, return true.
 *  - If not visited, mark it and offer it to the queue; return false when the queue is empty.
 * Time: O(rows * cols * (rows + cols)), Space: O(rows * cols)
 *
 * Method: shortestDistance()
 * Brute Force (not implemented here):
 *  - Explore all roll sequences recursively, recording the total distance when the destination is reached.
 *  - Keep the minimum.
 * Time: exponential, Space: O(depth)
 * Why not enough: without distance pruning it revisits stops; BFS/Dijkstra relaxation fixes this.
 * Approach 2: BFS with distance relaxation
 * Algorithm:
 *  - Initialize distance[][] to Integer.MAX_VALUE with distance[start] = 0.
 *  - Roll in every direction while counting stepCount.
 *  - newDist = distance[currRow][currCol] + stepCount.
 *  - If newDist < distance[rollRow][rollCol], update it and offer the stop to the queue.
 *  - Return the destination distance, or -1 if still MAX_VALUE.
 * Time: O(rows * cols * (rows + cols)), Space: O(rows * cols)
 *
 * Method: findShortestWay()
 * Brute Force (not implemented here):
 *  - Enumerate every roll sequence, collect those that end in the hole, and compare by length then lexicographically.
 * Time: exponential, Space: O(depth)
 * Why not enough: needs the distance and path relaxation of the BFS to stay polynomial.
 * Approach 3: BFS with distance and path-string relaxation
 * Algorithm:
 *  - Keep distance[][] and instructions[][] (e.g. "lur"), starting with ball distance 0 and "".
 *  - Roll in each direction (u, d, l, r), stopping early if the ball reaches the hole.
 *  - Build newPath = instructions[currRow][currCol] + moveName.
 *  - Update if steps is smaller, or equal and newPath is lexicographically smaller.
 *  - Enqueue the stop unless it is the hole; return instructions[hole] or "impossible".
 * Time: O(rows * cols * (rows + cols)), Space: O(rows * cols)
 *
 * Follow-ups / Watch out:
 *  - The ball only stops at walls, so nodes of the graph are stopping cells, not every cell.
 *  - Maze III: the ball falls into the hole while passing it, even without stopping there.
 *  - Since step counts differ per roll, a plain BFS is not guaranteed shortest; Dijkstra with a PriorityQueue is the clean version.
 *  - Start == destination in maze I is trivially true only if the ball can stop there.
 *  - Lexicographic tie-breaking: directions d, l, r, u in order.
 */
public class Maze {


    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        int rows = maze.length;
        int cols = maze[0].length;

        // Using a boolean array to track where the ball has STOPPED.
        // We do not mark paths it rolls over, only the stopping points.
        boolean[][] visited = new boolean[rows][cols];
        visited[start[0]][start[1]] = true;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(start);

        // Explicit directions: Up, Down, Left, Right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            int[] currentPos = queue.poll();
            int currRow = currentPos[0];
            int currCol = currentPos[1];

            // Try rolling in all 4 directions from the current stopped position
            for (int[] dir : directions) {
                int moveRow = dir[0];
                int moveCol = dir[1];

                // Initialize rolling coordinates starting from current position
                int rollRow = currRow;
                int rollCol = currCol;

                // ROLL: Keep moving in the current direction until we hit a wall or boundary
                while (rollRow + moveRow >= 0 && rollRow + moveRow < rows &&
                        rollCol + moveCol >= 0 && rollCol + moveCol < cols &&
                        maze[rollRow + moveRow][rollCol + moveCol] == 0) {

                    rollRow += moveRow;
                    rollCol += moveCol;
                }

                // At this point, the loop has broken because the NEXT step is a wall.
                // So, (rollRow, rollCol) is the valid stopping point.

                // Check if we stopped at the destination
                if (rollRow == destination[0] && rollCol == destination[1]) {
                    return true;
                }

                // If we haven't stopped at this specific spot before, add it to queue
                if (!visited[rollRow][rollCol]) {
                    visited[rollRow][rollCol] = true;
                    queue.offer(new int[]{rollRow, rollCol});
                }
            }
        }

        return false;
    }

    //Maze 1: Can I stop here? (Yes/No) $\rightarrow$ Use boolean visited.
    //Maze 2: What is the shortest distance to stop here? $\rightarrow$ Use int distance and update if new < old.
    public int shortestDistance(int[][] maze, int[] start, int[] destination) {
        int rows = maze.length;
        int cols = maze[0].length;

        // Initialize distances to Infinity
        int[][] distance = new int[rows][cols];
        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Distance to start is 0
        distance[start[0]][start[1]] = 0;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(start);

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            int[] currentPos = queue.poll();
            int currRow = currentPos[0];
            int currCol = currentPos[1];

            for (int[] dir : directions) {
                int moveRow = dir[0];
                int moveCol = dir[1];

                int rollRow = currRow;
                int rollCol = currCol;
                int stepCount = 0; // Track steps for this specific roll

                // ROLL: Count steps as we move
                while (rollRow + moveRow >= 0 && rollRow + moveRow < rows &&
                        rollCol + moveCol >= 0 && rollCol + moveCol < cols &&
                        maze[rollRow + moveRow][rollCol + moveCol] == 0) {

                    rollRow += moveRow;
                    rollCol += moveCol;
                    stepCount++;
                }

                // Calculate total distance from start to this new stop
                // = (Distance to reach previous stop) + (steps rolled just now)
                int newDist = distance[currRow][currCol] + stepCount;

                // RELAXATION: Only update and push to queue if we found a SHORTER path
                if (newDist < distance[rollRow][rollCol]) {
                    distance[rollRow][rollCol] = newDist;
                    queue.offer(new int[]{rollRow, rollCol});
                }
            }
        }

        // If destination is still Infinity, we never reached it
        return distance[destination[0]][destination[1]] == Integer.MAX_VALUE ? -1 : distance[destination[0]][destination[1]];
    }

    public String findShortestWay(int[][] maze, int[] ball, int[] hole) {
        int rows = maze.length;
        int cols = maze[0].length;

        int holeRow = hole[0];
        int holeCol = hole[1];

        // Distance array to store minimum steps to reach each cell
        int[][] distance = new int[rows][cols];
        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Path array to store the actual string instructions (e.g., "lur")
        String[][] instructions = new String[rows][cols];

        // Initialization
        distance[ball[0]][ball[1]] = 0;
        instructions[ball[0]][ball[1]] = "";

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(ball);

        // Directions defined clearly: {rowOffset, colOffset}
        // and a separate array for the String representation.
        int[][] dirOffsets = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        String[] dirNames = {"u", "d", "l", "r"};

        while (!queue.isEmpty()) {
            int[] currentPos = queue.poll();
            int currRow = currentPos[0];
            int currCol = currentPos[1];

            // Explore all 4 directions
            for (int k = 0; k < 4; k++) {
                int moveRow = dirOffsets[k][0];
                int moveCol = dirOffsets[k][1];
                String moveName = dirNames[k];

                int rollRow = currRow;
                int rollCol = currCol;
                int steps = distance[currRow][currCol];

                // ROLL LOOP
                // We keep rolling if:
                // 1. Next cell is within bounds
                // 2. Next cell is not a wall
                // 3. We are NOT currently sitting in the hole (Important!)
                while (rollRow + moveRow >= 0 && rollRow + moveRow < rows &&
                        rollCol + moveCol >= 0 && rollCol + moveCol < cols &&
                        maze[rollRow + moveRow][rollCol + moveCol] == 0) {

                    rollRow += moveRow;
                    rollCol += moveCol;
                    steps++;

                    // CRITICAL: Check if we fell into the hole while rolling
                    if (rollRow == holeRow && rollCol == holeCol) {
                        break; // Stop rolling immediately
                    }
                }

                // We have now stopped at (rollRow, rollCol).
                // Let's see if this path is better than what we found before.

                String newPath = instructions[currRow][currCol] + moveName;

                // LOGIC: Update if:
                // 1. We found a strictly shorter distance
                // 2. OR, distance is equal, but the new path string is alphabetically smaller
                if (steps < distance[rollRow][rollCol] ||
                        (steps == distance[rollRow][rollCol] && newPath.compareTo(instructions[rollRow][rollCol]) < 0)) {

                    distance[rollRow][rollCol] = steps;
                    instructions[rollRow][rollCol] = newPath;

                    // Only continue exploring from this spot if we are NOT in the hole.
                    // If we are in the hole, the ball stops forever.
                    if (!(rollRow == holeRow && rollCol == holeCol)) {
                        queue.offer(new int[]{rollRow, rollCol});
                    }
                }
            }
        }

        // If the hole's instruction string is null or empty (and we aren't at start), it's impossible.
        // Note: The problem guarantees ball != hole at start.
        return instructions[holeRow][holeCol] == null ? "impossible" : instructions[holeRow][holeCol];
    }
}
