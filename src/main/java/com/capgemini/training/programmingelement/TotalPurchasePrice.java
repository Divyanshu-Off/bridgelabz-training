package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the total purchase price given unit price and quantity.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class TotalPurchasePrice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter unit price (INR): ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        double totalPrice = unitPrice * quantity;

        System.out.println(
                "The total purchase price is INR " + totalPrice
                        + " if the quantity " + quantity
                        + " and unit price is INR " + unitPrice
        );
        input.close();
    }
}
