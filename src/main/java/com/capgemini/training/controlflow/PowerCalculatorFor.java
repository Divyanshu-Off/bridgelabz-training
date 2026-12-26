package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes the power of a number using a for loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class PowerCalculatorFor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base number (positive integer): ");
        int number = input.nextInt();

        System.out.print("Enter power (non-negative integer): ");
        int power = input.nextInt();

        if (number >= 1 && power >= 0) {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter valid positive integers.");
        }
        input.close();
    }
}
