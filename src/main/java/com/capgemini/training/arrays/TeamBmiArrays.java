package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Computes BMI and weight status for multiple persons using 1D arrays.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class TeamBmiArrays {

    private static final double CM_PER_METER = 100.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.err.println("Invalid number of persons.");
            input.close();
            System.exit(0);
        }

        double[] weights = new double[count];
        double[] heightsCm = new double[count];
        double[] bmis = new double[count];
        String[] statuses = new String[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter weight (kg) and height (cm) for person " + (i + 1) + ": ");
            weights[i] = input.nextDouble();
            heightsCm[i] = input.nextDouble();

            double heightMeters = heightsCm[i] / CM_PER_METER;
            bmis[i] = weights[i] / (heightMeters * heightMeters);
            statuses[i] = determineStatus(bmis[i]);
        }

        for (int i = 0; i < count; i++) {
            System.out.println(
                    "Person " + (i + 1) + ": Height=" + heightsCm[i] + " cm, Weight=" + weights[i]
                            + " kg, BMI=" + bmis[i] + ", Status=" + statuses[i]
            );
        }
        input.close();
    }

    private static String determineStatus(double bmi) {
        if (bmi <= 18.4) {
            return "Underweight";
        } else if (bmi <= 24.9) {
            return "Normal";
        } else if (bmi <= 39.9) {
            return "Overweight";
        }
        return "Obese";
    }
}
