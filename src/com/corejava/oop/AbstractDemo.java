package com.corejava.oop;

/**
 * Implements AbstractClass and shows that an abstract-class reference can point to a subclass object.
 */
public class AbstractDemo extends AbstractClass {

    @Override
    void sum() {
        System.out.println("AbstractDemo.sum()");
    }

    @Override
    void display() {
        System.out.println("AbstractDemo.display()");
    }

    public static void main(String[] args) {
        AbstractDemo demo = new AbstractDemo();
        demo.sum();
        demo.display();

        AbstractClass reference = new AbstractDemo();
        reference.sum();
        reference.display();
    }
}
