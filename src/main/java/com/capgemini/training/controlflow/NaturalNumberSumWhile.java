package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes the sum of n natural numbers using a while loop and compares it with the formula.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class NaturalNumberSumWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / 2;
            int loopSum = 0;
            int counter = 1;

            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            System.out.println("Formula sum: " + formulaSum);
            System.out.println("While loop sum: " + loopSum);
            System.out.println("Both results match: " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
