package com.corejava.arrays;

import java.util.Scanner;

/**
 * Reads 5 numbers into an array, replaces the last one with 0, and prints the sum.
 */
public class ArraySum {

    public static void main(String[] args) {
        int[] numbers = new int[5];
        // int[] numbers = {1, 2, 3, 4, 5}; // an array can also be initialized like this

        try (Scanner scan = new Scanner(System.in)) {
            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Enter value " + (i + 1) + ": ");
                numbers[i] = scan.nextInt();
            }
        }

        numbers[4] = 0; // replace the value at index 4

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
            sum += numbers[i];
        }
        System.out.println("Sum: " + sum);
    }
}
