package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Calculates the wind chill temperature from temperature and wind speed.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class WindChillMethod {

    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        WindChillMethod calculator = new WindChillMethod();

        System.out.print("Enter temperature (Fahrenheit) and wind speed (mph): ");
        double temperature = input.nextDouble();
        double windSpeed = input.nextDouble();

        double windChill = calculator.calculateWindChill(temperature, windSpeed);
        System.out.println("Wind Chill Temperature: " + windChill);
        input.close();
    }
}
