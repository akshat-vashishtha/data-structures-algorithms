package com.example.dsa;

/**
 * Application entry point.
 */
public final class Main {
    static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 100; n++) {
            long startTime = System.nanoTime();

            long result = fibonacci(n);

            long endTime = System.nanoTime();

            System.out.printf(
                    "f(%d) = %d, time = %d ns%n",
                    n,
                    result,
                    endTime - startTime
            );
        }
    }
}
