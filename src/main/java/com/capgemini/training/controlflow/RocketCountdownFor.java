package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Counts down from a user-entered value to 1 using a for loop for a rocket launch.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class RocketCountdownFor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown start value: ");
        int startValue = input.nextInt();

        for (int counter = startValue; counter >= 1; counter--) {
            System.out.println(counter);
        }
        input.close();
    }
}
