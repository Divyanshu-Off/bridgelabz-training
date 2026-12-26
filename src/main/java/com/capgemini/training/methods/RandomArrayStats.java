package com.capgemini.training.methods;

/**
 * Generates an array of 4-digit random numbers and computes their average, minimum, and maximum.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class RandomArrayStats {

    public int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }
        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0];
        int max = numbers[0];
        int sum = 0;

        for (int value : numbers) {
            sum += value;
            min = Math.min(min, value);
            max = Math.max(max, value);
        }

        double average = (double) sum / numbers.length;
        return new double[]{average, min, max};
    }

    public static void main(String[] args) {
        RandomArrayStats stats = new RandomArrayStats();
        int[] randomNumbers = stats.generate4DigitRandomArray(5);

        System.out.print("Generated numbers: ");
        for (int num : randomNumbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        double[] results = stats.findAverageMinMax(randomNumbers);
        System.out.println("Average: " + results[0] + ", Min: " + results[1] + ", Max: " + results[2]);
    }
}
