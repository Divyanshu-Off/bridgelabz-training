package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sums numbers entered by the user until 0 is entered.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SumUntilZero {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        while (value != 0.0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        System.out.println("Total sum = " + total);
        input.close();
    }
}
