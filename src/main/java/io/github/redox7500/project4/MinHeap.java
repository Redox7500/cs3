/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.redox7500.project4;

import java.lang.Comparable;
// import java.util.StringJoiner;

/**
 * Min-heap implementation
 */
public class MinHeap<E extends Comparable<? super E>> {

    private E[] Heap;   // Pointer to the heap array
    private int size;   // Maximum size of the heap
    private int n;      // Number of things in heap

    /**
     * Constructor supporting preloading of heap contents
     */
    public MinHeap(E[] h, int num, int max) {
        Heap = h;
        n = num;
        size = max;
        buildheap();
    }

    /**
     * @return Current size of the heap
     */
    public int heapsize() {
        return n;
    }

    /**
     * @return True if pos a leaf position, false otherwise
     */
    public boolean isLeaf(int pos) {
        return (pos >= n / 2) && (pos < n);
    }

    /**
     * @return Position for left child of pos
     */
    public int leftchild(int pos) {
        assert pos < n / 2 : "Position has no left child";
        return 2 * pos + 1;
    }

    /**
     * @return Position for right child of pos
     */
    public int rightchild(int pos) {
        assert pos < (n - 1) / 2 : "Position has no right child";
        return 2 * pos + 2;
    }

    /**
     * @return Position for parent
     */
    public int parent(int pos) {
        assert pos > 0 : "Position has no parent";
        return (pos - 1) / 2;
    }

    /**
     * Insert val into heap
     */
    public void insert(E val) {
        assert n < size : "Heap is full";
        int curr = n++;
        Heap[curr] = val;             // Start at end of heap
        // Now sift up until curr's parent's key < curr's key
        while ((curr != 0) && (Heap[curr].compareTo(Heap[parent(curr)]) < 0)) {
            swap(Heap, curr, parent(curr));
            curr = parent(curr);
        }
    }

    /**
     * Heapify contents of Heap
     */
    public void buildheap() {
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftdown(i);
        }
    }

    /**
     * Put element in its correct place
     */
    private void siftdown(int pos) {
        assert (pos >= 0) && (pos < n) : "Illegal heap position";
        while (!isLeaf(pos)) {
            int j = leftchild(pos);
            if ((j < (n - 1)) && (Heap[j + 1].compareTo(Heap[j]) < 0)) {
                j++; // j is now index of child with greater value
            }
            if (Heap[pos].compareTo(Heap[j]) <= 0) {
                return;
            }
            swap(Heap, pos, j);
            pos = j;  // Move down
        }
    }

    /**
     * Remove and return minimum value
     */
    public E removemin() {
        assert n > 0 : "Removing from empty heap";
        swap(Heap, 0, --n); // Swap minimum with last value
        if (n != 0) // Not on last element
        {
            siftdown(0);   // Put new heap root val in correct place
        }
        return Heap[n];
    }

    /**
     * Remove and return element at specified position
     */
    public E remove(int pos) {
        assert (pos >= 0) && (pos < n) : "Illegal heap position";
        if (pos == (n - 1)) {
            n--; // Last element, no work to be done
        } else {
            swap(Heap, pos, --n); // Swap with last value
            // If we just swapped in a small value, push it up
            // i just noticed that this is siftup thing happened twice but no function for some reason
            while ((pos > 0) && (Heap[pos].compareTo(Heap[parent(pos)]) < 0)) {
                swap(Heap, pos, parent(pos));
                pos = parent(pos);
            }
            if (n != 0) {
                siftdown(pos); // If it is big, push down
            }
        }
        return Heap[n];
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
        if (rootIndex >= this.n) return;

        out.append('\n')
           .append(padding)
           .append((hasNextSibling)? "├─" : "╰─")
           .append(this.Heap[rootIndex]);

        String newPadding = padding + ((hasNextSibling)? "│ " : "  ");
        
        appendNodeText(getUnsafeLeftChildIndex (rootIndex), getUnsafeRightChildIndex(rootIndex) < this.n, newPadding, out);
        appendNodeText(getUnsafeRightChildIndex(rootIndex), false,                                   newPadding, out);
    }

    public String toString() {
        if (this.n == 0) return "";
        
        StringBuilder out = new StringBuilder(this.Heap[0].toString());
        
        appendNodeText(getUnsafeLeftChildIndex (0), getUnsafeRightChildIndex(0) < n, "", out);
        appendNodeText(getUnsafeRightChildIndex(0), false,                           "", out);
        
        return out.toString();
    }
}
