package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes the factorial of a positive integer using a for loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FactorialFor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number.");
        }
        input.close();
    }
}
