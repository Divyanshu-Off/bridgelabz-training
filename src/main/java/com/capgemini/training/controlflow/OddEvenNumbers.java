package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prints whether each number from 1 to a given natural number is odd or even.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class OddEvenNumbers {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
