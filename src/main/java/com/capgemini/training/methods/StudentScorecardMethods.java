package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Generates random 2-digit PCM scores for students, computes total/average/percentage,
 * and displays the scorecard in tabular format.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class StudentScorecardMethods {

    private static final int SUBJECT_COUNT = 3;

    public static int[][] generatePcmScores(int studentCount) {
        int[][] scores = new int[studentCount][SUBJECT_COUNT];
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }
        return scores;
    }

    public static double[][] calculateStats(int[][] scores) {
        double[][] stats = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = Math.round((total / SUBJECT_COUNT) * 100.0) / 100.0;
            double percentage = Math.round((total / (SUBJECT_COUNT * 100.0) * 100.0) * 100.0) / 100.0;
            stats[i][0] = total;
            stats[i][1] = average;
            stats[i][2] = percentage;
        }
        return stats;
    }

    public static void displayScorecard(int[][] scores, double[][] stats) {
        System.out.println("Student\tPhysics\tChem\tMaths\tTotal\tAverage\tPercentage");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(
                    (i + 1) + "\t" + scores[i][0] + "\t" + scores[i][1] + "\t" + scores[i][2]
                            + "\t" + stats[i][0] + "\t" + stats[i][1] + "\t" + stats[i][2] + "%"
            );
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = input.nextInt();

        int[][] scores = generatePcmScores(studentCount);
        double[][] stats = calculateStats(scores);
        displayScorecard(scores, stats);
        input.close();
    }
}
