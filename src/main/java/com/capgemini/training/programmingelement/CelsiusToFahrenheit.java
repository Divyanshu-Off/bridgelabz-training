package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature from Celsius to Fahrenheit.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class CelsiusToFahrenheit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32.0;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
        input.close();
    }
}
