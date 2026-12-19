package patterns.graphs.unionfind;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Given the predator of each animal (-1 for none), compute the minimum number of groups.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each animal i, walk up its predator chain to -1 counting the length.
 *  - Take the longest chain over all animals (the minimum groups needed).
 *  - No caching is used, so shared chains are re-walked.
 * Time: O(n^2), Space: O(1)
 * Why not enough: chains shared by many animals are re-walked; memoising depth makes it O(n).
 *
 * Approach 2: Depth of predator chain (memoised)
 * Algorithm:
 *  - predators[i] is the animal that eats i (-1 if none); a group may not hold an animal with any of its ancestors.
 *  - So the answer is the length of the longest chain animal -> predator -> ... -> -1.
 *  - findDepth(i) = 1 + findDepth(predators[i]) (0 for -1), cached in depth[].
 *  - Return the max depth over all animals.
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - A cycle in predator relations would loop forever - clarify whether the input is guaranteed acyclic.
 *  - Group count equals the longest chain, not the number of connected components.
 *  - Deep chains may overflow a recursive findDepth; use iteration for large n.
 *  - If many animals have predator -1, they form separate chains and each depth is 1.
 */
public class PredatorDisjointSet {

	// depth of the longest predator chain = minimum groups (an animal can't share a group with any ancestor)
	public static int minimumGroups(List<Integer> predators) {
		int n = predators.size();
		int[] depth = new int[n];
		int result = 0;
		for (int i = 0; i < n; i++) {
			result = Math.max(result, findDepth(i, predators, depth));
		}
		return result;
	}

	private static int findDepth(int animal, List<Integer> predators, int[] depth) {
		if (depth[animal] != 0) {
			return depth[animal];
		}
		int predator = predators.get(animal);
		depth[animal] = 1 + (predator == -1 ? 0 : findDepth(predator, predators, depth));
		return depth[animal];
	}

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(-1);
		list.add(8);
		list.add(6);
		list.add(0);
		list.add(7);
		list.add(3);
		list.add(8);
		list.add(9);
		list.add(-1);
		list.add(6);
		System.out.println(minimumGroups(list)); // 5
	}
}
