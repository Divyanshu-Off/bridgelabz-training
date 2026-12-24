package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Counts the frequency of each digit (0-9) in a user-entered number using arrays.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class DigitFrequencyArray {

    private static final int DIGIT_BASE = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative number: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            System.exit(0);
        }

        int count = (number == 0) ? 1 : 0;
        long temp = number;
        while (temp > 0) {
            count++;
            temp /= DIGIT_BASE;
        }

        int[] digits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (number % DIGIT_BASE);
            number /= DIGIT_BASE;
        }

        int[] frequency = new int[DIGIT_BASE];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("Digit frequencies:");
        for (int d = 0; d < frequency.length; d++) {
            if (frequency[d] > 0) {
                System.out.println("Digit " + d + ": " + frequency[d]);
            }
        }
        input.close();
    }
}
