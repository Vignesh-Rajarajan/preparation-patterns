package patterns.dp;

/**
 * Problem: Minimum copy-all / paste operations to get exactly n 'A's starting from one 'A'.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively simulate the clipboard: at every state (current count, clipboard) either copy all or paste.
 *  - Paste adds clipboard to the count; copy sets clipboard to the current count.
 *  - Stop when the count equals n and keep the minimum number of operations; prune when count > n.
 * Time: O(2^n) in the worst case, Space: O(n)
 * Why not enough: the (count, clipboard) pairs repeat heavily and the factor structure of n is ignored.
 *
 * Method: minSteps()   (Tabulation)
 * Algorithm:
 *  - State: dp[i] = min steps to get i 'A's.
 *  - Base: dp[1] = 0; dp[i] = i by default (prime numbers).
 *  - Transition: even i: dp[i/2] + 2; odd i: for each factor j <= sqrt(i), dp[i/j] + 1 (copy) + (j-1) (pastes).
 *  - Answer: dp[n].
 * Time: O(n sqrt(n)), Space: O(n)
 *
 * Method: minStepRecurs()   (Memoization)
 * Algorithm:
 *  - State: dp[n] = min steps to get n 'A's.
 *  - Base: n == 1 returns 0; default min = n.
 *  - Transition: for each factor i <= sqrt(n), min(minStepRecurs(n/i) + 1 + (i-1)).
 *  - Answer: minStepRecurs(n).
 * Time: O(n sqrt(n)), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Optimal answer equals the sum of the prime factors of n (n == 1 gives 0), which gives O(sqrt(n)) with factorisation and O(1) space.
 *  - Pitfall: the tabulation special-cases even i using dp[i/2] + 2, which is correct but the general factor loop must start at 2 and only consider j <= sqrt(i).
 *  - The memo array is sized 1001 so it only works for n <= 1000.
 *  - Edge case: n == 1 needs 0 steps; a prime n needs exactly n steps.
 */
public class TwoKeysKeyBoard {

    /**
     * the idea is if i is even(i%2), go to the i/2 position and add 2 (1- for copy and 1- for paste)
     * if i is odd, we need to check what other odd is factor of i, initialise j and iterate till sqrt(i)
     * if we find i%j==0 then we go to i%j position and add 1-for copy and j-1 for paste
     * for e.x if i=9 we find j=3 (i%3==0), we go to i/j (3rd position which has 'AAA') and copy and paste it 2 times
     * i=3(AAA), copy and paste 2 times (AAA-AAA-AAA) we get 9 items
     *
     */
    public static int minSteps(int n) {
        int[] dp = new int[n+1];
        dp[1]=0;
        for(int i=2;i<=n;i++){
            dp[i] = i; // this is for prime numbers
            if(i%2==0){
                dp[i] = dp[i/2]+1+1; // 1 for copy + 1 for paste
            }else{
                for(int j=2;j<=Math.sqrt(i);j++){
                    if(i%j==0){
                        dp[i] = Math.min(dp[i], dp[i/j] + 1 + j-1); //1 for copy and (j-1) for paste
                    }
                }
            }

        }
        return dp[n];
    }

    int[] dp = new int[1001];
    public int minStepRecurs(int n) {
        if(n==1) return 0;
        if(dp[n]!=0) return dp[n];
        int min=n;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                min = Math.min(min, minStepRecurs(n/i) + 1 + i-1); //1 for copy and (i-1) for paste
            }
        }
        dp[n] = min;
        return min;
    }

    public static void main(String[] args) {
        System.out.println(minSteps(9));
    }
}
