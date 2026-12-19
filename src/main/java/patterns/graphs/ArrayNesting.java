package patterns.graphs;

/**
 * TODO
 *
 * https://leetcode.com/problems/array-nesting/solution/
 *
 * Elements in the same set will form a cycle.
 * We just traverse elements x in nums:
 *      If x is not visited then we dfs(x) to find elements in the same cycle with node x.
 *      Update the ans if the current cycle has length greater than ans.
 * Check the following picture for more clearly.
 *
 * nums = [5,4,0,3,1,6,2]
 *
 * curr = 5, nums[curr] = 6
 * make edge between 5 and 6 in paper, change curr to 6
 *
 * curr = 6, nums[curr] = 2
 * make edge between 6 and 2, change curr to 2
 *
 * curr = 2, nums[curr] = 0
 * make edge between 2 and 0, change curr to 0
 *
 * curr = 0, nums[curr] = 5
 * make edge between 0 and 5, change curr to 5
 *
 * now as 5 is already visited hence component is complete
 * component is => (5, 6, 2, 0)
 *
 * Now when i = 1, curr = 4
 * component is => (1, 4)
 *
 * i = 2, this number is already used in a component
 * i = 3 already used
 * i = 4 already used...... and so on
 *
 * so we have two components
 * (5, 6, 2, 0) and (1, 4)
 *
 * The largest size component is (5, 6, 2, 0)
 * Hence out ans for this test case is 4.
 */
/**
 * Problem: Given a permutation nums, find the longest set S[k] = {nums[k], nums[nums[k]], ...} before a duplicate appears.
 * Link: https://leetcode.com/problems/array-nesting/
 *
 * Method: arrayNesting()
 * Brute Force (not implemented here):
 *  - For each start index i, walk i -> nums[i] -> nums[nums[i]] ... with no visited tracking.
 *  - Count elements until the value returns to nums[i].
 *  - Keep the maximum count over all starts.
 * Time: O(n^2), Space: O(1)
 * Why not enough: every element is re-walked once per start of its cycle, so large cycles cost O(n) each.
 * Approach 1: Cycle Traversal with visited array
 * Algorithm:
 *  - Create a boolean[] visited and result = 0.
 *  - For each index i not yet visited, set start = i and count = 0.
 *  - While !visited[start], increment count, mark visited[start], and move start = nums[start].
 *  - Update result = max(result, count) after each cycle ends.
 * Time: O(n), Space: O(n)
 *
 * Method: arrayNestingDFS()
 * Brute Force (not implemented here):
 *  - Same idea, but mark the visited cells inside nums so a cycle is only walked from its first index.
 * Time: O(n), Space: O(1) extra (the visited marks are written into nums)
 * Why not enough: this already is the optimal idea; it mutates the input.
 * Approach 2: DFS marking nums in place
 * Algorithm:
 *  - For each index i with nums[i] >= 0, call calcLength(nums, i).
 *  - In calcLength, return 0 if start is out of range or nums[start] is already negative.
 *  - Save nextValue = nums[start], mark nums[start] = Integer.MIN_VALUE as visited.
 *  - Return 1 + calcLength(nums, nextValue); track the max over all i.
 * Time: O(n), Space: O(n) recursion stack
 *
 * Follow-ups / Watch out:
 *  - Input is a permutation of 0..n-1, so the functional graph is a union of disjoint cycles - no tails, no cycle-entry handling needed.
 *  - arrayNestingDFS destroys the input array; ask whether mutation is allowed and use a visited[] array if not.
 *  - Recursive DFS depth can reach n (stack overflow for n around 10^5); the iterative method avoids it.
 */
public class ArrayNesting {

    public int arrayNesting(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                int start = i;
                int count = 0;
                while (!visited[start]) {
                    count++;
                    visited[start] = true;
                    start = nums[start];
                }
                if (result < count) {
                    result = count;
                }
            }
        }
        return result;
    }

    public int arrayNestingDFS(int[] nums) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i]<0)
                continue;
            max = Math.max(max, calcLength(nums, i));
        }
        return max;
    }

    private int calcLength(int[] nums, int start) {

        if(start<0 || start==nums.length || nums[start]<0){
            return 0;
        }

        int nextValue = nums[start];
        nums[start] = Integer.MIN_VALUE;

        return 1 + calcLength(nums, nextValue);

    }
}
