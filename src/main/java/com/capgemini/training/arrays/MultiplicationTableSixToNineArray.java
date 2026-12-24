package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Stores and displays the multiplication table from 6 to 9 of a given number using an array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class MultiplicationTableSixToNineArray {

    private static final int START_MULTIPLIER = 6;
    private static final int END_MULTIPLIER = 9;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] multiplicationResult = new int[END_MULTIPLIER - START_MULTIPLIER + 1];
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (START_MULTIPLIER + i);
        }

        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (START_MULTIPLIER + i) + " = " + multiplicationResult[i]);
        }
        input.close();
    }
}
