package patterns.heap;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Problem: Implement a max-heap backed by an array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store elements in an unsorted array: add() appends at the end in O(1).
 *  - remove() scans the whole array for the maximum, then deletes it (swap with last element).
 *  - Alternative: keep the array sorted and insert with a shift, so remove/peek become O(1) but add is O(n).
 * Time: add O(1), remove O(n), peek O(n), Space: O(n)
 * Why not enough: one of the two core operations is linear; the binary heap makes both O(log n).
 *
 * Approach 2: Array-Based Binary Heap
 * Algorithm:
 *  - Store elements in an array; children of index are 2*index+1 and 2*index+2, parent is (index-1)/2.
 *  - add(): place the item at elements[size], then shiftUp() swaps with the parent while it is larger.
 *  - remove(): take elements[0], move the last element to the root, then heapifyDown() swaps with the larger child.
 *  - ensureExtraCapacity() doubles the array when size == capacity.
 *  - checkIfArrIsMaxHeap() verifies arr[i] >= both children for each i < n / 2.
 * Time: add/remove O(log n), peek O(1), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Building a heap from an existing array with bottom-up heapify (from n/2 - 1 down to 0) is O(n), not O(n log n) from n adds.
 *  - shiftUp() at index 0 relies on the strict > comparison to stop, since getParentIndex(0) is 0 in Java integer division.
 *  - Arbitrary delete / decrease-key needs an index map; a plain array heap cannot find an element in O(log n).
 *  - Handle empty remove()/peek() (exception here) and duplicates (equal values never swap).
 */
public class MaxHeap {
    private int capacity = 5;
    private int[] elements;
    private int size;

    public MaxHeap() {
        elements = new int[capacity];
    }

    public boolean checkIfArrIsMaxHeap(long[] arr, long n)
    {
        for (int i = 0; i < n / 2; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && arr[i] < arr[left]) {
                return false;
            }
            if (right < n && arr[i] < arr[right]) {
                return false;
            }
        }
        return true;
    }

    public void add(int itemToAdd) {
        ensureExtraCapacity();
        elements[size] = itemToAdd;
        size++;
        shiftUp();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        return elements[0];
    }

    public int remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        int maxItem = elements[0];
        elements[0] = elements[size - 1];
        size--;

        heapifyDown();

        return maxItem;
    }

    private void heapifyDown() {
        int index = 0;

        while (hasLeftChild(index)) {
            int largerChildIndex = getLeftChildIndex(index);

            if (hasRightChild(index) && rightChild(index) > leftChild(index)) {
                largerChildIndex = getRightChildIndex(index);
            }

            if (elements[index] >= elements[largerChildIndex]) {
                break;
            }

            swap(index, largerChildIndex);
            index = largerChildIndex;
        }
    }

    private void shiftUp() {
        int index = size - 1;

        while (hasParent(index) && elements[index] > parent(index)) {
            swap(getParentIndex(index), index);
            index = getParentIndex(index);
        }
    }

    private void ensureExtraCapacity() {
        if (size == capacity) {
            capacity *= 2;
            elements = Arrays.copyOf(elements, capacity);
        }
    }

    private boolean hasLeftChild(int index) {
        return getLeftChildIndex(index) < size;
    }

    private boolean hasRightChild(int index) {
        return getRightChildIndex(index) < size;
    }

    private boolean hasParent(int index) {
        return getParentIndex(index) >= 0;
    }

    private int leftChild(int index) {
        return elements[getLeftChildIndex(index)];
    }

    private int rightChild(int index) {
        return elements[getRightChildIndex(index)];
    }

    private int parent(int index) {
        return elements[getParentIndex(index)];
    }

    private int getLeftChildIndex(int index) {
        return 2 * index + 1;
    }

    private int getRightChildIndex(int index) {
        return 2 * index + 2;
    }

    private int getParentIndex(int index) {
        return (index - 1) / 2;
    }

    private void swap(int index1, int index2) {
        int temp = elements[index1];
        elements[index1] = elements[index2];
        elements[index2] = temp;
    }
}