package patterns.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

//Lexicographically the smallest string formed by removing at most one character.
//
//        Example 1:
//
//        Input: "abczd"
//        Output: "abcd"

/**
 * Problem: Return the lexicographically smallest string obtainable by removing at most one character.
 *
 * Method: lexSmaller()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Try removing each character index i in turn.
 *  - Build the resulting string for each i.
 *  - Keep the minimum string by lexicographic comparison.
 * Time: O(n^2), Space: O(n)
 * Why not enough: each candidate costs O(n) to build and compare.
 * Approach 1: Monotonic Deque
 * Algorithm:
 *  - Keep a Deque<Character> queue and a removal budget k = 1.
 *  - For each char c in s, while queue is not empty, queue.getLast() >= c and k > 0, remove the last and k--.
 *  - Add c to the end of the queue.
 *  - Pop all characters from the front into a StringBuilder and return it.
 * Time: O(n), Space: O(n)
 *
 * Method: lexBuilder()
 * Brute Force (not implemented here):
 * Algorithm:
 *  - Same candidate enumeration as above, removing one char at a time.
 *  - Compare candidates and keep the smallest.
 * Time: O(n^2), Space: O(n)
 * Why not enough: the first descent rule finds the answer in one scan.
 * Approach 2: First Descent Removal
 * Algorithm:
 *  - Copy s into a StringBuilder str.
 *  - Scan i from 0 to n-2 and stop at the first i where str.charAt(i) > str.charAt(i+1).
 *  - Delete the character at i (the last character if no descent was found).
 *  - Return the resulting string.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - If no descent exists (non-decreasing string), remove the LAST character.
 *  - Clarify whether removal is mandatory (exactly one) or optional (at most one).
 *  - Generalise to remove k characters: the monotonic stack approach with k budget, handling leftover k at the end.
 *  - The deque version uses >= which also removes equal chars; verify this matches the expected output for duplicates.
 */
public class LexicographicallySmallest {

    public String lexSmaller(String s){
        if(s==null || s.length()==0) return "";

        Deque<Character> queue= new ArrayDeque<>();
        int k=1;
        for(char c: s.toCharArray()){
           // k=1;
            while (!queue.isEmpty() && queue.getLast()>=c && k>0){
                queue.removeLast();
                k--;
            }
            queue.addLast(c);
        }

        StringBuilder sb= new StringBuilder();
        while (!queue.isEmpty()){
            sb.append(queue.removeFirst());
        }

        return sb.toString();
    }

    public String lexBuilder(String s ){
        StringBuilder str = new StringBuilder(s);
        int i=0;
        for(i=0; i<str.length()-1; i++){
            if(str.charAt(i)>str.charAt(i+1)){
                break;
            }
        }

        return str.deleteCharAt(i).toString();
    }
    public static void main(String[] args) {
        System.out.println(new LexicographicallySmallest().lexSmaller("abcde"));
    }
}
