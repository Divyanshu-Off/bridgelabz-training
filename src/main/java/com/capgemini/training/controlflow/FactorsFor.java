package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all factors of a positive integer (excluding itself) using a for loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FactorsFor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            System.out.println("Factors of " + number + ":");
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
