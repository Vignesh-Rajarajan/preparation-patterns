package patterns.dp.intervaldp;
/**
 * http://www.geeksforgeeks.org/dynamic-programming-set-24-optimal-binary-search-tree/
 */
/**
 * Problem: Minimum search cost of an optimal binary search tree for sorted keys with given access frequencies.
 * http://www.geeksforgeeks.org/dynamic-programming-set-24-optimal-binary-search-tree/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Try every key as the root of the BST for the key range i..j.
 *  - Recursively compute the cost of the left and right subtrees.
 *  - Add the sum of all frequencies in i..j (each key goes one level deeper) and take the minimum root.
 * Time: O(2^n) / exponential, Space: O(n)
 * Why not enough: the same key ranges recur; interval DP computes each once.
 *
 * Approach 2: Interval Tabulation
 * Algorithm:
 *  - State: T[i][j] = min search cost of a BST built from keys i..j.
 *  - Base: T[i][i] = freq[i].
 *  - Transition: for length l = 2..n, T[i][j] = min over root k of sum(freq[i..j]) + T[i][k-1] + T[k+1][j].
 *  - Answer: T[0][n-1].
 * Time: O(n^3), Space: O(n^2)
 *
 * Follow-ups / Watch out:
 *  - Knuth's optimisation (root[i][j-1] <= root[i][j] <= root[i+1][j]) reduces O(n^3) to O(n^2).
 *  - Use prefix sums for getSum to avoid recomputing range sums.
 *  - Follow-up: reconstruct the actual tree from stored roots.
 *  - Pitfall: input keys must be sorted; empty ranges cost 0.
 */
public class OptimalTreeSearch {

    public int minCost(int input[], int freq[]){
        int T[][] = new int[input.length][input.length];
        
        for(int i=0; i < T.length; i++){
            T[i][i] = freq[i];
        }
        
        for(int l = 2; l <= input.length; l++){
            for(int i=0; i <= input.length-l; i++){
                int j = i + l -1;
                T[i][j] = Integer.MAX_VALUE;
                int sum = getSum(freq, i, j);
                
                for(int k=i; k <= j; k++){
                     int val = sum + (k-1 < i ? 0 : T[i][k-1]) +
                            (k+1 > j ? 0 : T[k+1][j]) ;
                     if(val < T[i][j]){
                         T[i][j] = val;
                     }
                }
            }
        }
        return T[0][input.length-1];
    }
    
    private int getSum(int freq[], int i, int j){
        int sum = 0;
        for(int x = i; x <= j; x++){
            sum += freq[x];
        }
        return sum;
    }
 
    
    public static void main(String args[]){
        int input[] = {10,12,20,35,46};
        int freq[] = {34,8,50,21,16};
        OptimalTreeSearch ots = new OptimalTreeSearch();
        System.out.println(ots.minCost(input, freq));
    }
}