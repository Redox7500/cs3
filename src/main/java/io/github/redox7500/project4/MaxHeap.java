package io.github.redox7500.project4;

import java.lang.Comparable;

/**
 * A max-heap implementation.
 * 
 * @param <E> the type of the elements in this heap
 */
public class MaxHeap<E extends Comparable<? super E>> {

    /** This heap's backing array. */
    private E[] array;

    /** The number of elements in this heap. */
    private int size;

    /**
     * Constructor supporting preloading of heap contents.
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
     * Get the number of elements in this heap.
     * 
     * @return the number of elements in this heap
     */
    public int heapsize() {
        return this.size;
    }

    /**
     * Determine whether an index in this heap's backing array points to a leaf node.
     * 
     * @return {@code true} if the index given points to a leaf node and {@code false} otherwise
     */
    public boolean isLeaf(int index) {
        return (index >= this.size / 2) && (index < this.size);
    }

    /**
     * Get the index of this heap's backing array that points to the left child of the element at the index given.
     * 
     * @param index an index of this heap's backing array
     * @return the index of the left child of the element at the index given
     */
    public int leftchild(int index) {
        assert index < this.size / 2 : "Element at index given has no left child";

        return 2 * index + 1;
    }

    /**
     * Get the index of this heap's backing array that points to the right child of the element at the index given.
     * 
     * @param index an index of this heap's backing array
     * @return the index of the right child of the element at the index given
     */
    public int rightchild(int index) {
        assert index < (this.size - 1) / 2 : "Element at index given has no right child";

        return 2 * index + 2;
    }

    /**
     * Get the index of this heap's backing array that points to the parent of the element at the index given.
     * 
     * @param index an index of this heap's backing array
     * @return the index of the parent of the element at the index given
     */
    public int parent(int index) {
        assert index > 0 : "Element at index given has no parent";

        return (index - 1) / 2;
    }

    /**
     * Insert an element into this heap.
     * 
     * @param element the element to insert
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
     * Heapify the backing array of this heap.
     */
    public void buildheap() {
        for (int i = this.size / 2 - 1; i >= 0; i--) {
            siftdown(i);
        }
    }

    /**
     * Put the element at the given index in its correct place in the heap.
     * 
     * @param index the index of the element to put in place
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
            index = j; // Move down
        }
    }

    /**
     * Remove and return the element with the maximum value in this heap.
     * 
     * @return the element with the maximum value in this heap, which will be removed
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
     * Remove and return the element at the index given.
     * 
     * @param index the index of the element to remove
     * @return the element at the index given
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
    
    /**
     * Swap two elements of the array given.
     * 
     * @param <E> the type of the elements in the array given
     * @param array the array whose items will be swapped
     * @param index1 the first index of the swap
     * @param index2 the second index of the swap
     */
    public static <E> void swap(E[] array, int index1, int index2) {
        E temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    // old toString() code for task #5
    // public String toString() {
    //     // i found this new thing and it seems very good here
    //     StringJoiner toReturn = new StringJoiner(", ");
    //     for (E element : this.Heap) toReturn.add(String.valueOf(element));
    //     return toReturn.toString();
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
