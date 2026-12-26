package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Computes the sum of n natural numbers using recursion and compares it with the formula.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class NaturalNumberSumRecursive {

    public static int sumUsingRecursion(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumUsingRecursion(n - 1);
    }

    public static int sumUsingFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number < 1) {
            System.err.println("Not a natural number.");
            input.close();
            System.exit(0);
        }

        int recursiveSum = sumUsingRecursion(number);
        int formulaSum = sumUsingFormula(number);

        System.out.println("Recursive sum: " + recursiveSum);
        System.out.println("Formula sum: " + formulaSum);
        System.out.println("Both results match: " + (recursiveSum == formulaSum));
        input.close();
    }
}
