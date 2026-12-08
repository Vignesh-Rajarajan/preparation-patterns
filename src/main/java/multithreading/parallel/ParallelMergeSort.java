package multithreading.parallel;

import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

/**
 * PROBLEM   : Merge sort using several cores.
 * PATTERN   : FORK/JOIN (divide and conquer). Split until the piece is small (THRESHOLD), sort that
 *             piece sequentially, then merge. Work-stealing keeps all cores busy.
 * PITFALL   : The old version started a new Thread for EVERY split, about 2n threads for n
 *             elements. Thread creation dominates and can run out of memory or OS threads.
 *             Always use a cutoff threshold and a pool.
 * FOLLOW-UP : invokeAll(left, right) is better than left.fork(); right.fork(); because the current
 *             thread does one half itself. Arrays.parallelSort does this for you.
 */
public final class ParallelMergeSort {

    static final int THRESHOLD = 1 << 11;

    private ParallelMergeSort() {
    }

    public static void sort(int[] a) {
        sort(a, ForkJoinPool.commonPool());
    }

    public static void sort(int[] a, ForkJoinPool pool) {
        if (a.length < 2) {
            return;
        }
        pool.invoke(new SortTask(a, new int[a.length], 0, a.length - 1));
    }

    private static final class SortTask extends RecursiveAction {
        private final int[] a;
        private final int[] scratch;
        private final int lo;
        private final int hi;

        SortTask(int[] a, int[] scratch, int lo, int hi) {
            this.a = a;
            this.scratch = scratch;
            this.lo = lo;
            this.hi = hi;
        }

        @Override
        protected void compute() {
            if (hi - lo < THRESHOLD) {
                Arrays.sort(a, lo, hi + 1);           // small piece: sort sequentially
                return;
            }
            int mid = (lo + hi) >>> 1;
            invokeAll(new SortTask(a, scratch, lo, mid), new SortTask(a, scratch, mid + 1, hi));
            merge(mid);
        }

        private void merge(int mid) {
            System.arraycopy(a, lo, scratch, lo, hi - lo + 1);
            int i = lo;
            int j = mid + 1;
            int k = lo;
            while (i <= mid && j <= hi) {
                a[k++] = scratch[i] <= scratch[j] ? scratch[i++] : scratch[j++];
            }
            while (i <= mid) {
                a[k++] = scratch[i++];
            }
            while (j <= hi) {
                a[k++] = scratch[j++];
            }
        }
    }
}
