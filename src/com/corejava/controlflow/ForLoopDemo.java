package com.corejava.controlflow;

/**
 * A basic for loop.
 */
public class ForLoopDemo {

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println("Hello World " + i);
        }

        // The initializer can also be declared outside the loop:
        int j = 0;
        for (; j < 3; j++) {
            System.out.println("j = " + j);
        }
    }
}
