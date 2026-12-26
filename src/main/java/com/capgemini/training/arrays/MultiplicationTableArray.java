package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Stores and displays the multiplication table (1 to 10) of a number using an array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class MultiplicationTableArray {

    private static final int TABLE_SIZE = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] table = new int[TABLE_SIZE];
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }
        input.close();
    }
}
