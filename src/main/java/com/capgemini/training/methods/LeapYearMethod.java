package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Checks whether a year (>= 1582) is a Leap Year using a method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class LeapYearMethod {

    private static final int GREGORIAN_START_YEAR = 1582;

    public static boolean isLeapYear(int year) {
        if (year < GREGORIAN_START_YEAR) {
            return false;
        }
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}
