package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Divides N chocolates among M children using findRemainderAndQuotient.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class DivideChocolatesMethod {

    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates and number of children: ");
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();

        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
        System.out.println("Chocolates per child: " + result[1] + ", Remaining chocolates: " + result[0]);
        input.close();
    }
}
