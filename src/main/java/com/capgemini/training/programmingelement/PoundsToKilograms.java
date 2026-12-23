package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a person's weight from pounds to kilograms.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class PoundsToKilograms {

    // 1 kilogram equals approximately 2.2 pounds
    private static final double POUNDS_PER_KG = 2.2;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds / POUNDS_PER_KG;

        System.out.println(
                "The weight of the person in pound is " + weightInPounds
                        + " and in kg is " + weightInKg
        );
        input.close();
    }
}
