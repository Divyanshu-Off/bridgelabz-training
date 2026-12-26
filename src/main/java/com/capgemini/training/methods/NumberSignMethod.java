package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Checks whether an integer is positive (1), negative (-1), or zero (0).
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class NumberSignMethod {

    public static int checkNumberSign(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int sign = checkNumberSign(number);
        System.out.println("Result: " + sign);
        input.close();
    }
}
