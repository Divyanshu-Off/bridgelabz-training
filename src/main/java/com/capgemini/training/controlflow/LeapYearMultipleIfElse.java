package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a year (>= 1582) is a Leap Year using multiple if-else statements.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class LeapYearMultipleIfElse {

    private static final int GREGORIAN_START_YEAR = 1582;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (year < GREGORIAN_START_YEAR) {
            System.out.println("Year must be >= " + GREGORIAN_START_YEAR + " (Gregorian calendar).");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}
