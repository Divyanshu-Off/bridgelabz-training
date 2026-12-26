package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Computes the remainder and quotient of two integers using a method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class QuotientAndRemainderMethod {

    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number and divisor: ");
        int number = input.nextInt();
        int divisor = input.nextInt();

        int[] result = findRemainderAndQuotient(number, divisor);
        System.out.println("Remainder: " + result[0] + ", Quotient: " + result[1]);
        input.close();
    }
}
