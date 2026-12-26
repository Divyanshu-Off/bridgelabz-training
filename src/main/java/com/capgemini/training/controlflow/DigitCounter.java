package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Counts the number of digits in an integer entered by the user.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class DigitCounter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int count = 0;
        int remaining = Math.abs(number);

        if (remaining == 0) {
            count = 1;
        } else {
            while (remaining != 0) {
                remaining /= 10;
                count++;
            }
        }

        System.out.println("Number of digits in " + number + " is " + count);
        input.close();
    }
}
