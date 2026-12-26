package com.capgemini.training.methods;

/**
 * Generates random 5-digit salaries and years of service for 10 Zara employees,
 * computes bonuses and new salaries, and displays totals in tabular format.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class ZaraEmployeeBonusMethods {

    private static final int EMPLOYEE_COUNT = 10;
    private static final double HIGH_BONUS_RATE = 0.05;
    private static final double LOW_BONUS_RATE = 0.02;

    public static double[][] generateEmployeeData() {
        double[][] data = new double[EMPLOYEE_COUNT][2];
        for (int i = 0; i < data.length; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }

    public static double[][] calculateBonusAndNewSalary(double[][] employeeData) {
        double[][] updated = new double[employeeData.length][2];
        for (int i = 0; i < employeeData.length; i++) {
            double salary = employeeData[i][0];
            double years = employeeData[i][1];
            double rate = (years > 5) ? HIGH_BONUS_RATE : LOW_BONUS_RATE;
            double bonus = salary * rate;
            updated[i][0] = salary + bonus;
            updated[i][1] = bonus;
        }
        return updated;
    }

    public static void displaySummary(double[][] employeeData, double[][] updatedData) {
        double totalOld = 0.0;
        double totalNew = 0.0;
        double totalBonus = 0.0;

        System.out.println("Emp#\tOld Salary\tYears\tBonus\t\tNew Salary");
        for (int i = 0; i < employeeData.length; i++) {
            totalOld += employeeData[i][0];
            totalNew += updatedData[i][0];
            totalBonus += updatedData[i][1];
            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t\t%.2f%n",
                    (i + 1), employeeData[i][0], employeeData[i][1], updatedData[i][1], updatedData[i][0]);
        }
        System.out.printf("Total Old Salary: %.2f | Total Bonus: %.2f | Total New Salary: %.2f%n",
                totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        double[][] employeeData = generateEmployeeData();
        double[][] updatedData = calculateBonusAndNewSalary(employeeData);
        displaySummary(employeeData, updatedData);
    }
}
