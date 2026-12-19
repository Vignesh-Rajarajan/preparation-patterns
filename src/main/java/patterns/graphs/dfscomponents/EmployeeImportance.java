package patterns.graphs.dfscomponents;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * https://leetcode.com/problems/employee-importance/
 */
/**
 * Problem: Return the total importance of an employee and all of their direct and indirect subordinates.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Find the employee with the given id by scanning the whole list.
 *  - Add its importance, then for each subordinate id scan the list again to find that employee.
 *  - Recurse the same way for every subordinate.
 * Time: O(n^2), Space: O(n)
 * Why not enough: the linear scan per lookup is wasteful; a HashMap id -> employee makes each lookup O(1).
 *
 * Approach 2: Iterative DFS with HashMap
 * Algorithm:
 *  - Store every employee in cache by id for O(1) lookup.
 *  - Push cache.get(id) on the stack and keep a set of visited ids.
 *  - Pop emp, skip if already in set, otherwise add emp.importance to result.
 *  - Push the Employee of every id in emp.subordinates and repeat until the stack is empty.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - The input is a list, not a map - building a lookup map is the key step.
 *  - The hierarchy is a tree (no cycles), but a visited set protects against bad input.
 *  - Deep hierarchies can overflow a recursive DFS; the iterative stack here avoids that.
 *  - If asked for importance of only direct reports, limit the depth to 1.
 */
public class EmployeeImportance {

    public int getImportance(List<Employee> employees, int id) {

        Deque<Employee> stack = new ArrayDeque<>();
        int result = 0;
        Set<Integer> set = new HashSet<>();

        Map<Integer, Employee> cache = new HashMap<>();
        for (Employee e : employees) {
            cache.put(e.id, e);
        }

        stack.push(cache.get(id));

        while (!stack.isEmpty()) {

            Employee emp = stack.pop();
            if (set.contains(emp.id)) continue;
            set.add(emp.id);

            result += emp.importance;

            for (Integer e : emp.subordinates) {
                stack.push(cache.get(e));
            }
        }

        return result;
    }

    static class Employee {
        public int id;
        public int importance;
        public List<Integer> subordinates;
    }
}
