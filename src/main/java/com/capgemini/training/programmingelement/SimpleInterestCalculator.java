package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates Simple Interest from user-provided principal, rate, and time.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SimpleInterestCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time (years): ");
        double time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println(
                "The Simple Interest is " + simpleInterest
                        + " for Principal " + principal
                        + ", Rate of Interest " + rate
                        + " and Time " + time
        );
        input.close();
    }
}
