package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Checks voting eligibility for 10 students using the canStudentVote method.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class StudentVoteChecker {

    private static final int STUDENT_COUNT = 10;
    private static final int VOTING_AGE = 18;

    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false;
        }
        return age >= VOTING_AGE;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();
        int[] ages = new int[STUDENT_COUNT];

        System.out.println("Enter ages of " + STUDENT_COUNT + " students:");
        for (int i = 0; i < ages.length; i++) {
            ages[i] = input.nextInt();
        }

        for (int i = 0; i < ages.length; i++) {
            if (checker.canStudentVote(ages[i])) {
                System.out.println("Student " + (i + 1) + " (age " + ages[i] + ") can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " (age " + ages[i] + ") cannot vote.");
            }
        }
        input.close();
    }
}
