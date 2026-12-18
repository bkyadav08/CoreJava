package com.corejava.patterns;

import java.util.Scanner;

/**
 * Prints a diamond of stars with the number of rows entered by the user.
 */
public class DiamondPattern {

    public static void main(String[] args) {
        int rows;
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            rows = scan.nextInt();
        }

        // Upper half, including the middle row
        for (int row = 1; row <= rows; row++) {
            printChars(' ', rows - row);
            printChars('*', 2 * row - 1);
            System.out.println();
        }

        // Lower half
        for (int row = rows - 1; row >= 1; row--) {
            printChars(' ', rows - row);
            printChars('*', 2 * row - 1);
            System.out.println();
        }
    }

    private static void printChars(char c, int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(c);
        }
    }
}
