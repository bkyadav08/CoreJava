package com.corejava.controlflow;

/**
 * A do-while loop always runs its body at least once, even when the condition is false.
 */
public class DoWhileLoopDemo {

    public static void main(String[] args) {
        int i = 11;
        do {
            System.out.println("Hello World " + i);
            ++i;
        } while (i < 10);
    }
}
