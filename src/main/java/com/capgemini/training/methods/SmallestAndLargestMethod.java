package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Finds the smallest and largest of three integers using a single method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class SmallestAndLargestMethod {

    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));
        return new int[]{smallest, largest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter three integers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        int[] result = findSmallestAndLargest(number1, number2, number3);
        System.out.println("Smallest: " + result[0] + ", Largest: " + result[1]);
        input.close();
    }
}
