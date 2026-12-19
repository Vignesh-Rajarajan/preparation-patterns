package patterns.design.general;

import java.util.LinkedList;

/**
 * tricky Linkedlist
 */
/**
 * Problem: Design the Snake game on a grid: move(direction) returns the score or -1 on game over.
 *
 * Approach 1: Brute Force - Grid Board Simulation (not implemented here)
 * Algorithm:
 *  - Keep an n x m boolean grid marking snake cells and a queue of the body.
 *  - move: compute the next head cell and check bounds.
 *  - Scan the body list/grid for a collision with the new head (excluding the tail that will move).
 *  - Update the body and the grid, grow when eating food.
 * Time: O(snake length) per move for the collision scan, Space: O(n * m)
 * Why not enough: scanning the body each move is O(length); a HashSet of body cells makes the check O(1).
 *
 * Approach 2: LinkedList Body Simulation
 * Algorithm:
 *  - snake is a LinkedList of Node(x, y) with the head at the front, starting at (0, 0).
 *  - move(direction): copy the head into nxt and adjust x/y for U, D, L, R.
 *  - Return -1 if nxt is outside the grid, or equals any body node except the tail (the tail will move away).
 *  - If nxt is the current food food[score], score++ and addFirst(nxt) (snake grows).
 *  - Otherwise addFirst(nxt) and removeLast(); return score.
 * Time: O(snake length) per move, Space: O(snake length)
 *
 * Follow-ups / Watch out:
 *  - The tail cell is vacated when the snake moves without eating, so moving into the tail cell is legal - remove the tail before the collision test.
 *  - Food eaten means no tail removal; food appears in order from the given list.
 *  - Use a HashSet/grid for O(1) body lookups with a deque for ordering.
 *  - Game-over state must persist; further moves keep returning -1.
 */
public class SnakeGame {

    // used to verify boundary conditions
    int width;
    int height;

    // food position
    int[][] food;
    int score;

    // body of snake
    LinkedList<Node> snake;

    public SnakeGame(int width, int height, int[][] food) {
        this.width = width;
        this.height = height;
        this.food = food;

        snake = new LinkedList<>();
        snake.add(new Node(0, 0));
    }


    public int move(String direction) {
        Node head = snake.peekFirst();
        Node nxt = new Node(head.x, head.y);

        switch (direction) {
            case "U":
                nxt.x--;
                break;
            case "D":
                nxt.x++;
                break;
            case "L":
                nxt.y--;
                break;
            case "R":
                nxt.y++;
        }

        // boundary check
        if (nxt.x < 0 || nxt.x >= height || nxt.y < 0 || nxt.y >= width)
            return -1;

        // body check -> check size()-1 as the last node will be cleared(when snake moves) if moved to next block
        for (int i = 0; i < snake.size() - 1; i++) {
            if (nxt.isEqual(snake.get(i))) {
                return -1;
            }
        }

        // is food? Eat!
        if (score < food.length && nxt.x == food[score][0] && nxt.y == food[score][1]) {
            score++;
            snake.addFirst(nxt);
        } else {
            snake.addFirst(nxt);
            snake.removeLast();
        }

        return score;
    }


    static class Node {
        int x;
        int y;

        Node(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean isEqual(Node node) {
            return this.x == node.x && this.y == node.y;
        }
    }

}