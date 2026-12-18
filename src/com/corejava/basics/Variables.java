package com.corejava.basics;

/**
 * Local, instance, final and static variables.
 */
public class Variables {

    public final int instanceConstant = 9;
    public static int staticVariable = 98;

    public static void main(String[] args) {
        int localVariable = 0;
        System.out.println("Local variable: " + localVariable);
        System.out.println("Static variable: " + staticVariable);

        Variables variables = new Variables();
        System.out.println("Final instance variable: " + variables.instanceConstant);
    }
}
