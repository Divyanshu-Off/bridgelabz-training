package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Finds the real roots of a quadratic equation ax^2 + bx + c = 0 using a method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class Quadratic {

    public static double[] findRoots(double a, double b, double c) {
        // Standard discriminant for ax^2 + bx + c = 0
        double delta = Math.pow(b, 2) - 4.0 * a * c;

        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2.0 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2.0 * a);
            return new double[]{root1, root2};
        } else if (delta == 0) {
            double root = -b / (2.0 * a);
            return new double[]{root};
        }
        return new double[0];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter coefficients a, b, and c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        double[] roots = findRoots(a, b, c);
        if (roots.length == 0) {
            System.out.println("No real roots.");
        } else if (roots.length == 1) {
            System.out.println("One root: " + roots[0]);
        } else {
            System.out.println("Two roots: " + roots[0] + " and " + roots[1]);
        }
        input.close();
    }
}
