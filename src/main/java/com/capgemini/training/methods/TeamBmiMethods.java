package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Calculates BMI and weight status for a team of 10 members using a 2D array and methods.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class TeamBmiMethods {

    private static final int TEAM_SIZE = 10;
    private static final double CM_PER_METER = 100.0;

    public static void populateBmi(double[][] personData) {
        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][0];
            double heightMeters = personData[i][1] / CM_PER_METER;
            personData[i][2] = weight / (heightMeters * heightMeters);
        }
    }

    public static String[] determineBmiStatuses(double[][] personData) {
        String[] statuses = new String[personData.length];
        for (int i = 0; i < personData.length; i++) {
            double bmi = personData[i][2];
            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] personData = new double[TEAM_SIZE][3];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) and height (cm) for member " + (i + 1) + ": ");
            personData[i][0] = input.nextDouble();
            personData[i][1] = input.nextDouble();
        }

        populateBmi(personData);
        String[] statuses = determineBmiStatuses(personData);

        for (int i = 0; i < personData.length; i++) {
            System.out.println(
                    "Member " + (i + 1) + ": Weight=" + personData[i][0]
                            + " kg, Height=" + personData[i][1]
                            + " cm, BMI=" + personData[i][2]
                            + ", Status=" + statuses[i]
            );
        }
        input.close();
    }
}
