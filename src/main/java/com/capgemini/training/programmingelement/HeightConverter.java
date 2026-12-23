package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a height in centimeters into feet and remaining inches.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class HeightConverter {

    private static final double CM_PER_INCH = 2.54;
    private static final int INCHES_PER_FOOT = 12;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double totalInches = heightCm / CM_PER_INCH;
        int feet = (int) (totalInches / INCHES_PER_FOOT);
        double inches = totalInches % INCHES_PER_FOOT;

        System.out.println(
                "Your Height in cm is " + heightCm
                        + " while in feet is " + feet
                        + " and inches is " + inches
        );
        input.close();
    }
}
