package com.capgemini.training.methods;

/**
 * Generates random heights (150-250 cm) for 11 football players and computes sum, mean, shortest, and tallest.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class FootballTeamHeightStats {

    private static final int TEAM_SIZE = 11;
    private static final int MIN_HEIGHT = 150;
    private static final int MAX_HEIGHT = 250;

    public static int findSum(int[] heights) {
        int sum = 0;
        for (int height : heights) {
            sum += height;
        }
        return sum;
    }

    public static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int height : heights) {
            shortest = Math.min(shortest, height);
        }
        return shortest;
    }

    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int height : heights) {
            tallest = Math.max(tallest, height);
        }
        return tallest;
    }

    public static void main(String[] args) {
        int[] heights = new int[TEAM_SIZE];
        System.out.print("Player heights (cm): ");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT + 1)) + MIN_HEIGHT;
            System.out.print(heights[i] + " ");
        }
        System.out.println();

        System.out.println("Sum of heights: " + findSum(heights) + " cm");
        System.out.println("Mean height: " + findMean(heights) + " cm");
        System.out.println("Shortest height: " + findShortest(heights) + " cm");
        System.out.println("Tallest height: " + findTallest(heights) + " cm");
    }
}
