package patterns.graphs;

import java.util.LinkedList;

/**
 * Problem: Search for a path from src to dest in an undirected graph stored as adjacency lists.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Run DFS from src and enumerate every simple path to dest.
 *  - Track the length of each path found.
 *  - Return the minimum length (or whether any path exists).
 * Time: O(V!) worst case, Space: O(V)
 * Why not enough: explores all paths; BFS reaches the shortest in O(V + E).
 *
 * Approach 2: BFS (level by level)
 * Algorithm:
 *  - Graph stores adjacentList[] of LinkedLists; addEdge() adds the edge in both directions.
 *  - Put src in the queue and mark it in visited; distance starts at 0.
 *  - Process the queue one level at a time; if node == dest return distance.
 *  - Push every unvisited neighbour from adjacentList[node] and mark it visited.
 *  - After each level distance++; return -1 if the queue empties.
 * Time: O(V^2) (visited is a list; O(V + E) with a boolean[]), Space: O(V)
 *
 * Follow-ups / Watch out:
 *  - BFS gives the shortest path only for an unweighted graph; weighted needs Dijkstra.
 *  - visited as a List makes contains() O(V); use a boolean[] or HashSet.
 *  - Disconnected graph: dest may be unreachable, return -1.
 *  - To return the path itself, store a parent pointer per node.
 */
public class ShortestPath {

	class Graph {
		int vertices;
		LinkedList<Integer> adjacentList[];

		public Graph(int vertices) {
			this.vertices = vertices;
			adjacentList = new LinkedList[vertices];

			for (int i = 0; i < vertices; i++) {
				adjacentList[i] = new LinkedList<Integer>();
			}
		}

		void addEdge(int src, int dest) {
			adjacentList[src].add(dest);
			adjacentList[dest].add(src);
		}
	}

	public static void main(String[] args) {
		ShortestPath sp = new ShortestPath();
		Graph graph = sp.new Graph(8);
		graph.addEdge(1, 2);
		graph.addEdge(1, 0);
		graph.addEdge(0, 3);
		graph.addEdge(7, 3);
		graph.addEdge(7, 4);
		graph.addEdge(4, 5);
		graph.addEdge(6, 5);
		graph.addEdge(3, 4);

		LinkedList<Integer> visited = new LinkedList<Integer>();
		System.out.println(sp.shortestPath(0, 7, graph, visited));

	}

	// BFS gives the fewest edges from src to dest; returns -1 if dest is unreachable
	private int shortestPath(int src, int dest, Graph graph, LinkedList<Integer> visited) {
		LinkedList<Integer> queue = new LinkedList<Integer>();
		queue.add(src);
		visited.add(src);
		int distance = 0;
		while (!queue.isEmpty()) {
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				int node = queue.poll();
				if (node == dest) {
					return distance;
				}
				for (Integer next : graph.adjacentList[node]) {
					if (!visited.contains(next)) {
						visited.add(next);
						queue.add(next);
					}
				}
			}
			distance++;
		}
		return -1;
	}

}
