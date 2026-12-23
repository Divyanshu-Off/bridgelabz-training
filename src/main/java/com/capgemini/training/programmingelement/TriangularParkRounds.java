package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes the number of rounds an athlete must run around a triangular park to complete 5 km.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class TriangularParkRounds {

    private static final double TARGET_DISTANCE_METERS = 5000.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 in meters: ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double totalRounds = TARGET_DISTANCE_METERS / perimeter;

        System.out.println(
                "The total number of rounds the athlete will run is " + totalRounds + " to complete 5 km"
        );
        input.close();
    }
}
