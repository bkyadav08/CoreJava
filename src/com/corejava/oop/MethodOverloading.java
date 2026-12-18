package com.corejava.oop;

/**
 * Method overloading: same method name, different parameter lists.
 */
public class MethodOverloading {

    void sum() {
        System.out.println("No parameters");
    }

    void sum(int a) {
        System.out.println("One parameter: " + a);
    }

    void sum(int a, int b) {
        System.out.println("Two int parameters, sum = " + (a + b));
    }

    void sum(float a, float b) {
        System.out.println("Two float parameters, sum = " + (a + b));
    }

    public static void main(String[] args) {
        MethodOverloading demo = new MethodOverloading();
        demo.sum();
        demo.sum(5);
        demo.sum(4, 5);
        demo.sum(5.5f, 6.5f);
    }
}
