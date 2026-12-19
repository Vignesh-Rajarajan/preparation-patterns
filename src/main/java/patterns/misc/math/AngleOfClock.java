package patterns.misc.math;

/**
 * Problem: Return the smaller angle between the hour and minute hands for a given time.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Simulate the clock minute by minute, tracking hour hand and minute hand positions in degrees.
 *  - Advance from 12:00 until reaching the given hours and minutes.
 *  - Take the absolute difference of the two angles.
 *  - Return min(diff, 360 - diff).
 * Time: O(hours * 60), Space: O(1)
 * Why not enough: closed-form degree math is O(1) and avoids simulation.
 *
 * Approach 2: Degree Math
 * Algorithm:
 *  - Compute hourHand = (hours % 12 + minutes / 60.0) * 30 (30 degrees per hour).
 *  - Compute minHand = minutes * 6 (6 degrees per minute).
 *  - Take absAngle = Math.abs(hourHand - minHand).
 *  - If absAngle > 180, set absAngle = 360 - absAngle and return it.
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Pitfall: the hour hand also moves with minutes (0.5 degrees per minute); forgetting it is the classic bug.
 *  - Edge: hours = 12 must act as 0 (hours % 12); minutes = 60 or 0; angle of exactly 180.
 *  - Variation: return the larger angle, or include a seconds hand; use double and be careful with float comparison.
 */
public class AngleOfClock {
    public double angleClock(int hours, int minutes) {
        // every hour is 30(deg) (360 (deg)/12) because 12 hrs in clock
        // every min is 6(deg) (360(deg)/60) because 60 mins per hr
        // we take mod of 12 because 12th hr needs to be 0*
        double hourHand = (hours % 12 + (double) minutes / 60) * 30;
        double minHand = minutes * 6;
        double absAngle = Math.abs(hourHand - minHand);
        if (absAngle > 180) absAngle = 360 - absAngle; // this is because when time is 0.02 the angel will be 358

        return absAngle;
    }
}