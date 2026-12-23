package com.corejava.arrays;

/**
 * Loops over a String and prints each character with its index.
 */
public class StringCharacters {

    public static void main(String[] args) {
        String text = "Agile and Scrum";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            System.out.println(i + ": " + ch);
        }
    }
}
