package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Calculates the maximum number of handshakes among N students using a method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class MaximumHandshakesMethod {

    public static int calculateMaxHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int handshakes = calculateMaxHandshakes(numberOfStudents);
        System.out.println("Maximum number of possible handshakes: " + handshakes);
        input.close();
    }
}
