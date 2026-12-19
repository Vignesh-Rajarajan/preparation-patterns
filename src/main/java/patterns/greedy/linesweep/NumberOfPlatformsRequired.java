package patterns.greedy.linesweep;

import java.util.Arrays;
import java.util.PriorityQueue;

//Goal: Find the minimum number of platforms needed so that no train has to wait for a platform.
//Approach: Determine the maximum number of overlapping intervals at any point in time.
/**
 * Problem: Find the minimum number of platforms so no train has to wait.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each train arrival time, count trains whose [arrival, departure] interval contains it.
 *  - The maximum count across all arrivals is the number of platforms.
 * Time: O(n^2), Space: O(1)
 * Why not enough: quadratic; sorting arrivals and departures gives O(n log n).
 *
 * Approach 2: Sort + Min Heap
 * Algorithm:
 *  - Pair arr[i] and dep[i] into trains and sort by arrival time.
 *  - Push the first departure into minHeap and set platformsNeeded = 1.
 *  - For each next train, compare currentArrival with earliestDeparture (minHeap.peek()).
 *  - If currentArrival > earliestDeparture reuse the platform (poll), else platformsNeeded++.
 *  - Push the train's departure into minHeap.
 * Time: O(n log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Equal arrival and departure times: usually a train departing at time t still occupies the platform at t (arrival must be strictly greater), clarify.
 *  - Alternative: sort arrivals and departures separately and sweep with two pointers.
 *  - Edge cases: single train, all trains overlapping, identical times.
 *  - Time given as HHMM ints: values like 0900 are fine as numbers.
 */
public class NumberOfPlatformsRequired {
    static int findPlatform(int arr[], int dep[]) {
        // Create an array of trains with arrival and departure times
        int[][] trains = new int[arr.length][2];
        for (int i = 0; i < arr.length; i++) {
            trains[i][0] = arr[i];
            trains[i][1] = dep[i];
        }

        // Sort the trains based on arrival time
        Arrays.sort(trains, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap to keep track of departure times
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(trains[0][1]);
        int platformsNeeded = 1;

        for (int i = 1; i < trains.length; i++) {
            int currentArrival = trains[i][0];
            int earliestDeparture = minHeap.peek();

            if (currentArrival > earliestDeparture) {
                minHeap.poll();
            } else {
                platformsNeeded++;
            }
            minHeap.offer(trains[i][1]);
        }

        return platformsNeeded;
    }
}
