package com.amogh.fastio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * BufferedReader-based input method for performance comparison.
 * Faster than Scanner due to buffering but requires manual parsing.
 */
public class BufferedReaderMethod {

    /**
     * Reads n integers using BufferedReader and returns the sum.
     * @param n number of integers to read
     * @return sum of all integers read
     * @throws IOException if reading fails
     */
    public static long readIntegers(int n) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += Integer.parseInt(br.readLine());
        }

        br.close();
        return sum;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        br.close();

        long startTime = System.nanoTime();
        long sum = readIntegers(n);
        long endTime = System.nanoTime();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        System.out.println("Sum: " + sum);
        System.out.printf("Time taken: %.3f seconds%n", seconds);
    }
}
