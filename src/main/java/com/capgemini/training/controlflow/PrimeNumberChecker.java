package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a user-entered number is a prime number.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class PrimeNumberChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        boolean isPrime = number > 1;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }
        input.close();
    }
}
