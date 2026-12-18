package com.corejava.programs;

import java.util.Scanner;

/**
 * Factorial of a number entered by the user (uses long; overflows above 20!).
 */
public class Factorial {

    public static void main(String[] args) {
        int n;
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            n = scan.nextInt();
        }
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            return;
        }
        if (n > 20) {
            System.out.println("Too large: the result does not fit in a long (max 20).");
            return;
        }

        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(n + "! = " + factorial);
    }
}
