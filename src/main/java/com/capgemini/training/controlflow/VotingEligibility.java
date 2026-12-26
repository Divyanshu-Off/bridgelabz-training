package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether a person is eligible to vote based on age.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class VotingEligibility {

    private static final int VOTING_AGE = 18;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        if (age >= VOTING_AGE) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        input.close();
    }
}
