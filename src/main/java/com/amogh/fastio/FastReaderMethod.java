package com.amogh.fastio;

/**
 * FastReader-based input method for performance comparison.
 * Optimized combination of BufferedReader and StringTokenizer.
 */
public class FastReaderMethod {

    /**
     * Reads n integers using FastReader and returns the sum.
     * @param n number of integers to read
     * @return sum of all integers read
     */
    public static long readIntegers(int n) {
        FastReader fr = new FastReader();
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += fr.nextInt();
        }

        return sum;
    }

    public static void main(String[] args) {
        FastReader fr = new FastReader();
        int n = fr.nextInt();

        long startTime = System.nanoTime();
        long sum = readIntegers(n);
        long endTime = System.nanoTime();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        System.out.println("Sum: " + sum);
        System.out.printf("Time taken: %.3f seconds%n", seconds);
    }
}
