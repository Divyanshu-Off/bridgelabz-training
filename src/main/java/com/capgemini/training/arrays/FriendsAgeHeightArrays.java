package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony using arrays.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class FriendsAgeHeightArrays {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age and height for " + names[i] + ": ");
            ages[i] = input.nextInt();
            heights[i] = input.nextDouble();
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend is " + names[youngestIndex] + " (age " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend is " + names[tallestIndex] + " (height " + heights[tallestIndex] + ")");
        input.close();
    }
}
