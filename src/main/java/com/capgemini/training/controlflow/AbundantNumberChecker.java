package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a user-entered number is an Abundant number.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class AbundantNumberChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int divisorSum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                divisorSum += i;
            }
        }

        if (divisorSum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is Not an Abundant Number");
        }
        input.close();
    }
}
