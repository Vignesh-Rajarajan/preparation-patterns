package patterns.backtracking.permutations;

import java.util.Map;
import java.util.TreeMap;

/**
 * Problem: Print all distinct permutations, combinations, and prefix-permutations of a string with repeated characters.
 *
 * Approach 1: Brute Force: generate all and dedupe (not implemented here)
 * Algorithm:
 *  - Generate all n! permutations by swapping characters in place.
 *  - Convert each to a string and insert it into a set to remove duplicates.
 *  - Combinations: generate all 2^n subsets and dedupe the same way.
 * Time: O(n * n!) plus set cost, Space: O(n * n!)
 * Why not enough: duplicates are produced then removed; count-based backtracking never generates them.
 *
 * Approach 2: Backtracking with Character Counts
 * Algorithm:
 *  - Count characters in a sorted TreeMap and copy them into str[] and count[].
 *  - permutate(): at each level, for every i with count[i] != 0, place str[i] in result[level], decrement count[i], recurse with level + 1, then restore.
 *  - combination(): same, but loop starts from pos and recurses with i so order is not repeated; print the result at each call.
 *  - permutationAndCombination(): same as permutate but prints result at every level.
 * Time: O(n * n!), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Repeated characters: count-based generation avoids duplicate output without a set.
 *  - Output size: n! permutations (fewer with repeats); printing dominates time.
 *  - permute() builds counts from a sorted TreeMap, so output is in lexicographic order.
 *  - Alternative with a sorted array: swap-based permutations need extra duplicate checks to stay unique.
 */
public class PermutationAndCombination {

	public static void main(String args[]) {
		PermutationAndCombination sp = new PermutationAndCombination();
		sp.permute("ABC".toCharArray());

	}

	private void permute(char[] charArray) {
		Map<Character, Integer> map = new TreeMap<>();
		for (char ch : charArray) {
			map.compute(ch, (key, val) -> {
				if (val == null) {
					return 1;
				} else {
					return val + 1;
				}
			});
		}

		char[] str = new char[charArray.length];
		int[] count = new int[charArray.length];
		int index = 0;
		for (Map.Entry<Character, Integer> ch : map.entrySet()) {
			str[index] = ch.getKey();
			count[index] = ch.getValue();
			index++;
		}

		char[] result = new char[charArray.length];

		permutate(str, count, 0, result);
		System.out.println("++++++++++++++++");
		combination(str, count, 0, new char[charArray.length], 0);
		System.out.println("++++++++++++++++");
		permutationAndCombination(str, count, 0, result);

	}

	private void permutate(char[] str, int[] count, int level, char[] result) {
		if (level == result.length) {
			System.out.println(result);
			return;
		}

		for (int i = 0; i < str.length; i++) {
			if (count[i] != 0) {
				result[level] = str[i];
				count[i]--;
				permutate(str, count, level + 1, result);
				count[i]++;
			}
		}
	}

	private void print(char[] result, int level) {
		for (int i = 0; i < level; i++) {
			System.out.print(result[i] + " ");
		}
		System.out.println();
	}

	private void permutationAndCombination(char[] str, int[] count, int level, char[] result) {
		print(result, level);
		for (int i = 0; i < str.length; i++) {
			if (count[i] != 0) {
				result[level] = str[i];
				count[i]--;
				permutationAndCombination(str, count, level + 1, result);
				count[i]++;
			}
		}
	}

	private void combination(char[] str, int[] count, int level, char[] result, int pos) {
		print(result, level);
		for (int i = pos; i < str.length; i++) {
			if (count[i] != 0) {
				result[level] = str[i];
				count[i]--;
				combination(str, count, level + 1, result, i);
				count[i]++;
			}
		}
	}
}
