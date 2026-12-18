package com.corejava.patterns;

/**
 * Inverted left-aligned triangle:
 * <pre>
 * * * *
 * * *
 * *
 * </pre>
 */
public class DownwardTriangle {

    public static void main(String[] args) {
        int rows = 7;
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
