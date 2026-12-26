package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Computes FizzBuzz from 0 to a positive integer and stores results in a String array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class FizzBuzzArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number < 1) {
            System.err.println("Invalid input: please enter a positive integer.");
            input.close();
            System.exit(0);
        }

        String[] results = new String[number + 1];
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }
        input.close();
    }
}
