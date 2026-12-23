package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Swaps two user-provided numbers and prints the result.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SwapTwoNumbers {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
        input.close();
    }
}
