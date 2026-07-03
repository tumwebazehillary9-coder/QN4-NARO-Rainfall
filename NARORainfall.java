
package vu.narorainfall;

import java.util.Random;

/**
 * QN4 - NARO Rainfall Monitoring System
 * National Agricultural Research Organization
 * Namulonge Maize Demonstration Farm
 * Victoria University - OOP Exam June 2026
 * 
 * All parts (a, b, c, d) combined in a single class.
 */
public class NARORainfall {

    // ==================== PART A: For Loop vs While Loop ====================

    /**
     * Demonstrates FOR loop for 30-day rainfall recording.
     * Best when the number of iterations is KNOWN in advance.
     */
    public static void demonstrateForLoop() {
        System.out.println("--- FOR LOOP (30 days, known count) ---");
        double[] rainfallFor = new double[30];
        Random rand = new Random();

        for (int day = 0; day < 30; day++) {
            rainfallFor[day] = rand.nextInt(61); // 0-60 mm
            System.out.printf("Day %2d: %5.1f mm%n", (day + 1), rainfallFor[day]);
        }
        System.out.println();
    }

    /**
     * Demonstrates WHILE loop for 30-day rainfall recording.
     * Useful when termination condition is dynamic/unknown.
     */
    public static void demonstrateWhileLoop() {
        System.out.println("--- WHILE LOOP (30 days, counter-controlled) ---");
        double[] rainfallWhile = new double[30];
        Random rand = new Random();
        int day = 0;

        while (day < 30) {
            rainfallWhile[day] = rand.nextInt(61);
            System.out.printf("Day %2d: %5.1f mm%n", (day + 1), rainfallWhile[day]);
            day++;
        }
        System.out.println();
    }

    // ==================== PART B: Array Types Discussion ====================

    /*
     * SINGLE-DIMENSIONAL ARRAY:
     * double[] rainfall = new double[30];
     * - One value per index (one day = one rainfall reading)
     * - Simple, efficient, easy to iterate with single loop
     * - Best for: storing only rainfall data across 30 days
     * - Memory: 30 * 8 bytes = 240 bytes
     * 
     * MULTI-DIMENSIONAL ARRAY:
     * double[][] sensorData = new double[30][2];
     * - [day][0] = rainfall, [day][1] = soil moisture
     * - Stores multiple related measurements per day
     * - Requires nested loops for iteration
     * - Best for: storing rainfall + soil moisture + other sensors together
     * - More memory but better data organization
     * - Memory: 30 * 2 * 8 bytes = 480 bytes
     */

    // ==================== PART C: Diagonal Output Code ====================

    /**
     * Reproduces the exact output from Figure 6.
     * Condition i == j prints only main diagonal elements.
     * Output: 1 5 9
     */
    public static void demonstrateDiagonalOutput() {
        System.out.println("--- PART C: Diagonal Elements ---");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        System.out.print("Diagonal elements (i == j): ");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i == j) {
                    System.out.print(matrix[i][j] + " ");
                }
            }
        }
        System.out.println("\n(Explanation: matrix[0][0]=1, matrix[1][1]=5, matrix[2][2]=9)\n");
    }

    // ==================== PART D: Complete Rainfall Program ====================

    /**
     * Complete program that:
     * (i) Generates 30 random daily rainfall readings between 0 and 60 mm
     * (ii) Computes and displays total and average monthly rainfall
     * (iii) Counts and reports number of "wet days" (rainfall > 30 mm)
     * (iv) Uses if-else-if to classify month as Dry, Normal, or Flood-risk
     */
    public static void runRainfallAnalysis() {
        System.out.println("========================================");
        System.out.println("   PART D: NARO RAINFALL ANALYSIS");
        System.out.println("========================================\n");

        // (i) Generate 30 random daily rainfall readings
        final int DAYS_IN_MONTH = 30;
        double[] dailyRainfall = new double[DAYS_IN_MONTH];
        Random random = new Random();

        System.out.println("--- Daily Rainfall Readings (0-60 mm) ---");
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            dailyRainfall[day] = random.nextInt(61); // 0 to 60 inclusive
            System.out.printf("Day %2d: %5.1f mm%n", (day + 1), dailyRainfall[day]);
        }
        System.out.println();

        // (ii) Compute total and average monthly rainfall
        double totalRainfall = 0.0;
        for (double rainfall : dailyRainfall) {
            totalRainfall += rainfall;
        }
        double averageRainfall = totalRainfall / DAYS_IN_MONTH;

        System.out.println("--- Monthly Statistics ---");
        System.out.printf("Total Monthly Rainfall: %.2f mm%n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm%n", averageRainfall);
        System.out.println();

        // (iii) Count wet days (rainfall > 30 mm)
        int wetDays = 0;
        System.out.println("--- Wet Days (> 30 mm) ---");
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            if (dailyRainfall[day] > 30) {
                wetDays++;
                System.out.printf("Day %2d: %.1f mm (WET DAY)%n", (day + 1), dailyRainfall[day]);
            }
        }
        System.out.println("Total Wet Days: " + wetDays);
        System.out.println();

        // (iv) Classify month using if-else-if structure
        System.out.println("--- Month Classification ---");
        String classification;

        if (totalRainfall <= 300) {
            classification = "Dry";
            System.out.println("Classification: DRY (Total <= 300 mm)");
            System.out.println("Warning: Potential drought conditions. Advise farmers to irrigate.");
        } else if (totalRainfall < 600) {
            classification = "Normal";
            System.out.println("Classification: NORMAL (300-600 mm)");
            System.out.println("Status: Favorable growing conditions for maize.");
        } else {
            classification = "Flood-risk";
            System.out.println("Classification: FLOOD-RISK (Total >= 600 mm)");
            System.out.println("Alert: Excessive rainfall. Risk of waterlogging and crop damage.");
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("   SUMMARY REPORT");
        System.out.println("========================================");
        System.out.printf("Total Rainfall:     %.2f mm%n", totalRainfall);
        System.out.printf("Average Daily:      %.2f mm%n", averageRainfall);
        System.out.println("Wet Days (>30mm):   " + wetDays);
        System.out.println("Classification:     " + classification);
        System.out.println("========================================");
    }

    // ==================== MAIN METHOD ====================

    public static void main(String[] args) {
        System.out.println("===================================================");
        System.out.println("   NARO RAINFALL MONITORING SYSTEM");
        System.out.println("   National Agricultural Research Organization");
        System.out.println("   Namulonge Maize Demonstration Farm");
        System.out.println("===================================================\n");

        // Part A: Demonstrate both loop types
        System.out.println("========================================");
        System.out.println("       PART A: LOOP COMPARISON");
        System.out.println("========================================\n");
        demonstrateForLoop();
        demonstrateWhileLoop();

        // Part B: Array discussion is in comments above

        // Part C: Diagonal output demonstration
        demonstrateDiagonalOutput();

        // Part D: Complete rainfall analysis program
        runRainfallAnalysis();

        System.out.println("\n===================================================");
        System.out.println("              PROGRAM COMPLETE");
        System.out.println("===================================================");
    }
}