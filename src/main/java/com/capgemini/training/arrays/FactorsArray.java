package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Finds all factors of a number and stores them in a dynamically resized array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class FactorsArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number < 1) {
            System.err.println("Invalid input: please enter a positive integer.");
            input.close();
            System.exit(0);
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index++] = i;
            }
        }

        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
