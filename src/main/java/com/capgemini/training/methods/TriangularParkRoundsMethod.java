package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Computes the number of rounds needed to complete a 5 km run in a triangular park.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class TriangularParkRoundsMethod {

    private static final double TARGET_DISTANCE_METERS = 5000.0;

    public static double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        return TARGET_DISTANCE_METERS / perimeter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 3 sides of the triangle in meters: ");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        double rounds = calculateRounds(side1, side2, side3);
        System.out.println("Total number of rounds to complete 5 km: " + rounds);
        input.close();
    }
}
