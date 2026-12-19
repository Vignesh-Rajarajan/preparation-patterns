package patterns.design.general;

import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/design-underground-system/
 *
 * tricky
 */
/**
 * https://leetcode.com/problems/design-underground-system/
 * Problem: Design an underground system tracking check-ins/check-outs and average travel times between stations.
 *
 * Approach 1: Brute Force - List of Completed Trips (not implemented here)
 * Algorithm:
 *  - Keep a HashMap id -> (station, time) for passengers currently in the system.
 *  - checkIn: store the entry.
 *  - checkOut: remove the entry and append a trip record (start, end, duration) to a list.
 *  - getAverageTime: scan all trips, sum the durations that match start and end, and divide by the count.
 * Time: checkIn/out O(1), average O(trips), Space: O(trips)
 * Why not enough: each average query scans the full trip history.
 *
 * Approach 2: Two HashMaps (Passengers and Routes)
 * Algorithm:
 *  - passengerDetails maps id -> Passenger (start station/time); routeDetails maps "start , end" -> Route (total time, trips).
 *  - checkIn(id, stationName, t): create/get the Passenger and record the start station and time.
 *  - checkOut(id, stationName, t): record the end, build routeKey, and call Route.addTotalTiming(startTime, endTime); then remove the passenger.
 *  - getAverageTime(start, end): return totalTravelTime / numberOfTravels of that Route.
 * Time: O(1) per operation, Space: O(passengers + routes)
 *
 * Follow-ups / Watch out:
 *  - Keep running total and count per route instead of all trips.
 *  - Use double division for the average; a passenger checks in only once before checking out.
 *  - Route key like "A,B" can collide if names contain the separator - use a pair key.
 *  - Duplicate check-in without check-out, and concurrency on shared route totals.
 */
public class UndergroundSystem {

    Map<Integer, Passenger> passengerDetails;
    Map<String, Route> routeDetails;

    public UndergroundSystem() {
        this.passengerDetails = new HashMap<>();
        this.routeDetails = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        passengerDetails.putIfAbsent(id, new Passenger(id));
        passengerDetails.get(id).checkin(stationName, t);
    }

    public void checkOut(int id, String stationName, int t) {
        if (!passengerDetails.containsKey(id)) return;

        Passenger pass = passengerDetails.get(id);
        pass.checkout(stationName, t);

        String routeKey = pass.startStation + " , " + pass.endStation;
        routeDetails.putIfAbsent(routeKey, new Route(pass.startStation, pass.endStation));

        routeDetails.get(routeKey).addTotalTiming(pass.startTime, pass.endTime);
        passengerDetails.remove(id);
    }

    public double getAverageTime(String startStation, String endStation) {
        return routeDetails.get(startStation + " , " + endStation).avgTimeTaken();
    }


    static class Passenger {

        int passengerId;
        String startStation;
        String endStation;
        int startTime;
        int endTime;

        public Passenger(int passengerId) {
            this.passengerId = passengerId;
        }

        public void checkin(String startStation, int startTime) {
            this.startStation = startStation;
            this.startTime = startTime;
        }

        public void checkout(String endStation, int endTime) {
            this.endStation = endStation;
            this.endTime = endTime;
        }
    }

    static class Route {
        String startStation;
        String endStation;
        long totalTravelTime;
        int numberOfTravels;

        public Route(String startStation, String endStation) {
            this.startStation = startStation;
            this.endStation = endStation;
            this.totalTravelTime = 0;
            this.numberOfTravels = 0;
        }

        public void addTotalTiming(int startTime, int endTime) {
            this.totalTravelTime += (endTime - startTime);
            numberOfTravels++;
        }

        public double avgTimeTaken() {
            return (double) totalTravelTime / numberOfTravels;
        }

    }
}

