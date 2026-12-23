package com.corejava.patterns;

/**
 * Prints:
 * <pre>
 * 1234
 * 1234
 * 1234
 * 1234
 * </pre>
 */
public class RepeatNumber {

    public static void main(String[] args) {
        int rows = 4;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
