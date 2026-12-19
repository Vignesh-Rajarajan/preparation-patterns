package patterns.strings;


/**
 * https://leetcode.com/problems/count-and-say/
 * tricky
 */
/**
 * https://leetcode.com/problems/count-and-say/
 * Problem: Return the n-th term of the count-and-say sequence.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate the sequence from term 1 up to term n.
 *  - For each term, scan it and for every run of equal digits record the run length and the digit.
 *  - Concatenate the counts and digits to form the next term.
 *  - Return term n.
 * Time: O(n * L), Space: O(L)
 * Why not enough: this is effectively the standard solution; memoising earlier terms only helps for repeated queries.
 *
 * Approach 2: Iterative Run-Length Build
 * Algorithm:
 *  - Start with result = "1" and repeat build(result) n-1 times.
 *  - In build, walk the string with pointer p and remember val = result.charAt(p).
 *  - Advance p while the character equals val, counting the run length in count.
 *  - Append count followed by val to the StringBuilder.
 *  - Continue until p reaches the end, then return the new string.
 * Time: O(L) per iteration (L grows ~1.3x each step), Space: O(L)
 *
 * Follow-ups / Watch out:
 *  - The string length grows about 1.3x per step, so n is realistically small (n <= 30) - ask about the bound.
 *  - For repeated queries cache previously generated terms.
 *  - Digits never exceed 3 for the standard start "1", so a run count is always a single digit.
 */
public class CountAndSay {
    public static void main(String[] args) {
        CountAndSay countAndSay = new CountAndSay();
        System.out.println(countAndSay.countAndSay(4));
    }

    //the length of the string grows by a factor called Conway’s Constant, which is approximately 1.30357

    //Memory Management: "For large $n$, the string will eventually exceed the heap size.
    //Would you like me to implement this using a standard StringBuilder (Java/C#)
    //or discuss a streaming/iterator-based approach to process the string in chunks?"

    //Large-Scale Output: "For very large $n$, returning a single massive string might crash the caller.
    //Should the API return a Stream or an Iterator of characters instead of a materialized string?"
    public String countAndSay(int n) {
        if (n <= 0) {
            return "-1";
        }
        String result = "1";

        for (int i = 1; i < n; i++) {
            result = build(result);
        }
        return result;
    }

    private String build(String result) {
        StringBuilder builder = new StringBuilder();
        int p = 0;
        while (p < result.length()) {
            char val = result.charAt(p);
            int count = 0;

            while (p < result.length() && result.charAt(p) == val) {  // note that p and val will be same in first run, to count single instance
                p++;
                count++;
            }
            builder.append(count);
            builder.append(val);
        }
        return builder.toString();
    }
}