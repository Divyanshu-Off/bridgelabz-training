package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Calculates an employee's bonus amount based on years of service.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class EmployeeBonus {

    private static final double BONUS_RATE = 0.05;
    private static final int MIN_SERVICE_YEARS = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = 0.0;
        if (yearsOfService > MIN_SERVICE_YEARS) {
            bonus = salary * BONUS_RATE;
        }

        System.out.println("Bonus amount: " + bonus);
        input.close();
    }
}
