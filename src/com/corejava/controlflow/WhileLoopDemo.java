package com.corejava.controlflow;

/**
 * A while loop, plus pre-increment (++j) vs post-increment (j++).
 */
public class WhileLoopDemo {

    public static void main(String[] args) {
        int i = 7;
        while (i < 10) {
            System.out.println("Hello World " + i);
            ++i; // same as i = i + 1
        }

        int j = 10;
        System.out.println("j   = " + j);
        System.out.println("++j = " + (++j)); // increments first, then prints 11
        System.out.println("j++ = " + (j++)); // prints 11, then increments
        System.out.println("j   = " + j);     // 12
    }
}
