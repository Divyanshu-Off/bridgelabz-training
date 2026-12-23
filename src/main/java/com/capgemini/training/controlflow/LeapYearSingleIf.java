package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a year (>= 1582) is a Leap Year using a single if condition with logical operators.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class LeapYearSingleIf {

    private static final int GREGORIAN_START_YEAR = 1582;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (year >= GREGORIAN_START_YEAR && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}
