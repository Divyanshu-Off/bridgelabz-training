package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Computes percentages and grades for students in Physics, Chemistry, and Maths using 1D arrays.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class StudentGrades1DArray {

    private static final int SUBJECT_COUNT = 3;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = input.nextInt();

        if (studentCount <= 0) {
            System.err.println("Invalid number of students.");
            input.close();
            System.exit(0);
        }

        int[] physics = new int[studentCount];
        int[] chemistry = new int[studentCount];
        int[] maths = new int[studentCount];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Enter Physics, Chemistry, Maths marks for student " + (i + 1) + ": ");
            int p = input.nextInt();
            int c = input.nextInt();
            int m = input.nextInt();

            if (p < 0 || c < 0 || m < 0) {
                System.err.println("Marks cannot be negative. Please re-enter.");
                i--;
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;
            percentages[i] = (double) (p + c + m) / SUBJECT_COUNT;
            grades[i] = computeGrade(percentages[i]);
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.println(
                    "Student " + (i + 1) + ": Physics=" + physics[i]
                            + ", Chemistry=" + chemistry[i]
                            + ", Maths=" + maths[i]
                            + ", Percentage=" + percentages[i] + "%"
                            + ", Grade=" + grades[i]
            );
        }
        input.close();
    }

    private static String computeGrade(double percentage) {
        if (percentage >= 80.0) {
            return "A";
        } else if (percentage >= 70.0) {
            return "B";
        } else if (percentage >= 60.0) {
            return "C";
        } else if (percentage >= 50.0) {
            return "D";
        } else if (percentage >= 40.0) {
            return "E";
        }
        return "R";
    }
}
