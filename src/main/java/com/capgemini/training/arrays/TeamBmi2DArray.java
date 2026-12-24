package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Computes BMI and weight status for multiple persons using a 2D array for numeric data.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class TeamBmi2DArray {

    private static final double CM_PER_METER = 100.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number of persons.");
            input.close();
            System.exit(0);
        }

        // Columns: 0 = weight (kg), 1 = height (cm), 2 = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) and height (cm) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            double heightCm = input.nextDouble();

            if (weight <= 0 || heightCm <= 0) {
                System.err.println("Please enter positive values.");
                i--;
                continue;
            }

            double heightMeters = heightCm / CM_PER_METER;
            double bmi = weight / (heightMeters * heightMeters);

            personData[i][0] = weight;
            personData[i][1] = heightCm;
            personData[i][2] = bmi;
            weightStatus[i] = determineStatus(bmi);
        }

        for (int i = 0; i < personData.length; i++) {
            System.out.println(
                    "Person " + (i + 1) + ": Weight=" + personData[i][0]
                            + " kg, Height=" + personData[i][1]
                            + " cm, BMI=" + personData[i][2]
                            + ", Status=" + weightStatus[i]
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
