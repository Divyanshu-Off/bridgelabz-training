package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a user-entered number is divisible by 5.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class DivisibleByFive {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        boolean isDivisible = (number % 5 == 0);

        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        input.close();
    }
}
