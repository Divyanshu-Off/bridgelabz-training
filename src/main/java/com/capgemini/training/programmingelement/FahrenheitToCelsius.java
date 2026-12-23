package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature from Fahrenheit to Celsius.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FahrenheitToCelsius {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32.0) * 5.0 / 9.0;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
        input.close();
    }
}
