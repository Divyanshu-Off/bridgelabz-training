package com.capgemini.training.programmingelement;

/**
 * Calculates Harry's age based on his birth year and the current year.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class HarryAge {

    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}
