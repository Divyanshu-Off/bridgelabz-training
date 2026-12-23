package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all factors of a positive integer (excluding itself) using a while loop.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FactorsWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            System.out.println("Factors of " + number + ":");
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
