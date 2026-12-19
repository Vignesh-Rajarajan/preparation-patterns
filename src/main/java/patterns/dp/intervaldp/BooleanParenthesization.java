package patterns.dp.intervaldp;

/**
 * Problem: Count the ways to parenthesize a boolean expression of symbols (T/F) and operators (&, |, ^) so it evaluates to true.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every operator as the last one evaluated.
 *  - Recursively count ways the left and right parts evaluate to true / false.
 *  - Combine counts by the operator truth table (&, |, ^) and sum over all operators.
 * Time: O(Catalan(n)), Space: O(n)
 * Why not enough: the same symbol ranges are solved again and again.
 *
 * Approach 2: Interval Tabulation
 * Algorithm:
 *  - State: T[i][j] / F[i][j] = ways symbols i..j evaluate to true / false.
 *  - Base: T[i][i] = 1 if symb[i] == 'T'; F[i][i] = 1 if 'F'.
 *  - Transition: for gap 1..n-1 and split k, combine T/F of [i..k] and [k+1..j] by oper[k] ('&', '|' or '^').
 *  - Answer: T[0][n-1].
 * Time: O(n^3), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Both true and false counts are needed per interval because XOR and AND depend on them.
 *  - Overflow: counts grow like Catalan numbers; use long or modulo as the problem requires.
 *  - Follow-up: print the actual parenthesisations, or count ways to get false.
 *  - Edge case: a single symbol returns 1 for 'T' and 0 for 'F'.
 */
class BooleanParenthesization {
	static int countParenth(char[] symb, char[] oper, int n) {
		int[][] F = new int[n][n];
		int[][] T = new int[n][n];

		// Fill diagonal entries first
		// All diagonal entries in T[i][i]
		// are 1 if symbol[i] is T (true).
		// Similarly, all F[i][i] entries
		// are 1 if symbol[i] is F (False)
		for (int i = 0; i < n; i++) {
			F[i][i] = (symb[i] == 'F') ? 1 : 0;
			T[i][i] = (symb[i] == 'T') ? 1 : 0;
		}

		// Now fill T[i][i+1], T[i][i+2],
		// T[i][i+3]... in order And F[i][i+1],
		// F[i][i+2], F[i][i+3]... in order
		for (int gap = 1; gap < n; ++gap) {
			for (int i = 0, j = gap; j < n; ++i, ++j) {
				T[i][j] = F[i][j] = 0;
				for (int g = 0; g < gap; g++) {
					// Find place of parenthesization
					// using current value of gap
					int k = i + g;

					// Store Total[i][k] and Total[k+1][j]
					int tik = T[i][k] + F[i][k];
					int tkj = T[k + 1][j] + F[k + 1][j];

					// Follow the recursive formulas
					// according to the current operator
					if (oper[k] == '&') {
						T[i][j] += T[i][k] * T[k + 1][j];
						F[i][j] += (tik * tkj - T[i][k] * T[k + 1][j]);
					}
					if (oper[k] == '|') {
						F[i][j] += F[i][k] * F[k + 1][j];
						T[i][j] += (tik * tkj - F[i][k] * F[k + 1][j]);
					}
					if (oper[k] == '^') {
						T[i][j] += F[i][k] * T[k + 1][j] + T[i][k] * F[k + 1][j];
						F[i][j] += T[i][k] * T[k + 1][j] + F[i][k] * F[k + 1][j];
					}
				}
			}
		}
		return T[0][n - 1];
	}

	public static void main(String[] args) {
		char symbols[] = "TTFT".toCharArray();
		char operators[] = "|&^".toCharArray();
		int n = symbols.length;

		// There are 4 ways
		// ((T|T)&(F^T)), (T|(T&(F^T))),
		// (((T|T)&F)^T) and (T|((T&F)^T))
		System.out.println(countParenth(symbols, operators, n));
	}
}