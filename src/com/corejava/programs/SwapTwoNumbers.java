package com.corejava.programs;

import java.util.Scanner;

/**
 * Swaps two numbers using a temporary variable.
 */
public class SwapTwoNumbers {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            int a = scan.nextInt();
            System.out.print("Enter the second number: ");
            int b = scan.nextInt();

            int temp = a;
            a = b;
            b = temp;

            System.out.println("After swap: first = " + a + ", second = " + b);
        }
    }
}
