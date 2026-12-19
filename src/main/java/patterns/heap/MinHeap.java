package patterns.heap;
/*
  A min heap implementation

  Array Form: [ 5, 7, 6, 10, 15, 17, 12 ]

  Complete Binary Tree Form:
                   5
              /         \
          7               6
      /     \          /     \
    10      15        17      12

  Mappings:
    Parent -> (childIndex - 1) / 2
    Left Child -> 2 * parentIndex + 1
    Right Child -> 2 * parentIndex + 2

  YouTube explanation: https://www.youtube.com/watch?v=g9YK6sftDi0
  Heap Sort explanation: https://www.youtube.com/watch?v=k72DtCnY4MU
*/

import java.util.*;

/**
 * Problem: Implement a min-heap backed by an array.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Store elements in an unsorted array: add() appends at the end in O(1).
 *  - remove() scans the whole array for the minimum, then deletes it (swap with last element).
 *  - Alternative: keep the array sorted and insert with a shift, so remove/peek become O(1) but add is O(n).
 * Time: add O(1), remove O(n), peek O(n), Space: O(n)
 * Why not enough: one of the two core operations is linear; the binary heap makes both O(log n).
 *
 * Approach 2: Array-Based Binary Heap
 * Algorithm:
 *  - Store elements in an array; children of index are 2*index+1 and 2*index+2, parent is (index-1)/2.
 *  - add(): place the item at the end, then shiftUp() swaps with the parent while it is smaller.
 *  - remove(): take the root, move the last element to the root, then heapifyDown() swaps with the smaller child.
 *  - ensureExtraCapacity() grows the array when it is full.
 * Time: add/remove O(log n), peek O(1), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Heap sort: build the heap in O(n) and pop repeatedly for an O(n log n) in-place sort (see the linked explanation).
 *  - Arbitrary removal / decrease-key needs an element-to-index map, otherwise finding the element is O(n).
 *  - Empty remove()/peek() throws NoSuchElementException; the capacity doubling gives amortised O(1) growth.
 *  - Duplicates are fine (heapifyDown stops on <=), but the heap is not stable for equal keys.
 */
public class MinHeap {

    public MinHeap() {
        elements = new int[capacity];
    }

    private int capacity = 5;
    private int[] elements;
    private int size;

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

        int minItem = elements[0];
        elements[0] = elements[size - 1];
        size--;

        heapifyDown();

        return minItem;
    }


    private void heapifyDown() {
    int index = 0;

    while (hasLeftChild(index)) {
        int smallerChildIndex = getLeftChildIndex(index);

        if (hasRightChild(index) && rightChild(index) < leftChild(index)) {
            smallerChildIndex = getRightChildIndex(index);
        }

        if (elements[index] <= elements[smallerChildIndex]) {
            break;
        }

        swap(index, smallerChildIndex);
        index = smallerChildIndex;
    }
}

    private void shiftUp() {

        int index = size - 1;

        while (hasParent(index) && elements[index] < parent(index)) {
            swap(getParentIndex(index), index);
            index = getParentIndex(index);
        }
    }

    private void swap(int indexOne, int indexTwo) {
        int temp = elements[indexOne];
        elements[indexOne] = elements[indexTwo];
        elements[indexTwo] = temp;
    }

    // If heap is full then double capacity
    private void ensureExtraCapacity() {
        if (size == capacity) {
            elements = Arrays.copyOf(elements, capacity * 2);
            capacity *= 2;
        }
    }

    private int getLeftChildIndex(int parentIndex) {
        return 2 * parentIndex + 1;
    }

    private int getRightChildIndex(int parentIndex) {
        return 2 * parentIndex + 2;
    }

    private int getParentIndex(int childIndex) {
        return (childIndex - 1) / 2;
    }

    private boolean hasLeftChild(int index) {
        return getLeftChildIndex(index) < size;
    }

    private boolean hasRightChild(int index) {
        return getRightChildIndex(index) < size;
    }

    private boolean hasParent(int index) {
        return index != 0 && getParentIndex(index) >= 0;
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

    /***********************************************/

    private void printUnderlyingArray() {
        System.out.print("[ ");
        for (int item : elements) {
            System.out.print(item + " ");
        }
        System.out.print("]");
    }

    public static void main(String args[]) {
        MinHeap minHeap = new MinHeap();
        int[] insertItems = new int[]{0, 1, 3, 2, -4, 9, 1, 2};

        for (int insertItem : insertItems) {
            minHeap.add(insertItem);
            System.out.println("Add " + insertItem);
            System.out.println("Min is " + minHeap.peek());

            minHeap.printUnderlyingArray();

            System.out.println("\n");
        }

        System.out.println("\n\n");

        for (int i = 0; i < insertItems.length; i++) {
            System.out.println("Remove " + minHeap.remove());
            System.out.println("Min is " + minHeap.peek());

            minHeap.printUnderlyingArray();

            System.out.println("\n");
        }
    }

}