package com.corejava.programs;

import java.util.Scanner;

/**
 * A calculator that chooses the operation with a switch statement.
 */
public class SwitchCaseCalculator {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            int a = scan.nextInt();
            System.out.print("Enter the second number: ");
            int b = scan.nextInt();

            System.out.println("1 = Add, 2 = Subtract, 3 = Multiply, 4 = Divide");
            System.out.print("Choose an operation: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Sum = " + (a + b));
                    break;
                case 2:
                    System.out.println("Difference = " + (a - b));
                    break;
                case 3:
                    System.out.println("Product = " + (a * b));
                    break;
                case 4:
                    if (b == 0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Quotient = " + (a / b));
                    }
                    break;
                default:
                    System.out.println("Please choose a number from 1 to 4.");
            }
        }
    }
}
