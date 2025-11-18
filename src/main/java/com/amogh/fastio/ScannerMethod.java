package com.amogh.fastio;

import java.util.Scanner;

/**
 * Scanner-based input method for performance comparison.
 * This is the standard approach taught in introductory Java courses.
 */
public class ScannerMethod {

    /**
     * Reads n integers using Scanner and returns the sum.
     * @param n number of integers to read
     * @return sum of all integers read
     */
    public static long readIntegers(int n) {
        Scanner sc = new Scanner(System.in);
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
        }

        sc.close();
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        long startTime = System.nanoTime();
        long sum = readIntegers(n);
        long endTime = System.nanoTime();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        System.out.println("Sum: " + sum);
        System.out.printf("Time taken: %.3f seconds%n", seconds);
    }
}
