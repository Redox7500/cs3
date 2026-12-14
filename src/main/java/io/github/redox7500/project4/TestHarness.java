package io.github.redox7500.project4;

// just a note about these, i haven't put a lot of information for an outsider to understand these tests,
// but i can understand them very well because i've been working with this project, and i hope that is good enough :)
// (you can probably understand the exact meanings of these tests after just looking at it for a few seconds though)
// also forgive me for having a lot of stuff in the output, but i did look through it
// and from what i know everything seems to have succeeded
/**
 * A test harness for testing the
 * {@link io.github.redox7500.project4.BST BST}, 
 * {@link io.github.redox7500.project4.MaxHeap MaxHeap}, and 
 * {@link io.github.redox7500.project4.MinHeap MinHeap} classes.
 */
public class TestHarness {

    public static void main(String[] args) {
        System.out.print("\033[30;104m\033[K\n\033[K\nBST tests\033[K\n\033K\n\033[0m\n\n");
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
        }

        System.out.print("\033[30;104m\033[K\n\033[K\nMaxHeap tests\033[K\n\033[K\n\033[0m\n\n");

        MaxHeap<Integer> maxHeap = new MaxHeap<>(arr, arr.length);

        for (int i = 0; i < arr.length; i++) {
            System.out.printf("maxHeap.removemax(): %d\n", maxHeap.removemax());
        }

        for (int i : arr) {
            System.out.printf("maxHeap.insert(%d)\n", i);
            maxHeap.insert(i);
        }

        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", 0, maxHeap.remove(0));
        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", 1, maxHeap.remove(1));
        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", 2, maxHeap.remove(2));
        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", maxHeap.heapsize() - 3, maxHeap.remove(maxHeap.heapsize() - 3));
        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", maxHeap.heapsize() - 2, maxHeap.remove(maxHeap.heapsize() - 2));
        System.out.printf("\n%s\n", maxHeap);
        System.out.printf("maxHeap.remove(%d): %d\n", maxHeap.heapsize() - 1, maxHeap.remove(maxHeap.heapsize() - 1));
        System.out.printf("\n%s\n\n", maxHeap);

        // for (int i = 0; i < arr.length; i++) {
        //     String treeBefore = maxHeap.toString();
        //     int removed = maxHeap.remove(i);
        //     System.out.printf("maxHeap.remove(%d): %d\n", i, removed);
        //     maxHeap.insert(removed);
        //     System.out.printf("maxHeap.insert(%d)\n", removed);
        //     removed = maxHeap.remove(i);
        //     System.out.printf("maxHeap.remove(%d): %d\n", i, removed);
        //     maxHeap.insert(removed);
        //     System.out.printf("maxHeap.insert(%d)\n", removed);
        //     if (!treeBefore.equals(maxHeap.toString())) { // in vscode if you remove the .toString() the linter gives blue squiggles, that's cool
        //         System.out.println("adhfjkahdsf");
        //     }
        // }

        System.out.print("\033[30;104m\033[K\n\033[K\nMinHeap tests\033[K\n\033[K\n\033[0m\n\n");

        MinHeap<Integer> minHeap = new MinHeap<>(arr, arr.length);
        
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("minHeap.removemin(): %d\n", minHeap.removemin());
        }

        for (int i : arr) {
            System.out.printf("minHeap.insert(%d)\n", i);
            minHeap.insert(i);
        }

        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", 0, minHeap.remove(0));
        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", 1, minHeap.remove(1));
        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", 2, minHeap.remove(2));
        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", minHeap.heapsize() - 3, minHeap.remove(minHeap.heapsize() - 3));
        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", minHeap.heapsize() - 2, minHeap.remove(minHeap.heapsize() - 2));
        System.out.printf("\n%s\n", minHeap);
        System.out.printf("minHeap.remove(%d): %d\n", minHeap.heapsize() - 1, minHeap.remove(minHeap.heapsize() - 1));
        System.out.printf("\n%s\n", minHeap);
    }

    /**
     * Performs a pre-order traversal of the BST given and prints the element of every node whose grandparent has an element that is a multiple of three.
     * 
     * @param root the root node of a BST storing integer elemets
     */
    public static void printGrandkidsOfThrees(BSTNode<?, Integer> root) {
        if (root == null) {
            return;
        }

        if (root.element() % 3 == 0) {
            // this is kinda weird ig
            // but hey it's one print call (i could have used a string builder but that's too much, yk?)
            System.out.print(
                ((root.left() != null)? (
                    (String)((root.left ().left () != null)? root.left ().left ().element() + " " : "") +
                    (String)((root.left ().right() != null)? root.left ().right().element() + " " : "")
                ) : "") + ((root.right() != null)? (
                    (String)((root.right().left () != null)? root.right().left ().element() + " " : "") +
                    (String)((root.right().right() != null)? root.right().right().element() + " " : "")
                ) : "")
            );
        }

        printGrandkidsOfThrees(root.left ());
        printGrandkidsOfThrees(root.right());
    }

    /**
     * Performs a pre-order traversal of the BST given and prints the value of every node that has at least four great-grandchildren.
     * 
     * @param root the root node of a BST
     */
    public static void printGreatGrandparents(BSTNode<?, ?> root) {
        if (root == null) {
            return;
        }

        root.printGreatGrandparents();
    }
}
