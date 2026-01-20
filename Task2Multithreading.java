package javaapplication23;

/**
 * Task 2: Concurrency with Multithreading Mechanisms
 * Demonstrates multiple threads performing different tasks (Calculation + Logging)
 * Shows use of start(), sleep(), stop(), join()
 */
public class Task2Multithreading {

    // -------------------- CALCULATION THREAD --------------------
    static class CalculationThread extends Thread {
        private volatile boolean running = true; // safe stop flag

        @Override
        public void run() {
            System.out.println("CalculationThread started.");
            try {
                for (int i = 1; i <= 5 && running; i++) {
                    System.out.println("Calculating square of " + i + ": " + (i * i));
                    Thread.sleep(1000); // simulate work
                }
            } catch (InterruptedException e) {
                System.out.println("CalculationThread interrupted.");
            }
            System.out.println("CalculationThread stopped.");
        }

        public void stopThread() {
            running = false; // safe stop
        }
    }

    // -------------------- LOGGING THREAD --------------------
    static class LoggingThread extends Thread {
        @Override
        public void run() {
            System.out.println("LoggingThread started.");
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Logging data... entry " + i);
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                System.out.println("LoggingThread interrupted.");
            }
            System.out.println("LoggingThread finished.");
        }
    }

    // -------------------- MAIN METHOD --------------------
    public static void main(String[] args) {
        try {
            CalculationThread t1 = new CalculationThread();
            LoggingThread t2 = new LoggingThread();

            // Start calculation thread
            t1.start();

            // Wait until calculation completes before starting logging
            t1.join();

            // Start logging thread
            t2.start();

            // Optional: stop calculation thread if still running
            t1.stopThread();

            // Wait until logging completes
            t2.join();

            System.out.println("All threads have finished execution.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
