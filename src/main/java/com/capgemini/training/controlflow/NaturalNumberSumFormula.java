package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks if a number is a natural number and computes the sum of n natural numbers.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class NaturalNumberSumFormula {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number >= 1) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
