package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Computes percentages and grades for students in Physics, Chemistry, and Maths using a 2D array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class StudentGrades2DArray {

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

        // Columns: 0 = Physics, 1 = Chemistry, 2 = Maths
        int[][] marks = new int[studentCount][SUBJECT_COUNT];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Physics, Chemistry, Maths marks for student " + (i + 1) + ": ");
            int p = input.nextInt();
            int c = input.nextInt();
            int m = input.nextInt();

            if (p < 0 || c < 0 || m < 0) {
                System.err.println("Marks cannot be negative. Please re-enter.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
            percentages[i] = (double) (p + c + m) / SUBJECT_COUNT;
            grades[i] = computeGrade(percentages[i]);
        }

        for (int i = 0; i < marks.length; i++) {
            System.out.println(
                    "Student " + (i + 1) + ": Physics=" + marks[i][0]
                            + ", Chemistry=" + marks[i][1]
                            + ", Maths=" + marks[i][2]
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
