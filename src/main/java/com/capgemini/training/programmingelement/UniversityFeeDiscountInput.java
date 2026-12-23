package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the discount amount and final fee from user-provided fee and discount percentage.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class UniversityFeeDiscountInput {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee (INR): ");
        double fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        System.out.println(
                "The discount amount is INR " + discount
                        + " and final discounted fee is INR " + finalFee
        );
        input.close();
    }
}
