package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sums numbers entered by the user until 0 or a negative number is entered, using break.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SumUntilZeroOrNegative {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        while (true) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = input.nextDouble();

            if (value <= 0.0) {
                break;
            }
            total += value;
        }

        System.out.println("Total sum = " + total);
        input.close();
    }
}
