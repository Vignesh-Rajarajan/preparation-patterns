package patterns.graphs;

import java.util.*;

//https://leetcode.com/problems/kill-process/
/**
 * Problem: Given process ids and parent ids, return all processes killed when process kill is killed (its whole subtree).
 * Link: https://leetcode.com/problems/kill-process/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Put the kill id into a list of dead processes.
 *  - Repeatedly scan the full pid/ppid arrays for processes whose parent is in the dead list.
 *  - Add each newly found child to the dead list and repeat until no new process appears.
 * Time: O(n^2), Space: O(n)
 * Why not enough: each round rescans all processes; a parent -> children map makes it O(n).
 *
 * Approach 2: DFS on process tree
 * Algorithm:
 *  - Build adjacency map g from ppid.get(i) to its children pid.get(i).
 *  - Call dfs(kill).
 *  - In dfs(i), add i to ans.
 *  - Recurse on each child j in g.getOrDefault(i, empty list).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - It is a tree (single parent per process), so no visited set is needed; with arbitrary parent data add one.
 *  - Killing a leaf returns only that process; the root has ppid 0.
 *  - A very deep process chain can overflow recursion; use an iterative stack or BFS.
 */
public class KillProcess {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        int n = pid.size();
        for (int i = 0; i < n; ++i) {
            g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
        }
        dfs(kill);
        return ans;
    }

    private void dfs(int i) {
        ans.add(i);
        for (int j : g.getOrDefault(i, Collections.emptyList())) {
            dfs(j);
        }
    }
}
