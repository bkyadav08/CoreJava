package com.corejava.programs;

import java.util.Scanner;

/**
 * A calculator that chooses the operation with if / else if.
 */
public class IfElseCalculator {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            int a = scan.nextInt();
            System.out.print("Enter the second number: ");
            int b = scan.nextInt();

            System.out.println("1 = Add, 2 = Subtract, 3 = Multiply, 4 = Divide, 5 = Remainder");
            System.out.print("Choose an operation: ");
            int choice = scan.nextInt();

            if (choice == 1) {
                System.out.println("Sum = " + (a + b));
            } else if (choice == 2) {
                System.out.println("Difference = " + (a - b));
            } else if (choice == 3) {
                System.out.println("Product = " + (a * b));
            } else if (choice == 4 || choice == 5) {
                if (b == 0) {
                    System.out.println("Cannot divide by zero.");
                } else if (choice == 4) {
                    System.out.println("Quotient = " + (a / b));
                } else {
                    System.out.println("Remainder = " + (a % b));
                }
            } else {
                System.out.println("Please choose a number from 1 to 5.");
            }
        }
    }
}
