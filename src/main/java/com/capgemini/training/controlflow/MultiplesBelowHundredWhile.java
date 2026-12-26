package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all multiples of a user-entered positive integer (< 100) below 100 using a while loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class MultiplesBelowHundredWhile {

    private static final int UPPER_LIMIT = 100;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number >= 1 && number < UPPER_LIMIT) {
            System.out.println("Multiples of " + number + " below 100:");
            int counter = UPPER_LIMIT - 1;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }
        input.close();
    }
}
