package patterns.graphs;

import java.util.*;

//https://leetcode.com/problems/reconstruct-itinerary/
/**
 * Problem: Rebuild a flight itinerary starting at JFK that uses all tickets once and is lexically smallest.
 * Link: https://leetcode.com/problems/reconstruct-itinerary/
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Build a graph of tickets and try every ordering of destinations from JFK with backtracking.
 *  - Stop a branch when a ticket is reused or no ticket is left.
 *  - Among valid itineraries use all tickets, keep the lexically smallest.
 * Time: O(E!) in the worst case, Space: O(E)
 * Why not enough: backtracking tries many orderings, Hierholzer solves it in O(E log E).
 *
 * Approach 2: Hierholzer's algorithm (DFS post-order)
 * Algorithm:
 *  - Build targets: map each source airport to a PriorityQueue of destinations (lexical order).
 *  - Call visit("JFK", targets, route).
 *  - In visit, while the airport has destinations, poll the smallest nextAirport (removing the ticket) and recurse.
 *  - When stuck, add the airport to the front of route (post-order handles dead ends).
 *  - route then holds the final itinerary.
 * Time: O(E log E), Space: O(E)
 *
 * Follow-ups / Watch out:
 *  - A valid itinerary is guaranteed to exist (Eulerian path); without that guarantee you need a degree check.
 *  - Multiple tickets for the same pair are allowed, so use a multiset / PriorityQueue with removal.
 *  - Dead-end airports go to the route first, hence the reversed construction.
 *  - Directed graph: do not add the reverse edge.
 */
public class ReconstructItenary {

    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> targets = new HashMap<>();
        List<String> route = new LinkedList<>();
        // 1. Build the graph
        for (List<String> ticket : tickets) {
            //Instead of a visited boolean array for the cities,
            // the queue doubles down as a visited list since we are polling from it .
            targets.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>())
                    .add(ticket.get(1));
        }

        // 2. Start DFS from JFK
        visit("JFK", targets, route);

        return route;
    }

    //THE FLY PHASE (Keep flying forward until stuck)
    //    While FlightBoard[airport] has destinations left:
    //
    //        NextCity = Remove the first destination from FlightBoard[airport]
    //
    //        Call Visit(NextCity)  <-- RECURSION HAPPENS HERE
    //
    //    4. THE RECORD PHASE (Backtracking)
    //    // We only reach this line when there are no flights left from 'airport'
    //    // or we have returned from all future flights.
    //
    //    Add 'airport' to the FRONT of 'Itinerary'
    void visit(String airport, Map<String, PriorityQueue<String>> targets, List<String> route) {
        // 3. While there are outgoing flights from this airport...
        while (targets.containsKey(airport) && !targets.get(airport).isEmpty()) {
            // Pick the lexically smallest destination and REMOVE it from the graph
            String nextAirport = targets.get(airport).poll();
            visit(nextAirport, targets, route);
        }

        // 4. Add to head of linked list (Post-order traversal)
        // This effectively builds the list backwards, handling dead ends correctly.
        route.add(0, airport);
    }


}
    
