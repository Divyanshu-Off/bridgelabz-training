package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all multiples of a user-entered positive integer (< 100) below 100 using a for loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class MultiplesBelowHundredFor {

    private static final int UPPER_LIMIT = 100;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number >= 1 && number < UPPER_LIMIT) {
            System.out.println("Multiples of " + number + " below 100:");
            for (int i = UPPER_LIMIT - 1; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }
        input.close();
    }
}
