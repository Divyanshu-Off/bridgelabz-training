package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Calculates Simple Interest using a dedicated method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class SimpleInterestMethod {

    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal, Rate, and Time: ");
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        double simpleInterest = calculateSimpleInterest(principal, rate, time);

        System.out.println(
                "The Simple Interest is " + simpleInterest
                        + " for Principal " + principal
                        + ", Rate of Interest " + rate
                        + " and Time " + time
        );
        input.close();
    }
}
