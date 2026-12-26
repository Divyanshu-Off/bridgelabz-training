package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Stores all digits of a number in a dynamically resized array and finds the two largest digits.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class LargestTwoDigitsDynamicArray {

    private static final int CAPACITY_INCREMENT = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            System.exit(0);
        }

        int maxDigit = CAPACITY_INCREMENT;
        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += CAPACITY_INCREMENT;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index++] = (int) (number % 10);
            number /= 10;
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
