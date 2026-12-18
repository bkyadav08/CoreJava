package com.corejava.patterns;

/**
 * Centered triangle where row n repeats the number n:
 * <pre>
 *     1
 *    2 2
 *   3 3 3
 * </pre>
 */
public class NumberTriangle {

    public static void main(String[] args) {
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
