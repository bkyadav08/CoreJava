package com.corejava.oop;

/**
 * An abstract class declares methods that subclasses must implement.
 * It cannot be instantiated directly: {@code new AbstractClass()} does not compile.
 * It may also contain concrete and static methods.
 */
public abstract class AbstractClass {

    abstract void sum();

    abstract void display();
}
