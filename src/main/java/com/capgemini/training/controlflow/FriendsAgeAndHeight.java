package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among three friends: Amar, Akbar, and Anthony.
 *
 * @author Divyanshu
 * @since 23-12-2026
 */
public class FriendsAgeAndHeight {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        String youngestFriend;
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            youngestFriend = "Amar";
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            youngestFriend = "Akbar";
        } else {
            youngestFriend = "Anthony";
        }

        String tallestFriend;
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            tallestFriend = "Amar";
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            tallestFriend = "Akbar";
        } else {
            tallestFriend = "Anthony";
        }

        System.out.println("Youngest friend is " + youngestFriend);
        System.out.println("Tallest friend is " + tallestFriend);
        input.close();
    }
}
