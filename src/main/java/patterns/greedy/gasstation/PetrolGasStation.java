package patterns.greedy.gasstation;

/**
 * Problem: Find the starting gas station index to complete a circular tour, or -1 if impossible.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each station i as start, simulate the full circular trip.
 *  - Maintain tank += gas[j] - cost[j] while moving to the next station.
 *  - If tank never drops below 0 for n stations, return i.
 * Time: O(n^2), Space: O(1)
 * Why not enough: restarts from every station; the single pass skips failed starts.
 *
 * Approach 2: Greedy Single Pass
 * Algorithm:
 *  - Compute sumGas and sumCost; return -1 if sumGas < sumCost.
 *  - Scan i adding gas[i] - cost[i] to tank.
 *  - If tank < 0, the current start fails: set start = i + 1 and reset tank = 0.
 *  - Return start.
 * Time: O(n), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Why can we skip to i + 1 on failure? Any start between the old start and i would also fail at i since it begins with a non-negative tank.
 *  - Why is a solution unique when sumGas >= sumCost? Total surplus is non-negative, so the point after the lowest prefix is valid.
 *  - Edge cases: single station, sumGas == sumCost, zero costs, multiple valid starts (problem guarantees uniqueness).
 *  - Pitfall: forgetting the global sum check.
 */
public class PetrolGasStation {

    // gas means amount of gas which we have in our car
    // cost means amount of gas to reach next station
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int sumGas = 0;
        int sumCost = 0;
        int start = 0;
        int tank = 0;
        for (int i = 0; i < gas.length; i++) {
            sumGas += gas[i];
            sumCost += cost[i];
        }
        if (sumGas < sumCost) {
            return -1;
        }

        for (int i = 0; i < gas.length; i++) {
            tank += gas[i] - cost[i];
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return start;
    }

    public static void main(String[] args) {

        int[] gas = { 4, 6, 7, 4 };
        int[] cost = { 6, 5, 3, 5 };
        int start = canCompleteCircuit(gas, cost);
        System.out.println(start == -1 ? "No Solution" : "Start = " + start);
    }
}
