package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes total travel distance and travel time using user-provided route details.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class TravelComputationInput {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (miles): ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (miles): ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken from " + fromCity + " to " + viaCity + " (minutes): ");
        int timeFromToVia = input.nextInt();

        System.out.print("Enter time taken from " + viaCity + " to " + toCity + " (minutes): ");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println(
                "The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity
                        + " via " + viaCity + " is " + totalDistance
                        + " miles and the Total Time taken is " + totalTime + " minutes"
        );
        input.close();
    }
}
