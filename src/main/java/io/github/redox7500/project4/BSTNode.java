/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.redox7500.project4;

/**
 * Binary tree node implementation: Pointers to children
 *
 * @param E The data element
 * @param Key The associated key for the record
 */
class BSTNode<Key, E> implements BinNode<E> {

    private Key key;              // Key for this node
    private E element;            // Element for this node
    private BSTNode<Key, E> left;  // Pointer to left child
    private BSTNode<Key, E> right; // Pointer to right child

    /**
     * Constructors
     */
    public BSTNode() {
        left = right = null;
    }

    public BSTNode(Key k, E val) {
        left = right = null;
        key = k;
        element = val;
    }

    public BSTNode(Key k, E val, BSTNode<Key, E> l, BSTNode<Key, E> r) {
        left = l;
        right = r;
        key = k;
        element = val;
    }

    /**
     * Get and set the key value
     */
    public Key key() {
        return key;
    }

    public void setKey(Key k) {
        key = k;
    }

    /**
     * Get and set the element value
     */
    public E element() {
        return element;
    }

    public void setElement(E v) {
        element = v;
    }

    /**
     * Get and set the left child
     */
    public BSTNode<Key, E> left() {
        return left;
    }

    public void setLeft(BSTNode<Key, E> p) {
        left = p;
    }

    /**
     * Get and set the right child
     */
    public BSTNode<Key, E> right() {
        return right;
    }

    public void setRight(BSTNode<Key, E> p) {
        right = p;
    }

    /**
     * @return True if a leaf node, false otherwise
     */
    public boolean isLeaf() {
        return (left == null) && (right == null);
    }

    public int height() {
        return 1 + Math.max(
            (this.left  != null)? this.left. height() : 0,
            (this.right != null)? this.right.height() : 0
        );
    }

    public void printGrandkids() {
        // this is kinda weird ig
        // but hey it's one print call (i could have used a string builder but that's too much, yk?)
        System.out.print(
            ((this.left != null)? (
                (String)((this.left .left  != null)? this.left .left .element + " " : "") +
                (String)((this.left .right != null)? this.left .right.element + " " : "")
            ) : "") + ((this.right != null)? (
                (String)((this.right.left  != null)? this.right.left .element + " " : "") +
                (String)((this.right.right != null)? this.right.right.element + " " : "")
            ) : "")
            // (String)((this.left .left  != null)? this.left .left .element + " " : "") +
            // (String)((this.left .right != null)? this.left .right.element + " " : "") +
            // (String)((this.right.left  != null)? this.right.left .element + " " : "") +
            // (String)((this.right.right != null)? this.right.right.element + " " : "") // idk what to do with the extra spaces here
        );
    }

    public void printGreatGrandparents() {
        if ((((this.left != null)? (
            ((this.left .left  != null)? (
                ((this.left .left .left  != null)? 1 : 0) +
                ((this.left .left .right != null)? 1 : 0)
            ) : 0) +
            ((this.left .right != null)? (
                ((this.left .right.left  != null)? 1 : 0) +
                ((this.left .right.right != null)? 1 : 0)
            ) : 0)
        ) : 0) + ((this.right != null)? (
            ((this.right.left  != null)? (
                ((this.right.left .left  != null)? 1 : 0) +
                ((this.right.left .right != null)? 1 : 0)
            ) : 0) +
            ((this.right.right != null)? (
                ((this.right.right.left  != null)? 1 : 0) +
                ((this.right.right.right != null)? 1 : 0)
            ) : 0)
        ) : 0)) >= 4) {
            System.out.printf("%s ", this.element());
        }

        if (this.left  != null) this.left .printGreatGrandparents();
        if (this.right != null) this.right.printGreatGrandparents();
    }
}
