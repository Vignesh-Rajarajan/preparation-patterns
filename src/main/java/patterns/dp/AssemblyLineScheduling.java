package patterns.dp;

/**
 * Problem: Minimum time to build a car through two assembly lines with station times a, transfer times t, entry e and exit x.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Recursively decide for each station whether to stay on the current line or switch to the other one.
 *  - At station i on line l, add a[l][i] and try both: continue on l, or pay t and move to the other line.
 *  - At the last station add the exit time x[l].
 *  - Return the minimum over both starting lines (plus entry time e).
 * Time: O(2^n), Space: O(n) recursion stack
 * Why not enough: the same (line, station) pair is recomputed through many different switch sequences.
 *
 * Approach 2: Tabulation (DP)
 * Algorithm:
 *  - State: T1[i] / T2[i] = min time to leave station i on line 1 / line 2.
 *  - Base: T1[0] = e[0] + a[0][0], T2[0] = e[1] + a[1][0].
 *  - Transition: T1[i] = min(T1[i-1] + a[0][i], T2[i-1] + t[1][i] + a[0][i]); T2[i] is symmetric.
 *  - Answer: min(T1[NUM_STATION-1] + x[0], T2[NUM_STATION-1] + x[1]).
 * Time: O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Reconstruct the actual path: store which line each T1[i] / T2[i] came from and walk back from the exit.
 *  - Space optimise: only T1[i-1] and T2[i-1] are needed, so two variables give O(1) space.
 *  - NUM_STATION is hard-coded to 4; the arrays t[][] must be indexed carefully (t[l][i] is the cost of switching INTO station i), so check the index convention.
 *  - Edge case: a single station, where the answer is just min(e0 + a0 + x0, e1 + a1 + x1).
 */
class AssemblyLineScheduling  
{
    static int NUM_STATION = 4;
      
    static int carAssembly(int a[][], int t[][], int e[], int x[]) 
    { 
        int T1[]= new int [NUM_STATION]; 
        int T2[] =new int[NUM_STATION] ; 
        int i; 
      
        // time taken to leave first station in line 1 
        T1[0] = e[0] + a[0][0];  
          
        // time taken to leave first station in line 2 
        T2[0] = e[1] + a[1][0]; 
      
        // Fill tables T1[] and T2[] using  
        // the above given recursive relations 
        for (i = 1; i < NUM_STATION; ++i) 
        { 
            T1[i] = Math.min(T1[i - 1] + a[0][i],
                    T2[i - 1] + t[1][i] + a[0][i]); 
            T2[i] = Math.min(T2[i - 1] + a[1][i],
                    T1[i - 1] + t[0][i] + a[1][i]); 
        } 
      
        // Consider exit times and retutn minimum 
        return Math.min(T1[NUM_STATION-1] + x[0],
                    T2[NUM_STATION-1] + x[1]); 
    } 
      
      
    // Driver code 
    public static void main (String[] args)  
    { 
        int a[][] = {{4, 5, 3, 2}, 
                    {2, 10, 1, 4}}; 
        int t[][] = {{0, 7, 4, 5}, 
                    {0, 9, 2, 8}}; 
        int e[] = {10, 12}, x[] = {18, 7}; 
      
        System.out.println(carAssembly(a, t, e, x));     
      
    } 
}