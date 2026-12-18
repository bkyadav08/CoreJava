package com.corejava.oop;

/**
 * Parent class for the method overriding example in ChildClass.
 */
public class ParentClass {

    void sum() {
        System.out.println("ParentClass.sum()");
    }

    void sum(int a, int b) {
        System.out.println("ParentClass sum: " + (a + b));
    }
}
