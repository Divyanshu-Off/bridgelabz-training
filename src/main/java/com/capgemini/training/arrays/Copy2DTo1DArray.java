package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Reads a 2D array (matrix) and copies its elements into a 1D array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class Copy2DTo1DArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions.");
            input.close();
            System.exit(0);
        }

        int[][] matrix = new int[rows][columns];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        int[] flattened = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                flattened[index++] = matrix[i][j];
            }
        }

        System.out.print("1D Array elements: ");
        for (int i = 0; i < flattened.length; i++) {
            System.out.print(flattened[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
