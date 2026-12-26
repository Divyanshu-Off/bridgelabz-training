package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Calculates Body Mass Index (BMI) and determines the weight status of a person.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class BmiCalculator {

    private static final double CM_PER_METER = 100.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weightKg = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double heightMeters = heightCm / CM_PER_METER;
        double bmi = weightKg / (heightMeters * heightMeters);

        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.println("BMI: " + bmi);
        System.out.println("Status: " + status);
        input.close();
    }
}
