/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.redox7500.project4;

import java.lang.Comparable;
// import java.util.StringJoiner;

/**
 * Max-heap implementation
 */
public class MaxHeap<E extends Comparable<? super E>> {

    private E[] array;   // Pointer to the heap array
    private int size;    // Number of things in heap

    /**
     * Constructor supporting preloading of heap contents
     */
    public MaxHeap(E[] array, int size, int max) {
        this(array, size);
    }

    public MaxHeap(E[] array, int size) {
        this.array = array.clone();
        this.size = size;
        buildheap();
    }

    /**
     * @return Current size of the heap
     */
    public int heapsize() {
        return this.size;
    }

    /**
     * @return True if pos a leaf position, false otherwise
     */
    public boolean isLeaf(int index) {
        return (index >= this.size / 2) && (index < this.size);
    }

    /**
     * @return Position for left child of pos
     */
    public int leftchild(int index) {
        assert index < this.size / 2 : "Position has no left child";

        return 2 * index + 1;
    }

    /**
     * @return Position for right child of pos
     */
    public int rightchild(int index) {
        assert index < (this.size - 1) / 2 : "Position has no right child";

        return 2 * index + 2;
    }

    /**
     * @return Position for parent
     */
    public int parent(int index) {
        assert index > 0 : "Position has no parent";

        return (index - 1) / 2;
    }

    /**
     * Insert val into heap
     */
    public void insert(E element) {
        assert this.size < this.array.length : "Heap is full"; // something seems very unintuitive about this specific condition, idk

        int curr = this.size++;
        this.array[curr] = element; // Start at end of heap
        // Now sift up until curr's parent's key > curr's key
        while ((curr != 0) && (this.array[curr].compareTo(this.array[parent(curr)]) > 0)) {
            swap(this.array, curr, parent(curr));
            curr = parent(curr);
        }
    }

    /**
     * Heapify contents of Heap
     */
    public void buildheap() {
        for (int i = this.size / 2 - 1; i >= 0; i--) {
            siftdown(i);
        }
    }

    /**
     * Put element in its correct place
     */
    private void siftdown(int index) {
        assert (index >= 0) && (index < this.size) : "Illegal heap position";

        while (!isLeaf(index)) {
            int j = leftchild(index);
            if ((j < (this.size - 1)) && (this.array[j].compareTo(this.array[j + 1]) < 0)) {
                j++; // j is now index of child with greater value
            }
            if (this.array[index].compareTo(this.array[j]) >= 0) {
                return;
            }
            swap(this.array, index, j);
            index = j;  // Move down
        }
    }

    /**
     * Remove and return maximum value
     */
    public E removemax() {
        assert this.size > 0 : "Removing from empty heap";

        swap(this.array, 0, --this.size); // Swap maximum with last value
        if (this.size != 0) {
            // Not on last element
            siftdown(0); // Put new heap root val in correct place
        }

        return this.array[this.size];
    }

    /**
     * Remove and return element at specified position
     */
    public E remove(int index) {
        assert (index >= 0) && (index < this.size) : "Illegal heap position";

        if (index == (this.size - 1)) {
            this.size--; // Last element, no work to be done
        } else {
            swap(this.array, index, --this.size); // Swap with last value
            // If we just swapped in a big value, push it up
            while ((index > 0) && (this.array[index].compareTo(this.array[parent(index)]) > 0)) {
                swap(this.array, index, parent(index));
                index = parent(index);
            }
            if (this.size != 0) {
                siftdown(index); // If it is little, push down
            }
        }

        return this.array[this.size];
    }
    
    /** Swap two Objects in an array
        @param A The array
        @param p1 Index of one Object in A
        @param p2 Index of another Object A
    */
    public static <E> void swap(E[] A, int p1, int p2) {
        E temp = A[p1];
        A[p1] = A[p2];
        A[p2] = temp;
    }

    // public String toString() {
    //     // StringBuilder toReturn = new StringBuilder();

        

    //     // return toReturn.toString();

    //     // return String.join(", ", this.Heap);


    //     // i found this new thing and it seems very good here
    //     StringJoiner toReturn = new StringJoiner(", ");
    //     for (E element : this.Heap) toReturn.add(String.valueOf(element));
    //     return toReturn.toString();
    // }

    // private int getLeftChildIndex(int parentIndex) {
    //     int leftChildIndex = parentIndex * 2 + 1;
    //     return (leftChildIndex < n)? leftChildIndex : -1;
    // }

    // private int getRightChildIndex(int parentIndex) {
    //     int rightChildIndex = parentIndex * 2 + 2;
    //     return (rightChildIndex < n)? rightChildIndex : -1;
    // }

    private static int getUnsafeLeftChildIndex(int parentIndex) {
        return parentIndex * 2 + 1;
    }

    private static int getUnsafeRightChildIndex(int parentIndex) {
        return parentIndex * 2 + 2;
    }

    private void appendNodeText(int rootIndex, boolean hasNextSibling, String padding, StringBuilder out) {
        if (rootIndex >= this.size) return;

        out.append('\n')
           .append(padding)
           .append((hasNextSibling)? "├─" : "╰─")
           .append(this.array[rootIndex]);

        String newPadding = padding + ((hasNextSibling)? "│ " : "  ");
        
        appendNodeText(getUnsafeLeftChildIndex (rootIndex), getUnsafeRightChildIndex(rootIndex) < this.size, newPadding, out);
        appendNodeText(getUnsafeRightChildIndex(rootIndex), false,                                           newPadding, out);
    }

    public String toString() {
        if (this.size == 0) return "";
        
        StringBuilder out = new StringBuilder(this.array[0].toString());
        
        appendNodeText(getUnsafeLeftChildIndex (0), getUnsafeRightChildIndex(0) < this.size, "", out);
        appendNodeText(getUnsafeRightChildIndex(0), false,                                   "", out);
        
        return out.toString();
    }
}
