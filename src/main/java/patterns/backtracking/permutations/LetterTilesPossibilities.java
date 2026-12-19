package patterns.backtracking.permutations;

//https://leetcode.com/problems/letter-tile-possibilities/
/**
 * https://leetcode.com/problems/letter-tile-possibilities/
 * Problem: Count the distinct non-empty sequences that can be made from the letters on the tiles.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Generate every subset of tiles and every permutation of each subset.
 *  - Store each resulting string in a HashSet to remove duplicates.
 *  - Return the set size minus the empty sequence.
 * Time: O(n * n!), Space: O(n * n!)
 * Why not enough: repeated letters create many duplicates that the set has to absorb; counting letters generates each distinct sequence exactly once.
 *
 * Approach 2: Backtracking with Letter Counts
 * Algorithm:
 *  - Store the frequency of each letter of tiles in count[26].
 *  - In dfs(count), for each letter i with count[i] > 0, increment sum (a new unique sequence).
 *  - Decrement count[i], add dfs(count) for longer sequences using this prefix.
 *  - Restore count[i]++ so other letters can use it (numTilePossibilitiesGenerate does the same while building the string in a StringBuilder).
 * Time: O(n!) in worst case, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Count only (not the sequences): the counter version dfs(count) never builds strings.
 *  - All tiles identical ("AAAA") yields 4, not 4! sums.
 *  - The empty sequence is excluded; make sure the counter does not include it.
 *  - Tiles length up to 7 keeps the output small; much larger inputs need a combinatorial formula with factorials.
 */
public class LetterTilesPossibilities {
    public int numTilePossibilities(String tiles) {
        int[] count = new int[26];

        for (char c : tiles.toCharArray()) count[c - 'A']++;
        return dfs(count);
    }

    public int dfs(int[] count) {

        int sum = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] == 0) continue; // Skip if we ran out of this letter

            //Every time you successfully pick a tile from the stockroom and put it on the table,
            //you have created a valid, unique sequence.
            sum++;

            // 2. Use the tile, The Choice: You take an 'A' out of the stockroom (count[i]--)
            // to see what sequences you can make starting with 'A'.
            count[i]--;

            // 3. Find all longer sequences using this tile as a prefix,
            // you go down the rabbit hole (sum += dfs(count)) to find all strings that start with that 'A'.
            sum += dfs(count);

            //You put the 'A' back into the stockroom (count[i]++).
            //Why? Because you need that 'A' available for when the loop moves to index i = 1 (the letter 'B').
            // If you didn't put it back, you could never find the sequence "BA" because
            // the 'A' would be "stuck" in the first position forever.
            count[i]++;
        }

        return sum;
    }

    public int numTilePossibilitiesGenerate(String tiles) {
        int[] count = new int[26];
        for (char c : tiles.toCharArray()) count[c - 'A']++;

        // We start with an empty StringBuilder to build our sequences
        return dfs(count, new StringBuilder());
    }

    private int dfs(int[] count, StringBuilder current) {
        int sum = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] == 0) continue;

            // 1. CHOOSE: Pick the character and add to our string
            char c = (char) ('A' + i);
            current.append(c);

            // Print the sequence we just formed
            System.out.println("Found: " + current.toString());

            sum++;
            count[i]--;

            // 2. EXPLORE: Go deeper to add more characters to this prefix
            sum += dfs(count, current);

            // 3. UN-CHOOSE (Backtrack):
            // Remove the last character and put the tile back in the 'stockroom'
            count[i]++;
            current.deleteCharAt(current.length() - 1);
        }

        return sum;
    }

    public static void main(String[] args) {
        LetterTilesPossibilities ltp = new LetterTilesPossibilities();
        System.out.println(ltp.numTilePossibilities("AAB"));
    }
}
