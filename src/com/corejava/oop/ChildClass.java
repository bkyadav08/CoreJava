package com.corejava.oop;

/**
 * Method overriding: ChildClass replaces both sum() methods of ParentClass.
 */
public class ChildClass extends ParentClass {

    @Override
    void sum() {
        System.out.println("ChildClass.sum()");
    }

    @Override
    void sum(int a, int b) {
        System.out.println("ChildClass sum: " + (a + b));
    }

    public static void main(String[] args) {
        ParentClass parent = new ParentClass();
        parent.sum();
        parent.sum(5, 6);

        ParentClass child = new ChildClass(); // parent reference, child object
        child.sum();
        child.sum(5, 6);
    }
}
