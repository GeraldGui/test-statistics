package com.pluralsight;

import java.util.Arrays;

public class Score {
    public static void main(String[] args) {
        double[] score = {1, 21, 3, 40, 5, 63, 7, 86, 9, 10};

        // Divide score by 2
        int mid = score.length / 2;

        // Get middle by getting the divided score - 1
        double midian = score[mid - 1];

        // Average score
        System.out.println("Average score: " + Math.round(Arrays.stream(score).average().getAsDouble()));

        // Highest score
        System.out.println("Highest score: " + Math.round(Arrays.stream(score).max().getAsDouble()));

        // Lowest score
        System.out.println("Lowest score: " + Math.round(Arrays.stream(score).min().getAsDouble()));

        // Midian Score
        System.out.println("Median score: " + Math.round(midian));
    }
}
