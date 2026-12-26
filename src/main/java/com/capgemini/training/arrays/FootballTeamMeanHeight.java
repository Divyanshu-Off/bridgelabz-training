package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Calculates the mean height of 11 football players using an array.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class FootballTeamMeanHeight {

    private static final int TEAM_SIZE = 11;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] heights = new double[TEAM_SIZE];
        double sum = 0.0;

        System.out.println("Enter heights of " + TEAM_SIZE + " players:");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = input.nextDouble();
            sum += heights[i];
        }

        double meanHeight = sum / heights.length;
        System.out.println("Mean height of the football team is " + meanHeight);
        input.close();
    }
}
