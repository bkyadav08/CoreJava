package com.corejava.patterns;

import java.util.Scanner;

/**
 * Right Pascal triangle (an arrow pointing right) with the number of rows entered by the user:
 * <pre>
 * *
 * * *
 * * * *
 * * *
 * *
 * </pre>
 */
public class RightPascalTriangle {

    public static void main(String[] args) {
        int rows;
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            rows = scan.nextInt();
        }

        for (int i = 1; i <= rows; i++) {
            printStars(i);
        }
        for (int i = rows - 1; i >= 1; i--) {
            printStars(i);
        }
    }

    private static void printStars(int count) {
        for (int j = 0; j < count; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }
}
