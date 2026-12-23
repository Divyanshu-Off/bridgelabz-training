package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the side length of a square from its perimeter.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SquareSideFromPerimeter {

    private static final int SQUARE_SIDES = 4;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        double side = perimeter / SQUARE_SIDES;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
