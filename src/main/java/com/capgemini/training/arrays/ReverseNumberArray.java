package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Reverses a number by storing its digits in an array and creating a reversed array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class ReverseNumberArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            System.exit(0);
        }

        int count = (number == 0) ? 1 : 0;
        int temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        int[] reversed = new int[count];
        for (int i = 0; i < count; i++) {
            reversed[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed digits: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i]);
        }
        System.out.println();
        input.close();
    }
}
