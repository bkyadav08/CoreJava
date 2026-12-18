package com.corejava.patterns;

/**
 * Prints:
 * <pre>
 * 4444
 * 3333
 * 2222
 * 1111
 * </pre>
 */
public class DescendingNumberRows {

    public static void main(String[] args) {
        int rows = 4;
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= rows; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
