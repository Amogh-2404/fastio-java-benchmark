package com.amogh.fastio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Optimized input reader for competitive programming.
 * Combines BufferedReader with StringTokenizer for maximum performance.
 */
public class FastReader {
    private BufferedReader br;
    private StringTokenizer st;

    public FastReader() {
        br = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Reads the next token from input.
     * @return next string token
     */
    public String next() {
        while (st == null || !st.hasMoreElements()) {
            try {
                st = new StringTokenizer(br.readLine());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return st.nextToken();
    }

    /**
     * Reads the next integer from input.
     * @return next integer
     */
    public int nextInt() {
        return Integer.parseInt(next());
    }

    /**
     * Reads the next long from input.
     * @return next long
     */
    public long nextLong() {
        return Long.parseLong(next());
    }

    /**
     * Reads the next double from input.
     * @return next double
     */
    public double nextDouble() {
        return Double.parseDouble(next());
    }

    /**
     * Reads an entire line from input.
     * @return next line as string
     */
    public String nextLine() {
        String str = "";
        try {
            str = br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return str;
    }
}
