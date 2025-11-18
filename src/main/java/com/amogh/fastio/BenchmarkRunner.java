package com.amogh.fastio;

import java.io.*;
import java.util.Scanner;

/**
 * Benchmark runner that compares performance of Scanner, BufferedReader, and FastReader.
 * Reads integers from a file and measures execution time and memory usage.
 */
public class BenchmarkRunner {

    private static final String TEST_FILE = "test_input.txt";
    private static final Runtime runtime = Runtime.getRuntime();

    public static void main(String[] args) throws IOException {
        System.out.println("=".repeat(70));
        System.out.println("             Java FastIO Benchmark Comparison");
        System.out.println("=".repeat(70));
        System.out.println();

        // Count integers in test file
        int n = countIntegers(TEST_FILE);
        System.out.println("Test parameters:");
        System.out.println("  Input file: " + TEST_FILE);
        System.out.println("  Number of integers: " + String.format("%,d", n));
        System.out.println();
        System.out.println("-".repeat(70));

        // Run benchmarks
        runScannerBenchmark(TEST_FILE);
        System.out.println("-".repeat(70));

        runBufferedReaderBenchmark(TEST_FILE);
        System.out.println("-".repeat(70));

        runFastReaderBenchmark(TEST_FILE);
        System.out.println("=".repeat(70));
    }

    /**
     * Counts the number of integers in a file.
     */
    private static int countIntegers(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        int count = 0;
        String line;
        while ((line = br.readLine()) != null) {
            String[] tokens = line.trim().split("\\s+");
            count += tokens.length;
        }
        br.close();
        return count;
    }

    /**
     * Benchmark Scanner method.
     */
    private static void runScannerBenchmark(String filename) throws IOException {
        System.out.println("Method 1: Scanner");
        System.gc(); // Suggest garbage collection before benchmark

        long memBefore = runtime.totalMemory() - runtime.freeMemory();
        long startTime = System.nanoTime();

        Scanner sc = new Scanner(new File(filename));
        long sum = 0;
        while (sc.hasNextInt()) {
            sum += sc.nextInt();
        }
        sc.close();

        long endTime = System.nanoTime();
        long memAfter = runtime.totalMemory() - runtime.freeMemory();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        double memoryMB = (memAfter - memBefore) / (1024.0 * 1024.0);

        System.out.printf("  Execution time: %.3f seconds%n", seconds);
        System.out.printf("  Memory used: %.2f MB%n", Math.max(0, memoryMB));
        System.out.printf("  Sum (verification): %d%n", sum);
    }

    /**
     * Benchmark BufferedReader method.
     */
    private static void runBufferedReaderBenchmark(String filename) throws IOException {
        System.out.println("Method 2: BufferedReader");
        System.gc(); // Suggest garbage collection before benchmark

        long memBefore = runtime.totalMemory() - runtime.freeMemory();
        long startTime = System.nanoTime();

        BufferedReader br = new BufferedReader(new FileReader(filename));
        long sum = 0;
        String line;
        while ((line = br.readLine()) != null) {
            String[] tokens = line.trim().split("\\s+");
            for (String token : tokens) {
                sum += Integer.parseInt(token);
            }
        }
        br.close();

        long endTime = System.nanoTime();
        long memAfter = runtime.totalMemory() - runtime.freeMemory();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        double memoryMB = (memAfter - memBefore) / (1024.0 * 1024.0);

        System.out.printf("  Execution time: %.3f seconds%n", seconds);
        System.out.printf("  Memory used: %.2f MB%n", Math.max(0, memoryMB));
        System.out.printf("  Sum (verification): %d%n", sum);
    }

    /**
     * Benchmark FastReader method.
     */
    private static void runFastReaderBenchmark(String filename) throws IOException {
        System.out.println("Method 3: FastReader");
        System.gc(); // Suggest garbage collection before benchmark

        // Redirect System.in to read from file
        FileInputStream fis = new FileInputStream(filename);
        System.setIn(fis);

        long memBefore = runtime.totalMemory() - runtime.freeMemory();
        long startTime = System.nanoTime();

        FastReader fr = new FastReader();
        long sum = 0;
        try {
            while (true) {
                sum += fr.nextInt();
            }
        } catch (Exception e) {
            // End of file reached
        }

        long endTime = System.nanoTime();
        long memAfter = runtime.totalMemory() - runtime.freeMemory();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        double memoryMB = (memAfter - memBefore) / (1024.0 * 1024.0);

        System.out.printf("  Execution time: %.3f seconds%n", seconds);
        System.out.printf("  Memory used: %.2f MB%n", Math.max(0, memoryMB));
        System.out.printf("  Sum (verification): %d%n", sum);

        fis.close();
    }
}
