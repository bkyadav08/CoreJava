package com.corejava.basics;

import java.util.Scanner;

/**
 * Reads two integers from the user with Scanner.
 */
public class ReadTwoNumbers {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter two numbers: ");
            int a = scan.nextInt();
            int b = scan.nextInt();

            System.out.println("a = " + a + ", b = " + b);
        }
    }
}
