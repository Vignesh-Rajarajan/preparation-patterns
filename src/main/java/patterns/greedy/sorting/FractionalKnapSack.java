package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * Problem: Maximize value in a knapsack of capacity W where items can be taken fractionally.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Discretize each item into small equal fractions.
 *  - Try every combination of fractions within capacity (or DP over capacity units).
 *  - Take the maximum value.
 * Time: O(huge / exponential), Space: O(W)
 * Why not enough: impractical; ratio sort is exact for the fractional case.
 *
 * Approach 2: Sort by Value/Weight Ratio + Greedy
 * Algorithm:
 *  - Build Item objects from value[] and weight[].
 *  - Sort items by value/weight ratio descending.
 *  - For each item, if item.weight <= W take it whole: totalValue += item.value, W -= item.weight.
 *  - Otherwise take the fraction W / item.weight of its value, set W = 0 and stop.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Why greedy works only for fractional: exchange argument on value density; it fails for 0/1 knapsack.
 *  - Sort by value/weight with a comparator that avoids floating-point errors (cross-multiply).
 *  - Edge cases: weight 0 items, capacity 0, capacity larger than all weights.
 *  - Return type double: format output precision.
 */
public class FractionalKnapSack {

    static class Item {
        int value;
        int weight;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    public double fractionalKnapsack(int W, int[] weight, int[] value, int n){

        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(value[i], weight[i]);
        }

        // Sort items by value-to-weight ratio in descending order
        //	Value	Weight	Value-to-Weight Ratio
        //   60	    10	  6.0
        //   100	20	  5.0
        //   120	30	  4.0
        //The Sorting (The "Greedy" Choice)You sort the items in descending order based on the ratio.
        // Item 1: $60/10 = 6.0$Item 2: $100/20 = 5.0$Item 3: $120/30 = 4.0$
        // Sorting ensures that as we iterate through the list,
        // we are always looking at the best possible option remaining.
        Arrays.sort(items, (a, b) -> Double.compare(b.value / (double) b.weight, a.value / (double) a.weight));

        double totalValue = 0.0;

        //You loop through the sorted items.
        // If the current item's weight is less than or equal to the remaining capacity
        // you take the whole thing.Action: totalValue += item.value;Update:
        // W -= item.weight; (Reduce the remaining space in your bag).
        for (Item item : items) {
            if (W <= 0) {
                break;
            }
            if (item.weight <= W) {
                totalValue += item.value;
                W -= item.weight;
            } else {
                //Eventually, you will encounter an item that is heavier than the remaining space in your bag ($item.weight > W$).
                // This is where Fractional Knapsack differs from 0/1 Knapsack.
                // Instead of skipping it, you take exactly what fits:
                // Calculation: (double) W / item.weight (This is the percentage of the item that fits).
                // Action: totalValue += item.value * percentage;
                totalValue += item.value * ((double) W / item.weight);
                W = 0;
            }
        }
        return totalValue;
    }
}
