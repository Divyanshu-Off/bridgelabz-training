package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Finds the sum of n natural numbers using a loop inside a method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class NaturalNumberSumMethod {

    public static int calculateNaturalSum(int number) {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            System.out.println("Sum of " + number + " natural numbers is " + calculateNaturalSum(number));
        } else {
            System.out.println("Please enter a natural number (>= 1).");
        }
        input.close();
    }
}
