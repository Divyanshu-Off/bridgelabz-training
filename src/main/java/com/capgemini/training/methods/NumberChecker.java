package com.capgemini.training.methods;

import java.util.Scanner;

/**
 * Utility class providing static methods for digit-based, special-number, and factor-based checks.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class NumberChecker {

    public static int countDigits(int number) {
        int temp = Math.abs(number);
        if (temp == 0) {
            return 1;
        }
        int count = 0;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        int power = digits.length;
        int sum = 0;
        for (int digit : digits) {
            sum += (int) Math.pow(digit, power);
        }
        return sum == number;
    }

    public static int[] findLargestTwo(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }
        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestTwo(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit != smallest) {
                secondSmallest = digit;
            }
        }
        return new int[]{smallest, secondSmallest};
    }

    public static int sumDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    public static double sumOfSquaresOfDigits(int[] digits) {
        double sum = 0.0;
        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        int sum = sumDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    public static int[][] getDigitFrequencies(int[] digits) {
        int[] freq = new int[10];
        for (int digit : digits) {
            freq[digit]++;
        }
        int[][] result = new int[10][2];
        for (int d = 0; d < 10; d++) {
            result[d][0] = d;
            result[d][1] = freq[d];
        }
        return result;
    }

    public static int[] reverseArray(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    public static boolean areArraysEqual(int[] first, int[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(int[] digits) {
        return areArraysEqual(digits, reverseArray(digits));
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNeonNumber(int number) {
        int square = number * number;
        return sumDigits(getDigits(square)) == number;
    }

    public static boolean isSpyNumber(int number) {
        int[] digits = getDigits(number);
        int sum = 0;
        int product = 1;
        for (int digit : digits) {
            sum += digit;
            product *= digit;
        }
        return sum == product;
    }

    public static boolean isAutomorphicNumber(int number) {
        long square = (long) number * number;
        return String.valueOf(square).endsWith(String.valueOf(number));
    }

    public static boolean isBuzzNumber(int number) {
        return number % 7 == 0 || Math.abs(number) % 10 == 7;
    }

    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    public static int findGreatestFactor(int[] factors) {
        int max = Integer.MIN_VALUE;
        for (int factor : factors) {
            if (factor > max) {
                max = factor;
            }
        }
        return max;
    }

    public static int sumFactors(int[] factors) {
        int sum = 0;
        for (int factor : factors) {
            sum += factor;
        }
        return sum;
    }

    public static long productFactors(int[] factors) {
        long product = 1;
        for (int factor : factors) {
            product *= factor;
        }
        return product;
    }

    public static double productCubeOfFactors(int[] factors) {
        double product = 1.0;
        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }
        return product;
    }

    private static int sumProperDivisors(int number, int[] factors) {
        int sum = 0;
        for (int factor : factors) {
            if (factor < number) {
                sum += factor;
            }
        }
        return sum;
    }

    public static boolean isPerfectNumber(int number, int[] factors) {
        return number > 0 && sumProperDivisors(number, factors) == number;
    }

    public static boolean isAbundantNumber(int number, int[] factors) {
        return number > 0 && sumProperDivisors(number, factors) > number;
    }

    public static boolean isDeficientNumber(int number, int[] factors) {
        return number > 0 && sumProperDivisors(number, factors) < number;
    }

    public static boolean isStrongNumber(int number) {
        int[] digits = getDigits(number);
        int sum = 0;
        for (int digit : digits) {
            int fact = 1;
            for (int i = 2; i <= digit; i++) {
                fact *= i;
            }
            sum += fact;
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int[] digits = getDigits(number);
        int[] factors = findFactors(number);

        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Duck number: " + isDuckNumber(digits));
        System.out.println("Armstrong number: " + isArmstrongNumber(number, digits));
        System.out.println("Harshad number: " + isHarshadNumber(number, digits));
        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Prime: " + isPrime(number));
        System.out.println("Neon: " + isNeonNumber(number));
        System.out.println("Spy: " + isSpyNumber(number));
        System.out.println("Automorphic: " + isAutomorphicNumber(number));
        System.out.println("Buzz: " + isBuzzNumber(number));
        System.out.println("Perfect: " + isPerfectNumber(number, factors));
        System.out.println("Abundant: " + isAbundantNumber(number, factors));
        System.out.println("Deficient: " + isDeficientNumber(number, factors));
        System.out.println("Strong: " + isStrongNumber(number));
        input.close();
    }
}
