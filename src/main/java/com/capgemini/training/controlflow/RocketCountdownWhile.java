package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Counts down from a user-entered value to 1 using a while loop for a rocket launch.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class RocketCountdownWhile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown start value: ");
        int counter = input.nextInt();

        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
        input.close();
    }
}
