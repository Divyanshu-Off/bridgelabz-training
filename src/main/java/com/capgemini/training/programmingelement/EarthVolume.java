package com.capgemini.training.programmingelement;

/**
 * Computes the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class EarthVolume {

    private static final double EARTH_RADIUS_KM = 6378.0;
    private static final double KM_PER_MILE = 1.6;

    public static void main(String[] args) {
        double volumeCubicKm = (4.0 / 3.0) * Math.PI * Math.pow(EARTH_RADIUS_KM, 3);
        double radiusMiles = EARTH_RADIUS_KM / KM_PER_MILE;
        double volumeCubicMiles = (4.0 / 3.0) * Math.PI * Math.pow(radiusMiles, 3);

        System.out.println(
                "The volume of earth in cubic kilometers is " + volumeCubicKm
                        + " and cubic miles is " + volumeCubicMiles
        );
    }
}
