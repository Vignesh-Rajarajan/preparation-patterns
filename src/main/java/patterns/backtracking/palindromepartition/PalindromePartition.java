package patterns.backtracking.palindromepartition;

import java.util.ArrayList;
import java.util.List;


/**
 * tricky permutation
 * <p>
 * https://leetcode.com/problems/palindrome-partitioning/
 * Given a string s, partition s such that every substring of the partition is a palindrome.
 * <p>
 * Return all possible palindrome partitioning of s.
 * <p>
 * Input: "aab"
 * Output:
 * [
 * ["aa","b"],
 * ["a","a","b"]
 * ]
 */
/**
 * https://leetcode.com/problems/palindrome-partitioning/
 * Problem: Partition a string so that every substring is a palindrome and return all such partitions.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Enumerate all 2^(n-1) ways to cut the string.
 *  - For each split check every piece with a palindrome test.
 *  - Keep the splits where all pieces are palindromes.
 * Time: O(2^n * n), Space: O(n)
 * Why not enough: it tests full splits; backtracking cuts only at palindromic prefixes. A precomputed isPal[i][j] DP table makes each check O(1).
 *
 * Approach 2: Backtracking
 * Algorithm:
 *  - dfs(s, pos, list, res) adds a copy of list to res when pos == s.length().
 *  - For i from pos to s.length()-1, take sub = s.substring(pos, i + 1).
 *  - If isPal(sub), add it to list and recurse with i + 1.
 *  - Remove the last element of list (backtrack) and try the next end index.
 * Time: O(n * 2^n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Precompute palindrome flags with DP to avoid repeating O(n) checks; reduces the per-node cost.
 *  - Only the minimum cuts needed: that is Palindrome Partitioning II, solved with DP in O(n^2).
 *  - Empty string returns [[]] or []; clarify. Single chars are always palindromes so at least one partition exists.
 *  - Copy the list when adding to res (new ArrayList<>(list)), otherwise the results mutate later.
 */
public class PalindromePartition {
    public static void main(String[] args) {
        new PalindromePartition().partition("aab");
    }

    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        List<String> list = new ArrayList<>();
        dfs(s, 0, list, res);
        return res;
    }

    public void dfs(String s, int pos, List<String> list, List<List<String>> res) {
        //Even though the string length is constant (e.g., 3 for "aab"), the start index is not. Every time you find a valid palindrome, you "jump" forward:
        //You start at 0.
        //You find "a" at index 0, so you jump to i + 1, which is 1.
        //You find "a" at index 1, so you jump to i + 1, which is 2.
        //You find "b" at index 2, so you jump to i + 1, which is 3.
        //Now, start is 3 and s.length() is 3. Bang! You hit the wall.
        //2. "Do we only add to result at the end?"
        //Yes. This is a "Complete Path" algorithm.
        //Imagine you are trying to walk across a river using stones (palindromes).
        //If you step on a stone and it's stable (a palindrome), you keep going.
        //If you reach the other side (the end of the string), it means the entire sequence of stones you picked was valid. Only then do you write down that specific path in your notebook (res.add).
        if (pos == s.length()) {
            res.add(new ArrayList<>(list));
            return;
        }

        for (int i = pos; i < s.length(); i++) {
            // this part is like expanding the window and checking if the substring is palindrome or not,
            // first individual chars are checked and results are added
            // then 2 chars are picked up and checked and so on
            String sub = s.substring(pos, i + 1);
            if (isPal(sub, 0, sub.length())) { // what we are checking over here is,
                list.add(s.substring(pos, i + 1)); // take the substring and store it in our list & call the next substring from index + 1
                dfs(s, i + 1, list, res);
                list.removeLast();
            }
        }

    }

    public boolean isPal(String s, int low, int high) {
        while (low < high) if (s.charAt(low++) != s.charAt(high--)) return false;
        return true;
    }


}