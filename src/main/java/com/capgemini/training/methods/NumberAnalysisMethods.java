package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Analyzes 5 numbers for sign and parity, and compares the first and last elements using methods.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class NumberAnalysisMethods {

    private static final int ARRAY_SIZE = 5;

    public static boolean isPositive(int number) {
        return number >= 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 < number2) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[ARRAY_SIZE];

        System.out.println("Enter " + ARRAY_SIZE + " numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        for (int value : numbers) {
            if (isPositive(value)) {
                System.out.println(value + " is positive and " + (isEven(value) ? "even" : "odd"));
            } else {
                System.out.println(value + " is negative");
            }
        }

        int comparison = compare(numbers[0], numbers[numbers.length - 1]);
        if (comparison > 0) {
            System.out.println("First element is greater than last element.");
        } else if (comparison < 0) {
            System.out.println("First element is less than last element.");
        } else {
            System.out.println("First element is equal to last element.");
        }
        input.close();
    }
}
