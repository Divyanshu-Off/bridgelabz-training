package com.capgemini.training.programmingelement;

/**
 * Converts a fixed distance of 10.8 kilometers to miles.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class KmToMilesFixed {

    private static final double MILES_PER_KM = 1.6;

    public static void main(String[] args) {
        double distanceKm = 10.8;
        double distanceMiles = distanceKm * MILES_PER_KM;

        System.out.println("The distance " + distanceKm + " km in miles is " + distanceMiles);
    }
}
