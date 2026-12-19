package patterns.graphs;

import java.util.ArrayList;
import java.util.List;

/**
 * tricky graph traversal
 *
 * Given a directed, acyclic graph of N nodes.  Find all possible paths from node 0 to node N-1, and return them in any order.
 *
 * The graph is given as follows:  the nodes are 0, 1, ..., graph.length - 1.
 * graph[i] is a list of all nodes j for which the edge (i, j) exists.
 *
 * Example:
 * Input: [[1,2], [3], [3], []]
 * Output: [[0,1,3],[0,2,3]]
 * Explanation: The graph looks like this:
 * 0--->1
 * |    |
 * v    v
 * 2--->3
 * There are two paths: 0 -> 1 -> 3 and 0 -> 2 -> 3.
 */
/**
 * Problem: Return all paths from node 0 to node N-1 in a directed acyclic graph.
 *
 * Approach 1: Brute Force (DFS + Backtracking)
 * Algorithm:
 *  - Start with path=[0] and call dfs(graph, visited, 0, path, ans).
 *  - In dfs, if u == graph.length-1, add a copy of path to ans and return.
 *  - Otherwise for each neighbour v in graph[u], add v to path and recurse dfs on v.
 *  - After the recursive call returns, remove v from path (backtrack) and unmark visited[v].
 * Time: O(2^n * n), Space: O(n) recursion depth (excluding output)
 *
 * Follow-ups / Watch out:
 *  - Output size is exponential in the worst case, so any solution is bounded by the number of paths; mention memoization of paths-from-node only helps when you must return counts, not the paths.
 *  - The visited array is redundant for a DAG; with cycles (general directed graph) the visited check must be re-enabled or the recursion never ends.
 *  - Always copy path (new ArrayList) before adding to ans, otherwise backtracking empties every stored path.
 *  - Edge case: a single node graph (N=1) returns [[0]].
 */
public class AllPathsInGraph {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        boolean[] visited=new boolean[graph.length];
        List<Integer> path=new ArrayList<>();
        List<List<Integer>> ans=new  ArrayList<>();
        visited[0]=true;
        path.add(0);
        dfs(graph,visited,0,path, ans);
        return ans;
    }
    public void dfs(int[][] graph,boolean[] visited,int u,List<Integer> path,  List<List<Integer>> ans){
        if(u==graph.length-1){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i=0;i<graph[u].length;i++){
            int v=graph[u][i];
            ///if(!visited[v]){
            visited[v]=true;
            path.add(v);
            dfs(graph,visited,v,path, ans);
            visited[v]=false;
            path.remove(path.size()-1);//}
        }
    }
}
