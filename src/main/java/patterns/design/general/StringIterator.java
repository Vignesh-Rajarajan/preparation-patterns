package patterns.design.general;

/**
 * https://leetcode.com/articles/desing-compressed-string-iterator/
 **/
/**
 * https://leetcode.com/articles/desing-compressed-string-iterator/
 * Problem: Design an iterator over a run-length compressed string such as "a2b3".
 *
 * Approach 1: Brute Force - Decompress to a Full String (not implemented here)
 * Algorithm:
 *  - Expand the compressed string fully into a StringBuilder (repeat each char count times).
 *  - Keep an index into the expanded string.
 *  - next(): return the char at the index and advance, or ' ' if finished.
 *  - hasNext(): index < expanded.length().
 * Time: O(total expanded length) to build, O(1) per call, Space: O(expanded length)
 * Why not enough: counts can be huge (e.g. a1000000000), so full expansion blows memory.
 *
 * Approach 2: On-Demand Parsing with Current Char and Count
 * Algorithm:
 *  - Keep index into compressedString, plus currChar and currCount for the current run.
 *  - loadNext(): read the char at index++, then parse the following digits (multi-digit allowed) into currCount; if input is exhausted, set count 0.
 *  - hasNext(): if currCount == 0, call loadNext(); return currCount > 0.
 *  - next(): return ' ' if !hasNext(); otherwise decrement currCount and return currChar.
 * Time: O(1) amortized per call, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Counts can be multi-digit and very large - parse into long/int carefully.
 *  - next() after exhaustion returns ' '.
 *  - Keep only (char, remaining count) to stay O(1) memory.
 *  - Empty or malformed input (missing counts) should be clarified.
 */
public class StringIterator {
    private final String compressedString;
    private int index;
    private char currChar;
    private int currCount;

    public StringIterator(String compressedString) {
        this.compressedString = compressedString;
        this.index = 0;
        this.currChar = ' ';
        this.currCount = 0;
        // Load the first character and count
        loadNext();
    }

    private void loadNext() {
        if (index >= compressedString.length()) {
            currChar = ' ';
            currCount = 0;
            return;
        }

        // Read the character
        currChar = compressedString.charAt(index++);

        // Read the number (could be multi-digit)
        int start = index;
        while (index < compressedString.length() && Character.isDigit(compressedString.charAt(index))) {
            index++;
        }
        currCount = Integer.parseInt(compressedString.substring(start, index));
    }

    public char next() {
        if (!hasNext()) {
            return ' '; // or throw, but problem expects string, so maybe return "" in string context
        }
        currCount--;
        return currChar;
    }

    public boolean hasNext() {
        // If current count is 0, try to load next char
        if (currCount == 0) {
            loadNext();
        }
        return currCount > 0;
    }
}
