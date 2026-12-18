package com.corejava.controlflow;

/**
 * Three levels of nested for loops.
 */
public class NestedLoops {

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("i = " + i + ", j = " + j);
                for (int k = 0; k < 3; k++) {
                    System.out.println("    k = " + k);
                }
            }
            System.out.println("---------- end of i = " + i);
        }
    }
}
