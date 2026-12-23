package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a triangle in square inches and square centimeters.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class TriangleArea {

    private static final double CM_PER_INCH = 2.54;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaSqInches = 0.5 * base * height;
        double areaSqCm = areaSqInches * CM_PER_INCH * CM_PER_INCH;

        System.out.println(
                "The Area of the triangle in sq in is " + areaSqInches
                        + " and sq cm is " + areaSqCm
        );
        input.close();
    }
}
