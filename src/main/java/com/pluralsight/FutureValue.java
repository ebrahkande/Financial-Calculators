package com.pluralsight;

// import scanner
import java.util.Scanner;
import java.lang.Math;

public class FutureValue {
    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        // Simple menu to select the calculator
        System.out.println("Welcome to the Financial Calculator Suite!");

        while (choice != 3) {
            System.out.println("\nPlease select a calculator:");
            System.out.println("1. Mortgage Calculator (Not implemented here, but can be added)");
            System.out.println("2. Future Value of Deposit Calculator");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1, 2, or 3): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                if (choice == 2) {
                    // Call the method to calculate the Future Value
                    calculateFutureValue(scanner);
                } else if (choice == 3) {
                    System.out.println("Thank you for using the calculator suite. Goodbye!");
                } else if (choice == 1) {
                    System.out.println("This calculator is not yet implemented in this run. Please select option 2.");
                } else {
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Consume the invalid input to prevent an infinite loop
            }
        }

        // Close the scanner to release system resources
        scanner.close();
    }

    // --- Future Value of Deposit Calculator Method ---
    public static void calculateFutureValue(Scanner scanner) {
        // --- 1. Get Input from the User ---
        System.out.println("\n--- Future Value of Deposit Calculator (Daily Compounding) ---");

        // Principal (P): The initial deposit amount
        double principal;
        System.out.print("Enter the Initial Deposit Amount (P): $");
        if (scanner.hasNextDouble()) {
            principal = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Principal.");
            scanner.next(); // Clear invalid input
            return;
        }

        // Annual Interest Rate (r): Nominal annual rate in percentage (e.g., 1.75)
        double annualInterestRate_percent;
        System.out.print("Enter the Annual Interest Rate (r) in percentage (e.g., 1.75): ");
        if (scanner.hasNextDouble()) {
            annualInterestRate_percent = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Interest Rate.");
            scanner.next();
            return;
        }

        // Number of Years (t): The duration the deposit will earn interest
        int years_t;
        System.out.print("Enter the Number of Years (t): ");
        if (scanner.hasNextInt()) {
            years_t = scanner.nextInt();
        } else {
            System.out.println("Invalid input for Number of Years.");
            scanner.next();
            return;
        }

        // --- 2. Define Constants and Calculate Intermediate Values ---

        // Days Per Year (d): The number of times compounding occurs per year.
        // The problem specifies daily compounding (d = 365).
        final int DAYS_PER_YEAR = 365;

        // Convert Annual Interest Rate (r) from percentage to decimal form
        // (e.g., 1.75% becomes 0.0175)
        double r_decimal = annualInterestRate_percent / 100.0;

        // Total Number of Days: This is the exponent in the formula (365 * t)
        int totalNumberOfDays = DAYS_PER_YEAR * years_t;

        // --- 3. Calculate Future Value (FV) ---

        // The daily compounding formula is:
        // FV = P * (1 + (r / 365))^(365 * t)

        // Calculate the base of the exponent: (1 + (r / 365))
        double base = 1.0 + (r_decimal / DAYS_PER_YEAR);

        // Calculate the entire exponent term: (base)^(365 * t)
        // Math.pow(base, exponent) is used for exponentiation
        double powerTerm = Math.pow(base, totalNumberOfDays);

        // Final Future Value (FV): Principal * powerTerm
        double futureValue_FV = principal * powerTerm;

        // Round the Future Value to two decimal places for currency format
        futureValue_FV = Math.round(futureValue_FV * 100.0) / 100.0;

        // --- 4. Calculate Total Interest Earned ---

        // Total Interest Earned = Future Value (FV) - Principal (P)
        double totalInterestEarned = futureValue_FV - principal;

        // Round the Total Interest Earned to two decimal places
        totalInterestEarned = Math.round(totalInterestEarned * 100.0) / 100.0;

        // --- 5. Display Results ---
        System.out.println("\n--- Calculation Results ---");
        System.out.printf("Initial Deposit (P): $%,.2f\n", principal);
        System.out.printf("Future Value (FV) at maturity: $%,.2f\n", futureValue_FV);
        System.out.printf("Total Interest Earned: $%,.2f\n", totalInterestEarned);
        System.out.println("---------------------------");
    }
}
