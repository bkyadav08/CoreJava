package com.corejava.oop;

/**
 * Static variables and methods belong to the class, so they can be used without creating an object.
 */
public class StaticMembers {

    int instanceValue = 10;
    static int staticValue = 19;

    static void display() {
        System.out.println("Static method called without an object");
    }

    public static void main(String[] args) {
        display();
        System.out.println("Static value: " + staticValue);

        StaticMembers object = new StaticMembers(); // instance fields need an object
        System.out.println("Instance value: " + object.instanceValue);
    }
}
