package patterns.dp.stocks;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-i
 *
 * Problem: Maximise profit when you may buy and sell the stock any number of times (one share held at a time).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recurse from day 0 with a flag: holding a share or not.
 *  - If not holding: choose to buy today or skip.
 *  - If holding: choose to sell today or skip.
 *  - Return the maximum total profit.
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: exponential; the greedy sum of rises or a 2-state DP is O(n).
 *
 * Approach 2: Greedy (sum of all upward moves)
 * Algorithm:
 *  - Loop i from 0 to prices.length - 2.
 *  - If prices[i + 1] > prices[i], add the difference prices[i + 1] - prices[i] to total.
 *  - Skip falling days.
 *  - Return total.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Equivalent to summing every positive price difference; no need to find actual peaks and valleys.
 *  - Return the buy/sell days by tracking valley and peak indices.
 *  - Variations change the recurrence: transaction fee, cooldown, at most k transactions.
 *  - Empty or single-price input returns 0.
 */
public class BuyAndSellStockAnytime {

    public int maxProfit(int[] prices) {
        int total = 0;
        for (int i = 0; i < prices.length - 1; i++) {
            if (prices[i + 1] > prices[i]) {
                total += prices[i + 1] - prices[i];
                System.out.println(prices[i + 1] +" - "+ prices[i] +" = "+(prices[i + 1] - prices[i]));
            }
        }
        return total;
    }



    public static void main(String[] args) {
        BuyAndSellStockAnytime stock = new BuyAndSellStockAnytime();
        int[] arr = {200, 180, 260, 310, 40, 535, 695};
        System.out.println(stock.maxProfit(arr));
    }
}
