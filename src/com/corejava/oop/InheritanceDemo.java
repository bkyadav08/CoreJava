package com.corejava.oop;

/**
 * Multilevel inheritance, the super keyword, and the order of static and instance blocks.
 */
public class InheritanceDemo extends InheritanceExample {

    static {
        System.out.println("Static block runs once, when the class is loaded");
    }

    {
        System.out.println("Instance block runs every time an object is created");
    }

    public static void main(String[] args) {
        InheritanceDemo demo = new InheritanceDemo();
        demo.run();
    }

    void run() {
        System.out.println("b from InheritanceExample: " + super.b);
        System.out.println("a from Calculator: " + super.a);
        super.add();
        super.sum();
    }
}
