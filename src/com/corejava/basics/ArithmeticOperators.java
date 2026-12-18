package com.corejava.basics;

/**
 * Basic arithmetic operators and an even/odd check.
 */
public class ArithmeticOperators {

    public static void main(String[] args) {
        int a = 3;
        int b = 4;

        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        int quotient = a / b; // integer division drops the decimal part: 3 / 4 = 0
        double exactQuotient = (double) a / b;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Integer division: " + quotient);
        System.out.println("Decimal division: " + exactQuotient);

        if (sum % 2 == 0) {
            System.out.println(sum + " is even");
        } else {
            System.out.println(sum + " is odd");
        }
    }
}
