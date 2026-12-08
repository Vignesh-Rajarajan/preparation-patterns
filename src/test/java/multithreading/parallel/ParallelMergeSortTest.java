package multithreading.parallel;

import org.junit.Test;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;

import static org.junit.Assert.assertArrayEquals;

public class ParallelMergeSortTest {

    @Test(timeout = 10_000)
    public void sort_largeRandomArray_matchesArraysSort() {
        int[] a = new Random(42).ints(500_000, -1_000, 1_000).toArray();
        int[] expected = a.clone();
        Arrays.sort(expected);
        ParallelMergeSort.sort(a);
        assertArrayEquals(expected, a);
    }

    @Test(timeout = 5_000)
    public void sort_customPool_works() {
        int[] a = new Random(7).ints(10_000).toArray();
        int[] expected = a.clone();
        Arrays.sort(expected);
        ForkJoinPool pool = new ForkJoinPool(2);
        try {
            ParallelMergeSort.sort(a, pool);
        } finally {
            pool.shutdown();
        }
        assertArrayEquals(expected, a);
    }

    @Test
    public void sort_edgeCases_emptySingleAndSorted() {
        int[] empty = {};
        ParallelMergeSort.sort(empty);
        assertArrayEquals(new int[]{}, empty);

        int[] one = {5};
        ParallelMergeSort.sort(one);
        assertArrayEquals(new int[]{5}, one);

        int[] reversed = new int[5_000];
        for (int i = 0; i < reversed.length; i++) reversed[i] = reversed.length - i;
        int[] expected = reversed.clone();
        Arrays.sort(expected);
        ParallelMergeSort.sort(reversed);
        assertArrayEquals(expected, reversed);
    }
}
