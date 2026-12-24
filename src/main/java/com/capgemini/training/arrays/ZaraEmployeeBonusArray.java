package com.capgemini.training.arrays;

import java.util.Scanner;

/**
 * Calculates bonuses and new salaries for 10 Zara employees based on years of service.
 *
 * @author Divyanshu
 * @since 24-12-2026
 */
public class ZaraEmployeeBonusArray {

    private static final int EMPLOYEE_COUNT = 10;
    private static final double HIGH_BONUS_RATE = 0.05;
    private static final double LOW_BONUS_RATE = 0.02;
    private static final int SERVICE_THRESHOLD = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] salaries = new double[EMPLOYEE_COUNT];
        double[] yearsOfService = new double[EMPLOYEE_COUNT];
        double[] bonuses = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];

        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.print("Enter salary and years of service for employee " + (i + 1) + ": ");
            double salary = input.nextDouble();
            double service = input.nextDouble();

            if (salary <= 0 || service < 0) {
                System.err.println("Invalid salary or years of service. Please re-enter.");
                i--;
                continue;
            }
            salaries[i] = salary;
            yearsOfService[i] = service;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            double rate = (yearsOfService[i] > SERVICE_THRESHOLD) ? HIGH_BONUS_RATE : LOW_BONUS_RATE;
            bonuses[i] = salaries[i] * rate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        System.out.println("Total Bonus Payout: INR " + totalBonus);
        System.out.println("Total Old Salary: INR " + totalOldSalary);
        System.out.println("Total New Salary: INR " + totalNewSalary);
        input.close();
    }
}
