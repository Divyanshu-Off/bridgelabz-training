package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Stores up to 10 digits of a number in an array and finds the largest and second-largest digits.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class LargestTwoDigitsFixedArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            System.exit(0);
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            digits[index++] = (int) (number % 10);
            number /= 10;
            if (index == maxDigit) {
                break;
            }
        }

        int largest = 0;
        int secondLargest = 0;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        input.close();
    }
}
