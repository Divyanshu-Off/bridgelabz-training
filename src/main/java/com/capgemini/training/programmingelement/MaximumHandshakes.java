package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the maximum number of handshakes among N students.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class MaximumHandshakes {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println(
                "The maximum number of possible handshakes among " + numberOfStudents
                        + " students is " + handshakes
        );
        input.close();
    }
}
