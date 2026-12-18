package com.corejava.programs;

/**
 * Sum of the numbers 1 to 100 (= 5050).
 */
public class SumOfFirst100 {

    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum of 1 to 100: " + sum);
    }
}
