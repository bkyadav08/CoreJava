package com.corejava.arrays;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Reads 5 numbers, removes the element at a position chosen by the user,
 * then inserts a new value at another chosen position.
 */
public class RemoveElement {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            int[] numbers = new int[5];
            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Enter value " + (i + 1) + ": ");
                numbers[i] = scan.nextInt();
            }
            System.out.println("Array: " + Arrays.toString(numbers));

            System.out.print("Index to remove (0-" + (numbers.length - 1) + "): ");
            int removeIndex = scan.nextInt();
            if (removeIndex < 0 || removeIndex >= numbers.length) {
                System.out.println("Invalid index.");
                return;
            }
            numbers = remove(numbers, removeIndex);
            System.out.println("After removing: " + Arrays.toString(numbers));

            System.out.print("Index to insert at (0-" + numbers.length + "): ");
            int insertIndex = scan.nextInt();
            if (insertIndex < 0 || insertIndex > numbers.length) {
                System.out.println("Invalid index.");
                return;
            }
            System.out.print("Value to insert: ");
            int value = scan.nextInt();
            numbers = insert(numbers, insertIndex, value);
            System.out.println("After inserting: " + Arrays.toString(numbers));
        }
    }

    static int[] remove(int[] array, int index) {
        int[] result = new int[array.length - 1];
        for (int i = 0, j = 0; i < array.length; i++) {
            if (i != index) {
                result[j++] = array[i];
            }
        }
        return result;
    }

    static int[] insert(int[] array, int index, int value) {
        int[] result = new int[array.length + 1];
        for (int i = 0, j = 0; i < result.length; i++) {
            result[i] = (i == index) ? value : array[j++];
        }
        return result;
    }
}
