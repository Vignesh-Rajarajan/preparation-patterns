package patterns.dp;

/**
 * Problem: Minimum cost to cover all travel days using 1-day, 7-day and 30-day passes (costs).
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - At each travel day recursively try the three passes: 1-day, 7-day and 30-day.
 *  - After buying a pass jump to the first travel day not covered by it.
 *  - Add the pass cost and take the minimum over the three choices.
 * Time: O(3^n) where n is the number of travel days, Space: O(n)
 * Why not enough: the same day index is reached through many pass combinations.
 *
 * Method: mincostTickets()   (Tabulation)
 * Algorithm:
 *  - State: daysDp[i] = min cost to cover travel up to day i.
 *  - Base: daysDp[0] = 0; mark travelDays[day] = true.
 *  - Transition: if not a travel day daysDp[i] = daysDp[i-1]; else min(daysDp[i-1] + cost[0], daysDp[max(0,i-7)] + cost[1], daysDp[max(0,i-30)] + cost[2]).
 *  - Answer: daysDp[lastDayTravel].
 * Time: O(lastDay), Space: O(lastDay)
 *
 * Method: mincostTicketsRecur()   (Memoization)
 * Algorithm:
 *  - State: dp[d] = min cost to cover travel from day 1 to day d.
 *  - Base: d <= 0 returns 0.
 *  - Transition: daily = rec(d-1) (+ costs[0] if willTravel[d]); weekly = rec(d-7) + costs[1]; monthly = rec(d-30) + costs[2]; take the min.
 *  - Answer: dp[totalDaysOfTravel].
 * Time: O(lastDay), Space: O(lastDay)
 *
 * Follow-ups / Watch out:
 *  - Follow-up: recover which passes were bought by recording the argmin per day.
 *  - Space optimise: only the last 30 days of dp are needed (circular buffer), or use a two-pointer / queue approach over the days array itself, giving O(days) time and O(1)-ish space.
 *  - Pitfall: dp is sized by the last travel day, so use Math.max(0, i - 7) to avoid negative indices.
 *  - If the day range is huge but days are few, index the dp by the days array instead of calendar days.
 */
public class MinCostTickets {

    //1,4,6,7,8,20
    //2,7,50
    public int mincostTickets(int[] days, int[] cost) {
        int lastDayTravel = days[days.length - 1];

        int[] daysDp = new int[lastDayTravel + 1];
        boolean[] travelDays = new boolean[lastDayTravel + 1];

        for (int day : days) {
            travelDays[day] = true;
        }

        for (int i = 1; i <= lastDayTravel; i++) {

            if (!travelDays[i]) {
                daysDp[i] = daysDp[i - 1];
            } else {
                int oneDayPass = daysDp[i - 1] + cost[0];
                int sevenDaysPass = daysDp[Math.max(0, i - 7)] + cost[1];
                int thirtyDayPass = daysDp[Math.max(0, i - 30)] + cost[2];

                daysDp[i] = Math.min(oneDayPass, Math.min(sevenDaysPass, thirtyDayPass));
            }
        }

        return daysDp[lastDayTravel];
    }


    private int recursionUtil(int totalDaysOfTravel, boolean[] willTravel, int[] costs, Integer[] dp) {
        if (totalDaysOfTravel <= 0) return 0;

        if (dp[totalDaysOfTravel] != null) return dp[totalDaysOfTravel];

        int daily;
        if (willTravel[totalDaysOfTravel]) {
            daily = recursionUtil(totalDaysOfTravel - 1, willTravel, costs, dp) + costs[0];// Corresponding to daily package
        } else {
            daily = recursionUtil(totalDaysOfTravel - 1, willTravel, costs, dp);// This is the case when we cant take daily package but still we need to make recursive call to change the state
        }

        int weekly = recursionUtil(totalDaysOfTravel - 7, willTravel, costs, dp) + costs[1];// Corresponding to weekly package
        int monthly = recursionUtil(totalDaysOfTravel - 30, willTravel, costs, dp) + costs[2];// Corresponding to monthly package
        dp[totalDaysOfTravel] = Math.min(daily, Math.min(weekly, monthly));
        return dp[totalDaysOfTravel];

    }

    // Time Complexity-: O(N)  Space Complexity -: O(366)
    public int mincostTicketsRecur(int[] days, int[] costs) {
        int totalDaysOfTravel = days[days.length - 1];
        boolean[] willTravel = new boolean[totalDaysOfTravel+1];
        for (int day : days) {
            willTravel[day] = true;
        }

        Integer[] dp = new Integer[totalDaysOfTravel+1];
        recursionUtil(totalDaysOfTravel, willTravel, costs, dp);
        return dp[totalDaysOfTravel];
    }


}
