package com.corejava.programs;

import java.util.Scanner;

/**
 * Prints the multiplication table (1 to 10) of a number entered by the user.
 */
public class MultiplicationTable {

    public static void main(String[] args) {
        int number;
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            number = scan.nextInt();
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}
