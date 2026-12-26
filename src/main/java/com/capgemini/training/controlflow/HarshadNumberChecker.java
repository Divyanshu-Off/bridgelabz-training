package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a user-entered number is a Harshad number.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class HarshadNumberChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int remaining = number;
        int digitSum = 0;

        while (remaining != 0) {
            digitSum += remaining % 10;
            remaining /= 10;
        }

        if (digitSum != 0 && number % digitSum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is Not a Harshad Number");
        }
        input.close();
    }
}
