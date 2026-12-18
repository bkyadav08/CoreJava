package com.corejava.oop;

/**
 * Middle class of the inheritance chain; inherits field a and add() from Calculator.
 */
public class InheritanceExample extends Calculator {

    int b = 3;

    void sum() {
        System.out.println("InheritanceExample.sum() called");
    }
}
