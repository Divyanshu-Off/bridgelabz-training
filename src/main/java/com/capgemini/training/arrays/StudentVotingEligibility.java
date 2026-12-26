package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Checks voting eligibility for 10 students based on their ages stored in an array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class StudentVotingEligibility {

    private static final int STUDENT_COUNT = 10;
    private static final int VOTING_AGE = 18;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[STUDENT_COUNT];

        System.out.println("Enter ages of " + STUDENT_COUNT + " students:");
        for (int i = 0; i < ages.length; i++) {
            ages[i] = input.nextInt();
        }

        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.err.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= VOTING_AGE) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }
        input.close();
    }
}
