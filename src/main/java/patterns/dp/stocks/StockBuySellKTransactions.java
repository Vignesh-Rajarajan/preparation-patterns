package patterns.dp.stocks;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

/**
 * Date 12/22/2015
 *
 * @author Tushar Roy
 * <p>
 * Time complexity - O(number of transactions * number of days) Space
 * complexity - O(number of transactions * number of days)
 * <p>
 * https://leetcode.com/discuss/15153/a-clean-dp-solution-which-generalizes-to-k-transactions
 * https://www.youtube.com/watch?v=Pw6lrYANjz4&t=1228s
 */
/**
 * Problem: Maximum profit from at most K buy-sell transactions.
 *
 * Method: maxProfit(prices, K)
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse over days with a holding flag and the remaining transaction count K.
 *  - Not holding: buy or skip; holding: sell (txn - 1) or skip.
 *  - Return the best profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; table T[i][j] stores (transactions, day).
 *
 * Approach 2: Tabulation with running maxDiff
 * Algorithm:
 *  - State: T[i][j] = max profit with at most i transactions up to day j.
 *  - Base case: T[0][*] = 0 and T[*][0] = 0.
 *  - Transition: T[i][j] = max(T[i][j-1], prices[j] + maxDiff), with maxDiff = max(maxDiff, T[i-1][j] - prices[j]).
 *  - printActualSolution backtracks T to print buy/sell prices; answer = T[K][n-1].
 * Time: O(K * n), Space: O(K * n)
 *
 * Method: maxProfitSpaceEfficient()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Same recursion: day, holding, transactions left.
 *  - Each buy/sell pair consumes one transaction.
 *  - Return the max profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; the buy[]/sell[] arrays keep only O(k) state.
 *
 * Approach 2: Space-Optimised DP
 * Algorithm:
 *  - If k >= n / 2, sum every positive price rise (unlimited transactions).
 *  - State: buy[i] = best balance after the i-th buy; sell[i] = best profit after the i-th sell; buy initialised to MIN_VALUE.
 *  - For each price and i in 1..k: buy[i] = max(buy[i], sell[i-1] - price); sell[i] = max(sell[i], buy[i] + price).
 *  - Answer = sell[k].
 * Time: O(n * k), Space: O(k)
 *
 * Method: maxProfit(k, prices)
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Choose the pair of buy and sell days for every transaction, recursively.
 *  - Pick transactions left to right so they do not overlap.
 *  - Return the max total profit.
 * Time: O(n^(2k)) naive, Space: O(k)
 * Why not enough: exponential in k; the table with a transition scan is O(k * n^2), maxDiff makes it O(k * n).
 *
 * Approach 2: Tabulation (O(n^2 * k) brute transition)
 * Algorithm:
 *  - Same k >= n / 2 shortcut as above.
 *  - State: dp[i][priceDay] = max profit with at most i transactions in the first priceDay days.
 *  - Transition: max(dp[i][priceDay-1], prices[priceDay-1] - prices[m] + dp[i-1][m]) over all buy days m < priceDay.
 *  - Answer = dp[k][prices.length].
 * Time: O(k * n^2), Space: O(k * n)
 *
 * Method: maxProfitRecursive()
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Plain recursion on (day, holding, transactions left) with no cache.
 *  - Not holding: buy or skip; holding: sell or skip.
 *  - Return the best profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; dp[idx][flag][txn] caches the states.
 *
 * Approach 2: Memoization (recursionHelper)
 * Algorithm:
 *  - State: dp[idx][canSell][txn] = best profit from day idx with txn transactions left.
 *  - Base case: idx >= prices.length or txn == 0 -> 0.
 *  - Not holding: max(-prices[idx] + rec(idx+1, 1, txn), rec(idx+1, 0, txn)); holding: max(prices[idx] + rec(idx+1, 0, txn-1), rec(idx+1, 1, txn)).
 *  - Answer = recursionHelper(prices, 0, 0, k, dp).
 * Time: O(n * k), Space: O(n * k)
 *
 * Follow-ups / Watch out:
 *  - If k >= n/2 the limit is irrelevant, so treat it as unlimited transactions (sum of rises); this avoids huge tables.
 *  - Print the actual transactions by backtracking T (printActualSolution) or via the dp choices.
 *  - Space-optimised arrays buy[] and sell[] keep O(k) memory; initialise buy to MIN_VALUE carefully (overflow when subtracting).
 *  - k = 0 or fewer than 2 prices -> 0.
 */
public class StockBuySellKTransactions {

    public int maxProfit(int prices[], int K) {
        if (K == 0 || prices.length == 0) {
            return 0;
        }
        int[][] T = new int[K + 1][prices.length];

        for (int i = 1; i < T.length; i++) {
            int maxDiff = -prices[0];
            for (int j = 1; j < T[0].length; j++) {
                T[i][j] = Math.max(T[i][j - 1], prices[j] + maxDiff);
                maxDiff = Math.max(maxDiff, T[i - 1][j] - prices[j]);
            }
        }

        System.out.println(Arrays.deepToString(T));
        printActualSolution(T, prices);
        return T[K][prices.length - 1];
    }

    public int maxProfitSpaceEfficient(int k, int[] prices) {
        int n = prices.length;
        if (k >= n / 2) { //if k >= n/2, then you can make maximum number of transactions
            int maxProfit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    maxProfit += prices[i] - prices[i - 1];
                }
            }
            return maxProfit;
        }
        int[] buy = new int[k + 1], sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);
        for (int price : prices) {
            for (int i = 1; i <= k; i++) {
                buy[i] = Math.max(buy[i], sell[i - 1] - price);
                sell[i] = Math.max(sell[i], buy[i] + price);
            }
        }
        return sell[k];
    }

    public int maxProfit(int k, int[] prices) {
        int[][] dp = new int[k + 1][prices.length + 1];

        int n = prices.length;
        if (n <= 1) {
            return 0;
        }
        if (k >= n / 2) { //if k >= n/2, then you can make maximum number of transactions
            int maxProfit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    maxProfit += prices[i] - prices[i - 1];
                }
            }
            return maxProfit;
        }

        for (int i = 1; i <= k; i++) {
            for (int priceDay = 1; priceDay <= prices.length; priceDay++) {

                int notTransactingAtPriceDay = dp[i][priceDay - 1];

                for (int m = 0; m < priceDay; m++) {
                    int transactionTillPriceDay = prices[priceDay - 1] - prices[m]; //[priceDay-1] because priceday begins at 1
                    /*
                     *  previous transaction till m,
                     *  because if we are buy at m '(prices[priceDay - 1] - prices[m])',
                     *  we should've completed transaction till m 'dp[i - 1][m]'
                     */
                    int previousTransactionTillM = dp[i - 1][m];
                    int temp = Math.max(notTransactingAtPriceDay, transactionTillPriceDay + previousTransactionTillM);
                    dp[i][priceDay] = Math.max(dp[i][priceDay], temp);
                }
            }
        }
        return dp[k][prices.length];
    }


    public void printActualSolution(int T[][], int prices[]) {
        int i = T.length - 1;
        int j = T[0].length - 1;

        Deque<Integer> stack = new LinkedList<>();
        while (true) {
            if (i == 0 || j == 0) {
                break;
            }
            if (T[i][j] == T[i][j - 1]) {
                j = j - 1;
            } else {
                stack.addFirst(j);
                int maxDiff = T[i][j] - prices[j];
                for (int k = j - 1; k >= 0; k--) {
                    if (T[i - 1][k] - prices[k] == maxDiff) {
                        i = i - 1;
                        j = k;
                        stack.addFirst(j);
                        break;
                    }
                }
            }
        }

        while (!stack.isEmpty()) {
            System.out.println("Buy at price " + prices[stack.pollFirst()]);
            System.out.println("Sell at price " + prices[stack.pollFirst()]);
        }

    }
    public int maxProfitRecursive(int k, int[] prices) {
        Integer[][][] dp = new Integer[prices.length+1][2][k+1];
        return recursionHelper(prices,0,0,k,dp);
    }

    public int recursionHelper(int[] prices, int idx,int canSell, int txn,Integer[][][] dp){
        if(idx>=prices.length || txn==0 ) return 0;
        if(dp[idx][canSell][txn]!=null) return dp[idx][canSell][txn];
        if(canSell==0){

            int buy = -prices[idx]+recursionHelper(prices,idx+1,1,txn,dp);
            int notBuy = recursionHelper(prices,idx+1,0,txn,dp);
            return dp[idx][canSell][txn]=Math.max(buy,notBuy);
        }else{
            int sell = prices[idx]+recursionHelper(prices,idx+1,0,txn-1,dp);
            int notSell = recursionHelper(prices,idx+1,1,txn,dp);
            return dp[idx][canSell][txn]=Math.max(sell,notSell);
        }
    }

    public static void main(String args[]) {
        StockBuySellKTransactions sbt = new StockBuySellKTransactions();
        int prices[] = {2, 5, 7, 1, 4, 3, 1, 3};

        System.out.println("Max profit fast solution " + sbt.maxProfit(prices, 3));
    }
}
