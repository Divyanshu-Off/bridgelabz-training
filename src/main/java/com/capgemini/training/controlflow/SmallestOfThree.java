package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks if the first number is the smallest among three numbers.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SmallestOfThree {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        boolean isFirstSmallest = (number1 < number2) && (number1 < number3);

        System.out.println("Is the first number the smallest? " + isFirstSmallest);
        input.close();
    }
}
