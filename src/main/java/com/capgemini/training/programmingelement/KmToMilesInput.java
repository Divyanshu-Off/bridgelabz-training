package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a user-provided distance in kilometers to miles.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class KmToMilesInput {

    private static final double KM_PER_MILE = 1.6;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();

        double miles = km / KM_PER_MILE;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
