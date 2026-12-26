package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Determines whether a user-entered integer is positive, negative, or zero.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class NumberSignChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
        input.close();
    }
}
