package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes average percentage mark, grade, and remarks for Physics, Chemistry, and Maths.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class GradeCalculator {

    private static final int SUBJECT_COUNT = 3;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        double averageMark = (physics + chemistry + maths) / SUBJECT_COUNT;
        String grade;
        String remarks;

        if (averageMark >= 80.0) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMark >= 70.0) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMark >= 60.0) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMark >= 50.0) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMark >= 40.0) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.println("Average Mark: " + averageMark + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        input.close();
    }
}
