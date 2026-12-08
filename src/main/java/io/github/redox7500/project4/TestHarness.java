/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.redox7500.project4;

/**
 *
 * @author mbeck
 */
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
    }

    public static void printGrandkidsOfThrees(BSTNode<Integer, Integer> rt) {
        // YOUR CODE HERE
    }

    public static void printGreatGrandparents(BSTNode rt) {
        // YOUR CODE HERE
    }
}
