package com.corejava.patterns;

/**
 * Inverted right-aligned triangle:
 * <pre>
 * ***
 *  **
 *   *
 * </pre>
 */
public class InvertedRightAlignedTriangle {

    public static void main(String[] args) {
        int rows = 7;
        for (int i = rows; i >= 1; i--) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
