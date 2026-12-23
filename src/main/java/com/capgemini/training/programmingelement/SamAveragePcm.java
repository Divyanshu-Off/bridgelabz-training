package com.capgemini.training.programmingelement;

/**
 * Calculates Sam's average percentage mark in Physics, Chemistry, and Maths.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class SamAveragePcm {

    private static final int SUBJECT_COUNT = 3;

    public static void main(String[] args) {
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;

        double averageMark = (double) (mathsMark + physicsMark + chemistryMark) / SUBJECT_COUNT;

        System.out.println("Sam's average mark in PCM is " + averageMark);
    }
}
