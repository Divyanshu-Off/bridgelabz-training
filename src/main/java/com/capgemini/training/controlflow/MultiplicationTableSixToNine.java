package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prints the multiplication table of a given number from 6 to 9.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class MultiplicationTableSixToNine {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }
        input.close();
    }
}
