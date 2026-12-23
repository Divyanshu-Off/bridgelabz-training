package com.capgemini.training.programmingelement;

/**
 * Calculates the discount amount and final discounted course fee.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class UniversityFeeDiscount {

    public static void main(String[] args) {
        double fee = 125000.0;
        double discountPercent = 10.0;

        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        System.out.println(
                "The discount amount is INR " + discount
                        + " and final discounted fee is INR " + finalFee
        );
    }
}
