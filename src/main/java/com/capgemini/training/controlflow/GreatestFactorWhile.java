package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number besides itself using a while loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class GreatestFactorWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int greatestFactor = 1;
        int counter = number - 1;
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        System.out.println("Greatest factor of " + number + " besides itself is " + greatestFactor);
        input.close();
    }
}
