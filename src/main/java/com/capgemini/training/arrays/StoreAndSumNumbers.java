package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Stores up to 10 positive numbers in an array until 0 or negative is entered, then sums them.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class StoreAndSumNumbers {

    private static final int MAX_NUMBERS = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] values = new double[MAX_NUMBERS];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == MAX_NUMBERS) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double entry = input.nextDouble();
            if (entry <= 0.0) {
                break;
            }
            values[index] = entry;
            index++;
        }

        System.out.println("Stored numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }
        System.out.println("Total sum = " + total);
        input.close();
    }
}
