package patterns.greedy;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

/**
 * Design an algorithm to simplify cash flow between people Minimize Cash Flow
 * among a given set of friends who have borrowed money from each other. Given a
 * number of friends who have to give or take some amount of money from one
 * another. Design an algorithm by which the total cash flow among all the
 * friends is minimized. O(VE), V is number of persons and E is number of
 * transactions
 *
 * @author Utkarsh
 * <p>
 * https://github.com/UtkarshBehre/InterviewQuestionsPracticeInJava/blob/master/src/popularQuestionSet/GraphSplitwiseSimplify.java
 */
/**
 * Problem: Minimize the number of cash transactions among friends who owe each other money.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all possible ways to settle debts among people (try each giver against each taker in all orders).
 *  - Recursively settle one non-zero balance with another and recurse on the rest.
 *  - Track the minimum number of transactions found.
 * Time: O(n!), Space: O(n)
 * Why not enough: factorial; the greedy settles using net balances in O(V * E).
 *
 * Approach 2: Net Balance Greedy Settlement (Graph.simplifyDebts)
 * Algorithm:
 *  - Compute net balance per person in debts[]: subtract debt for the giver i, add it to adjNode.adjVertices.
 *  - Put negative balances into givers and positive balances into takers.
 *  - Rebuild adjNodesList, then for each giver settle against takers one by one.
 *  - If amountToTake < amountToGive, clear the taker and continue; otherwise settle the giver fully and break.
 * Time: O(V * E), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - Is greedy truly minimal? No: minimizing transactions in general is NP-hard (subset-sum style); greedy minimizes money-flow simplification but not always transaction count.
 *  - Optimal approach: group zero-sum subsets of balances via bitmask DP / backtracking.
 *  - Edge cases: everyone already settled (net 0), cycles that cancel out, floating-point money (use integers).
 *  - Net balance is the only thing that matters; the original graph structure is irrelevant.
 */
public class GraphSplitwiseSimplify {

    static class Graph {
        int V;
        LinkedList<AdjNode>[] adjNodesList;

        static class AdjNode {
            int adjVertices;
            int debt;

            public AdjNode(int adjVertices, int debt) {
                this.adjVertices = adjVertices;
                this.debt = debt;
            }

            public String toString() {
                return adjVertices + "->" + debt;
            }
        }

        public Graph(int v) {
            this.V = v;
            adjNodesList = new LinkedList[V];
            for (int i = 0; i < V; i++) {
                adjNodesList[i] = new LinkedList<>();
            }
        }

        public void addEdge(int src, int dest, int debt) {
            AdjNode adjNode = new AdjNode(dest, debt);
            adjNodesList[src].add(adjNode);
        }

        /**
         * Runtime: O(VE)
         */
        public void simplifyDebts() {
            HashMap<Integer, Integer> takers = new HashMap<>();
            HashMap<Integer, Integer> givers = new HashMap<>();
            int[] debts = new int[V];
            for (int i = 0; i < V; i++) {
                for (AdjNode adjNode : adjNodesList[i]) {
                    debts[i] -= adjNode.debt;
                    debts[adjNode.adjVertices] += adjNode.debt;
                }
            }
            for (int i = 0; i < V; i++) {
                if (debts[i] < 0) {
                    givers.put(i, Math.abs(debts[i]));
                } else if (debts[i] > 0) {
                    takers.put(i, debts[i]);
                }
            }

            adjNodesList = new LinkedList[V];
            for (int i = 0; i < V; i++) {
                adjNodesList[i] = new LinkedList<>();
            }
            for (Entry<Integer, Integer> giver : givers.entrySet()) {
                int amountToGive = giver.getValue();
                for (Entry<Integer, Integer> taker : takers.entrySet()) {
                    int amountToTake = taker.getValue();
                    if (amountToTake > 0) {
                        if (amountToTake < amountToGive) {
                            taker.setValue(0);
                            amountToGive -= amountToTake;
                            addEdge(giver.getKey(), taker.getKey(), amountToTake);
                        } else {
                            taker.setValue(amountToTake - amountToGive);
                            addEdge(giver.getKey(), taker.getKey(), amountToGive);
                            break;
                        }
                    }
                }
                giver.setValue(amountToGive);
            }
        }

        public void printDebts() {
            System.out.println("depts are: ");
            for (int i = 0; i < V; i++) {
                for (AdjNode adjNode : adjNodesList[i]) {
                    System.out.println(i + " owes " + adjNode.adjVertices + " " + adjNode.debt + " bucks.");
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 1000);
        g.addEdge(1, 2, 1000);
        g.addEdge(0, 2, 2000);
        g.printDebts();
        g.simplifyDebts();
        System.out.print("After simplification, ");
        g.printDebts();

        System.out.println("\nTest set 2");
        g = new Graph(5);
        g.addEdge(0, 1, 1000);
        g.addEdge(0, 2, 5000);
        g.addEdge(1, 3, 2000);
        g.addEdge(1, 4, 1500);
        g.addEdge(2, 1, 3000);
        g.addEdge(2, 3, 4000);
        g.addEdge(3, 0, 500);
        g.addEdge(4, 3, 500);
        g.printDebts();
        g.simplifyDebts();
        System.out.print("After simplification, ");
        g.printDebts();
    }
}