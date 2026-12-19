package patterns.trees.serialization;

import java.util.Stack;

/**
 * tricky
 *
 * https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/
 *
 * In a binary tree, if we consider null as leaves, then
 *
 * all non-null node provides 2 outdegree and 1 indegree (2 children and 1 parent), except root
 * all null node provides 0 outdegree and 1 indegree (0 child and 1 parent).
 *
 * Suppose we try to build this tree. During building,
 * we record the difference between out degree and in degree diff = outdegree - indegree.
 * When the next node comes, we then decrease diff by 1, because the node provides an in degree.
 * If the node is not null, we increase diff by 2, because it provides two out degrees.
 * If a serialization is correct, diff should never be negative and diff will be zero when finished.
 */
/**
 * https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/
 * Problem: Verify whether a comma-separated string is a valid preorder serialization of a binary tree (# is null).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat the tokens as a list.
 *  - Repeatedly find a pattern 'number, #, #' and replace it with a single '#'.
 *  - Repeat until no more reductions are possible.
 *  - Valid if the final list is exactly ['#'].
 * Time: O(n^2), Space: O(n)
 * Why not enough: each replacement rescans the list; slot counting tracks it in one pass.
 *
 * Approach 2: Slot Counting (isValidSerialization)
 * Algorithm:
 *  - vacancy = 1 is the number of free slots (the root).
 *  - For each token in preOrder decrement vacancy; if it becomes negative return false.
 *  - If the token is not "#" add 2 slots for its children.
 *  - Return vacancy == 0.
 * Time: O(n), Space: O(n)
 *
 * Approach 3: Stack Reduction (isValidSerializationStack)
 * Algorithm:
 *  - Push every token on the stack st.
 *  - When a "#" arrives and the top is also "#", pop the "#" and the number below it (fail if none).
 *  - The reduction replaces that node subtree with one "#".
 *  - Valid if finally st.size() == 1 and st.peek() is "#".
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Slots hitting zero before the last token means extra tokens, which is invalid.
 *  - A single '#' is valid; an empty string is not.
 *  - Do not reconstruct the tree; counting is enough.
 *  - Multi-digit and negative numbers are handled by splitting on commas, not characters.
 */
public class isValidPreOrderSerialisation {

    public boolean isValidSerialization(String preorder) {
        int vacancy = 1;
        String[] preOrder = preorder.split(",");

        for (String s : preOrder) {
            vacancy--;
            if (vacancy < 0) return false;
            if (!s.equals("#")) vacancy += 2;

        }

        return vacancy == 0;
    }

    public boolean isValidSerializationStack(String preorder) {
        if (preorder == null) return false;

        Stack<String> st = new Stack<>();
        String[] strs = preorder.split(",");
        for (String curr : strs) {
            if (curr.equals("#")) {
                // replace a number node and its left child "#" to a "#" node.
                while (!st.isEmpty() && st.peek().equals("#")) {
                    st.pop();
                    if (st.isEmpty()) return false;
                    st.pop();
                }
            }
            st.push(curr);
        }
        return st.size() == 1 && st.peek().equals("#");
    }
}
