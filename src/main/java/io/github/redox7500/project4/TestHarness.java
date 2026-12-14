/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.redox7500.project4;

/**
 *
 * @author mbeck
 */
// just a note about these, i haven't put a lot of information for an outsider to understand these tests,
// but i can understand them very well because i've been working with this project, and i hope that is good enough :)
// (you can probably understand the exact meanings of these tests after just looking at it for a few seconds though)
public class TestHarness {

    public static void main(String[] args) {
        BST<Integer, Integer> bst = new BST<Integer, Integer>();
        Integer[] arr = {72, 33, 35, 51, 25, 127, 159, 177, 71, 197, 135, 84, 82, 19, 81, 58, 120, 151, 67, 189, 42, 36, 113, 55, 188, 148, 188, 121, 192, 133, 170, 195, 102, 154, 137, 147, 136, 9, 155, 181, 188, 39, 82, 1, 139, 180, 195, 113, 32, 34, 126, 136, 175, 8, 22, 149, 0, 32, 140, 178, 91, 70, 167, 81, 21, 84, 2, 96, 185, 77, 180, 180, 2, 115, 24, 108, 47, 17, 0, 112, 157, 89, 21, 14, 159, 70, 113, 75, 38, 154, 155, 125, 23, 58, 98, 172, 43, 38, 49, 76};
        System.out.print("Inserting: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ", ");
            bst.insert(arr[i], arr[i]);
        }
        System.out.println();
        System.out.println("Tree: ");
        System.out.println(bst);
        System.out.println();
        
        System.out.println("printGrandkidsOfThrees (expected output): 25 35 84 159 19 32 34 51 0 8 14 36 47 58 39 43 49 38 38 81 82 113 121 75 102 113 126 84 96 112 133 151 170 197 148 154 140 167 175 189 181 188 195 180 195");
        System.out.print("  printGrandkidsOfThrees (actual output): ");
        printGrandkidsOfThrees(bst.root());
        System.out.println();
        System.out.println();
        
        System.out.println("printGreatGrandparents (expected output): 72 33 25 19 51 127 84 120 113 159 151 177 189");
        System.out.print("  printGreatGrandparents (actual output): ");
        printGreatGrandparents(bst.root());
        System.out.println();
        System.out.println();

        System.out.printf("expected height(): %d\n", 11);
        System.out.printf("received height(): %d\n", bst.height());

        for (int i = 0; i < arr.length; i++) {
            // bst.removeAny();
            System.out.printf("bst.removeAny(): %d", bst.removeAny());
            if (i >= arr.length - 20) {
                System.out.printf("\n%s\n", bst);
                System.out.printf("bst.height():    %d\n", bst.height());
                System.out.print("TestHarness.printGrandkidsOfThrees(bst.root()): ");
                printGrandkidsOfThrees(bst.root());
                System.out.println();
                System.out.print("TestHarness.printGreatGrandparents(bst.root()): ");
                printGreatGrandparents(bst.root());
            }
            System.out.print("\n\n");
            // System.out.printf("removed %d, height() now returns %d\n", bst.removeAny(), bst.height());
        }
        // System.out.println("the last one should be 0, because every item in the binary search tree has been removed");

        MaxHeap<Integer> maxHeap = new MaxHeap<>(arr.clone(), arr.length);
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("maxHeap.removemax(): %d\n", maxHeap.removemax());
        }
        for (int i : arr) {
            System.out.printf("maxHeap.insert(%d)\n", i);
            maxHeap.insert(i);
        }
        System.out.printf("maxHeap.remove(%d): %d\n", 0, maxHeap.remove(0));
        System.out.printf("maxHeap.remove(%d): %d\n", 1, maxHeap.remove(1));
        System.out.printf("maxHeap.remove(%d): %d\n", maxHeap.heapsize() - 2, maxHeap.remove(maxHeap.heapsize() - 2));
        System.out.printf("maxHeap.remove(%d): %d\n", maxHeap.heapsize() - 1, maxHeap.remove(maxHeap.heapsize() - 1));
        for (int i = 0; i < arr.length; i++) {
            String treeBefore = maxHeap.toString();
            int removed = maxHeap.remove(i);
            System.out.printf("maxHeap.remove(%d): %d\n", i, removed);
            maxHeap.insert(removed);
            System.out.printf("maxHeap.insert(%d)\n", removed);
            removed = maxHeap.remove(i);
            System.out.printf("maxHeap.remove(%d): %d\n", i, removed);
            maxHeap.insert(removed);
            System.out.printf("maxHeap.insert(%d)\n", removed);
            if (!treeBefore.equals(maxHeap.toString())) { // in vscode if you remove the .toString() the linter gives blue squiggles, that's cool
                System.out.println("adhfjkahdsf");
            }
        }

    }

    public static void printGrandkidsOfThrees(BSTNode<?, Integer> rt) {
        if (rt == null) {
            return;
        }

        if (rt.element() % 3 == 0) rt.printGrandkids();
        printGrandkidsOfThrees(rt.left ());
        printGrandkidsOfThrees(rt.right());
    }

    public static void printGreatGrandparents(BSTNode<?, ?> rt) {
        // int greatGrandchildCount = 0;
        // if (rt.left () != null) {
        //     if (rt.left ().left () != null) {
        //         if (rt.left ().left ().left () != null) greatGrandchildCount++;
        //         if (rt.left ().left ().right() != null) greatGrandchildCount++;
        //     }
        //     if (rt.left ().right() != null) {
        //         if (rt.left ().right().left () != null) greatGrandchildCount++;
        //         if (rt.left ().right().right() != null) greatGrandchildCount++;
        //     }
        // }
        // if (rt.right() != null) {
        //     if (rt.right().left () != null) {
        //         if (rt.right().left ().left () != null) greatGrandchildCount++;
        //         if (rt.right().left ().right() != null) greatGrandchildCount++;
        //     }
        //     if (rt.right().right() != null) {
        //         if (rt.right().right().left () != null) greatGrandchildCount++;
        //         if (rt.right().right().right() != null) greatGrandchildCount++;
        //     }
        // }
        // // i could make it skip right after adding with another condition but eh
        // if (greatGrandchildCount >= 4) {
        //     System.out.print(rt.element());
        // }

        // // wild
        // if ((((rt.left () != null)? (
        //     ((rt.left ().left () != null)? (
        //         ((rt.left ().left ().left () != null)? 1 : 0) +
        //         ((rt.left ().left ().right() != null)? 1 : 0)
        //     ) : 0) +
        //     ((rt.left ().right() != null)? (
        //         ((rt.left ().right().left () != null)? 1 : 0) +
        //         ((rt.left ().right().right() != null)? 1 : 0)
        //     ) : 0)
        // ) : 0) + ((rt.right() != null)? (
        //     ((rt.right().left () != null)? (
        //         ((rt.right().left ().left () != null)? 1 : 0) +
        //         ((rt.right().left ().right() != null)? 1 : 0)
        //     ) : 0) +
        //     ((rt.right().right() != null)? (
        //         ((rt.right().right().left () != null)? 1 : 0) +
        //         ((rt.right().right().right() != null)? 1 : 0)
        //     ) : 0)
        // ) : 0)) >= 4) {
        //     System.out.printf("%s ", rt.element());
        // }

        // if (rt.left () != null) printGreatGrandparents(rt.left ());
        // if (rt.right() != null) printGreatGrandparents(rt.right());
        if (rt == null) {
            return;
        }

        rt.printGreatGrandparents();
    }
}
