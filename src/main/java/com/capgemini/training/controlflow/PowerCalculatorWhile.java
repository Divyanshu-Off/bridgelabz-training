package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes the power of a number using a while loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class PowerCalculatorWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base number: ");
        int number = input.nextInt();

        System.out.print("Enter power: ");
        int power = input.nextInt();

        long result = 1;
        int counter = 0;

        while (counter < power) {
            result *= number;
            counter++;
        }

        System.out.println(number + " raised to the power " + power + " is " + result);
        input.close();
    }
}
