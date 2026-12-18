package com.corejava.programs;

import java.util.Scanner;

/**
 * Prints the first n Fibonacci numbers: 0 1 1 2 3 5 8 ...
 */
public class FibonacciSeries {

    public static void main(String[] args) {
        int count;
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("How many numbers? ");
            count = scan.nextInt();
        }

        long current = 0;
        long next = 1;
        System.out.print("Fibonacci series of " + count + " numbers: ");
        for (int i = 1; i <= count; i++) {
            System.out.print(current + " ");
            long sum = current + next;
            current = next;
            next = sum;
        }
        System.out.println();
    }
}
