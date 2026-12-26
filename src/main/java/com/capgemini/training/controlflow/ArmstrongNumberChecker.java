package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a user-entered number is an Armstrong number.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class ArmstrongNumberChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int originalNumber = number;
        int sum = 0;

        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber /= 10;
        }

        if (sum == number) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }
        input.close();
    }
}
