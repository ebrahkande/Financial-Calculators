package com.pluralsight;

// import scanner
import java.util.Scanner;
import java.lang.Math;

public class PresentValue {
    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        // Simple menu to select the calculator
        System.out.println("Welcome to the Financial Calculator Suite!");

        while (choice != 4) {
            System.out.println("\nPlease select a calculator:");
            System.out.println("1. Mortgage Calculator");
            System.out.println("2. Future Value of Deposit Calculator");
            System.out.println("3. Present Value of Annuity Calculator (PVA)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1, 2, 3, or 4): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                if (choice == 3) {
                    // Call the method to calculate the Present Value of Annuity
                    calculatePresentValueAnnuity(scanner);
                } else if (choice == 4) {
                    System.out.println("Thank you for using the calculator suite. Goodbye!");
                } else {
                    // Placeholder messages for other calculators (assuming they are implemented elsewhere)
                    System.out.println("Calculator " + choice + " selected. (Run the full program with all three methods for complete functionality).");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Consume the invalid input to prevent an infinite loop
            }
        }

        // Close the scanner to release system resources
        scanner.close();
    }

    // --- Present Value of an Ordinary Annuity Calculator Method ---
    public static void calculatePresentValueAnnuity(Scanner scanner) {
        // --- 1. Get Input from the User ---
        System.out.println("\n--- Present Value of Ordinary Annuity Calculator ---");

        // Monthly Payout (PMT): The amount received each month
        double monthlyPayout_PMT;
        System.out.print("Enter the desired Monthly Payout (PMT): $");
        if (scanner.hasNextDouble()) {
            monthlyPayout_PMT = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Monthly Payout.");
            scanner.next(); // Clear invalid input
            return;
        }

        // Expected Annual Interest Rate (r): In percentage (e.g., 2.5)
        double annualInterestRate_percent;
        System.out.print("Enter the Expected Annual Interest Rate (r) in percentage (e.g., 2.5): ");
        if (scanner.hasNextDouble()) {
            annualInterestRate_percent = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Interest Rate.");
            scanner.next();
            return;
        }

        // Years to Pay Out (t): The duration of the annuity payments
        int yearsToPayout_t;
        System.out.print("Enter the Number of Years to Pay Out (t): ");
        if (scanner.hasNextInt()) {
            yearsToPayout_t = scanner.nextInt();
        } else {
            System.out.println("Invalid input for Number of Years.");
            scanner.next();
            return;
        }

        // --- 2. Calculate Intermediate Values ---

        // Convert Annual Interest Rate (r) from percentage to decimal form
        double r_decimal = annualInterestRate_percent / 100.0;

        // Monthly Interest Rate (i): Annual rate divided by 12 (i = r / 12)
        // Since payments and compounding are monthly, this is the rate per period.
        double monthlyInterestRate_i = r_decimal / 12.0;

        // Total Number of Periods (n): Total number of monthly payments (n = 12 * t)
        int totalPeriods_n = 12 * yearsToPayout_t;

        // --- 3. Calculate Present Value of Annuity (PVA) ---

        // The formula for Present Value of an Ordinary Annuity is:
        // PVA = PMT * [ (1 - (1 + i)^(-n)) / i ]

        // Calculate the core compound term: (1 + i)^(-n)
        // Math.pow(base, exponent) handles the negative exponent
        double compoundTerm = Math.pow(1 + monthlyInterestRate_i, -totalPeriods_n);

        // Calculate the numerator of the fraction: 1 - (1 + i)^(-n)
        double numerator = 1.0 - compoundTerm;

        // Calculate the fraction (the Discount Factor): numerator / i
        double discountFactor = numerator / monthlyInterestRate_i;

        // Final Present Value (PVA): PMT * discountFactor
        double presentValue_PVA = monthlyPayout_PMT * discountFactor;

        // Round the Present Value to two decimal places for currency format
        presentValue_PVA = Math.round(presentValue_PVA * 100.0) / 100.0;

        // --- 4. Display Results ---
        System.out.println("\n--- Calculation Results ---");
        System.out.printf("Required Monthly Payout (PMT): $%,.2f\n", monthlyPayout_PMT);
        System.out.printf("Expected Interest Rate: %.2f%%\n", annualInterestRate_percent);
        System.out.printf("Investment Period: %d years\n", yearsToPayout_t);
        System.out.printf("Present Value (PVA) needed today: $%,.2f\n", presentValue_PVA);
        System.out.println("---------------------------");

        // Example Check (Optional): $566,141.46 for $3,000/mo at 2.5% for 20 years
        // The output should be close to the example value to confirm the calculation.
    }
}
