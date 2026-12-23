package com.capgemini.training.programmingelement;

/**
 * Calculates profit and profit percentage from cost price and selling price.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class ProfitAndLoss {

    public static void main(String[] args) {
        double costPrice = 129.0;
        double sellingPrice = 191.0;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100.0;

        System.out.println(
                "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                        + "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage
        );
    }
}
