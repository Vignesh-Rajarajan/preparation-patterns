package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Problem: Expand a string such as "{a,b}c{d,e}" into all possible sorted words by choosing one option per brace group.
 *
 * Approach 1: Brute Force: iterative prefix expansion (not implemented here)
 * Algorithm:
 *  - Scan the string and, for each '{', find its group of options.
 *  - Repeatedly rebuild the list of strings: for each current prefix, append every option of the next group.
 *  - Plain text segments are appended to every prefix unchanged.
 *  - Sort the final list.
 * Time: O(N * 3^(N/7)), Space: O(3^(N/7) * N)
 * Why not enough: it materialises the full list of prefixes at every group (large intermediate memory); backtracking shares a single StringBuilder and writes results only when complete.
 *
 * Approach 2: Parse into Blocks + Backtracking
 * Algorithm:
 *  - parseStringIntoBlocks splits s into blocks: a "{a,b}" group becomes a sorted options array, plain text becomes a single-item array.
 *  - backtrack(index, blocks, currentPath, results) adds currentPath to results when index == blocks.size().
 *  - For each option in blocks.get(index), append it and recurse with index + 1.
 *  - Shrink currentPath by option.length() (backtrack); finally sort results.
 * Time: O(N * 3^(N/7)), Space: O(N)
 *
 * Follow-ups / Watch out:
 *  - Nested braces such as "{a,{b,c}}" are not supported by this parser; would need a stack or recursive descent.
 *  - Duplicate options like "{a,a}": decide whether to dedupe the results (use a TreeSet) or keep duplicates.
 *  - Empty string returns [""] here (one empty block list); confirm the expected output with the interviewer.
 *  - Output can be huge; if only the k-th word is needed, compute it with mixed-radix indexing instead of generating all.
 */
public class ExpandBraces {

    //Time complexity: O ( N ⋅ 3 ^N / 7 )
    public String[] expand(String s) {
        //Example Input: "{a,b}c{d,e}"
        // after this step it'd look like
        //[
        //  ["a", "b"],    // Block 0: The first choice
        //  ["c"],         // Block 1: A static "must-have"
        //  ["d", "e"]     // Block 2: The second choice
        //]
        List<String[]> blocks = parseStringIntoBlocks(s);
        List<String> results = new ArrayList<>();

        // Start building combinations from the first block (index 0)
        backtrack(0, blocks, new StringBuilder(), results);

        Collections.sort(results);
        return results.toArray(new String[0]);
    }

    private void backtrack(int index, List<String[]> blocks, StringBuilder currentPath, List<String> results) {
        // Base Case: If we've processed all blocks, we've formed one full string
        if (index == blocks.size()) {
            results.add(currentPath.toString());
            return;
        }

        // Recursive Step: Try every option in the current block
        for (String option : blocks.get(index)) {
            // 1. "Add": Append the current option to our building string
            currentPath.append(option);

            // 2. "Dive": Move to the next block of options
            backtrack(index + 1, blocks, currentPath, results);

            // 3. "Remove": Delete the option we just added to try the next one in this block
            // This is the backtracking step!
            currentPath.setLength(currentPath.length() - option.length());
        }
    }

    //If it sees a {: It finds the matching } and grabs everything inside.
    // It splits that content by commas (the "options") and adds them as a String[] to our list.
    //If it sees regular text: It grabs all the text until the next { (or the end of the string).
    // Since there is only one choice for this part, it adds it as a String[] containing just that one word.
    private List<String[]> parseStringIntoBlocks(String s) {
        List<String[]> blocks = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '{') {
                int end = s.indexOf('}', i);
                String content = s.substring(i + 1, end);
                String[] options = content.split(",");
                Arrays.sort(options); // Sorting here helps keep results organized
                blocks.add(options);
                i = end + 1;
            } else {
                int nextBrace = s.indexOf('{', i);
                String content = (nextBrace == -1) ? s.substring(i) : s.substring(i, nextBrace);
                blocks.add(new String[]{content});
                i = (nextBrace == -1) ? s.length() : nextBrace;
            }
        }
        return blocks;
    }
}
