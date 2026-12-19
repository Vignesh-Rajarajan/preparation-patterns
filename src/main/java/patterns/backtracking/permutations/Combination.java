package patterns.backtracking.permutations;

import java.util.*;

/**
 * Problem: Print all combinations of the characters of a string (handling repeated characters).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Treat each position of the (multi)set as in or out and generate all 2^n subsets.
 *  - Build the string of every subset.
 *  - Insert each into a set to remove duplicates caused by repeated characters.
 * Time: O(2^n * n), Space: O(2^n * n)
 * Why not enough: it generates duplicates and needs a set; using character counts yields each distinct combination exactly once.
 *
 * Approach 2: Backtracking with Character Counts
 * Algorithm:
 *  - Count characters in a sorted TreeMap and copy them into the arrays str and count.
 *  - combination() prints result up to the current level at every call.
 *  - For i from pos to str.length-1 with count[i] != 0, put str[i] at result[level] and decrement count[i].
 *  - Recurse with level + 1, then restore count[i].
 * Time: O(2^n * n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Repeated characters: counts per distinct char avoid duplicate output, e.g. "aab" gives a, aa, aab, ab, b once each.
 *  - Empty combination: this prints the result at each call, so decide whether the empty string should be printed.
 *  - Order of output depends on TreeMap sorting; unsorted input would print differently.
 *  - Combination (order does not matter) vs permutation (order matters) are produced by the pos parameter.
 */
public class Combination {

	public void combination(char input[]) {
		Map<Character, Integer> countMap = new TreeMap<>();
		for (char ch : input) {
			countMap.compute(ch, (key, val) -> {
				if (val == null) {
					return 1;
				} else {
					return val + 1;
				}
			});
		}
		char str[] = new char[countMap.size()];
		int count[] = new int[countMap.size()];
		int index = 0;
		for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
			str[index] = entry.getKey();
			count[index] = entry.getValue();
			index++;
		}
		char[] output = new char[input.length];
		combination(str, count, 0, output, 0);
	}

	private void combination(char[] str, int[] count, int level, char[] result, int pos) {
		print(result, level);
		for (int i = pos; i < str.length; i++) {
			if (count[i] != 0) {
				result[level] = str[i];
				count[i]--;
				combination(str, count, level + 1, result, pos);
				count[i]++;
			}
		}
	}

	private void print(char result[], int pos) {
		for (int i = 0; i < pos; i++) {
			System.out.print(result[i] + " ");
		}
		System.out.println();
	}

	public static void main(String args[]) {
		Combination c = new Combination();
		c.combination("abc".toCharArray());
	}

}