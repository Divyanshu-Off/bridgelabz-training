package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a distance in feet into yards and miles.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FeetToYardsAndMiles {

    private static final double FEET_PER_YARD = 3.0;
    private static final double YARDS_PER_MILE = 1760.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / FEET_PER_YARD;
        double distanceInMiles = distanceInYards / YARDS_PER_MILE;

        System.out.println(
                "The distance in yards is " + distanceInYards
                        + " while the distance in miles is " + distanceInMiles
        );
        input.close();
    }
}
