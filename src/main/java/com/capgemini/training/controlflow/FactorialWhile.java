package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes the factorial of a positive integer using a while loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FactorialWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial *= counter;
                counter++;
            }
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
