package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Analyzes 5 numbers for sign and parity, and compares the first and last elements.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class NumberAnalysisArray {

    private static final int ARRAY_SIZE = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[ARRAY_SIZE];

        System.out.println("Enter " + ARRAY_SIZE + " numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {
            int value = numbers[i];
            if (value > 0) {
                if (value % 2 == 0) {
                    System.out.println(value + " is positive and even.");
                } else {
                    System.out.println(value + " is positive and odd.");
                }
            } else if (value < 0) {
                System.out.println(value + " is negative.");
            } else {
                System.out.println(value + " is zero.");
            }
        }

        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First element (" + first + ") is equal to last element (" + last + ").");
        } else if (first > last) {
            System.out.println("First element (" + first + ") is greater than last element (" + last + ").");
        } else {
            System.out.println("First element (" + first + ") is less than last element (" + last + ").");
        }
        input.close();
    }
}
