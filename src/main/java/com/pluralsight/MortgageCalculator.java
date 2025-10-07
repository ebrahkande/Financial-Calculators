package com.pluralsight;

// import scanner
import java.util.Scanner;
import java.lang.Math;

public class MortgageCalculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Simple menu to select the calculator
        System.out.println("Welcome to the Financial Calculator Suite!");
        System.out.println("Please select a calculator:");
        System.out.println("1. Mortgage Calculator");
        System.out.println("2. Exit");
        System.out.print("Enter your choice (1 or 2): ");

        // Loop to handle the user's menu choice
        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();

            if (choice == 1) {
                calculateMortgage(scanner);
            } else if (choice == 2) {
                System.out.println("Thank you for using the calculator suite. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please run the program again.");
            }
        } else {
            System.out.println("Invalid input.");
        }

        // Close the scanner to release system resources
        scanner.close();
    }

    // Method to handle the entire mortgage calculation process
    public static void calculateMortgage(Scanner scanner) {
        // --- 1. Get Input from the User ---
        System.out.println("\n--- Mortgage Calculator ---");

        // Principal (P): The total amount of the loan
        double principal;
        System.out.print("Enter the Principal Loan Amount (P): $");
        if (scanner.hasNextDouble()) {
            principal = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Principal.");
            return; // Stop the calculation if input is invalid
        }

        // Annual Interest Rate (r): Nominal annual rate (e.g., 7.625)
        double annualInterestRate;
        System.out.print("Enter the Annual Interest Rate (r) in percentage (e.g., 7.625): ");
        if (scanner.hasNextDouble()) {
            annualInterestRate = scanner.nextDouble();
        } else {
            System.out.println("Invalid input for Interest Rate.");
            return;
        }

        // Loan Term in Years (y): How many years the loan lasts
        int loanTermYears;
        System.out.print("Enter the Loan Term in Years (y): ");
        if (scanner.hasNextInt()) {
            loanTermYears = scanner.nextInt();
        } else {
            System.out.println("Invalid input for Loan Term.");
            return;
        }

        // --- 2. Calculate Intermediate Values ---

        // Convert Annual Interest Rate (r) from percentage to decimal form
        // as required by the formula (e.g., 7.625% becomes 0.07625)
        double r_decimal = annualInterestRate / 100.0;

        // Monthly Interest Rate (i): Annual rate divided by 12 (i = r / 12)
        double monthlyInterestRate_i = r_decimal / 12.0;

        // Number of Monthly Payments (n): 12 payments/year * number of years (n = 12 * y)
        int numberOfPayments_n = 12 * loanTermYears;

        // --- 3. Calculate Monthly Payment (M) ---

        // The formula for Monthly Payment (M) is:
        // M = P * [ i * (1 + i)^n ] / [ (1 + i)^n - 1 ]

        // Calculate the common term (1 + i)^n once to save time and improve readability
        // Math.pow(base, exponent) is used for exponentiation
        double powerTerm = Math.pow(1 + monthlyInterestRate_i, numberOfPayments_n);

        // Numerator of the fraction: i * (1 + i)^n
        double numerator = monthlyInterestRate_i * powerTerm;

        // Denominator of the fraction: (1 + i)^n - 1
        double denominator = powerTerm - 1;

        // Calculate the fraction (numerator / denominator)
        double fraction = numerator / denominator;

        // Final Monthly Payment (M): Principal * fraction
        double monthlyPayment_M = principal * fraction;

        // Round the Monthly Payment to two decimal places for currency format
        monthlyPayment_M = Math.round(monthlyPayment_M * 100.0) / 100.0;

        // --- 4. Calculate Total Interest Paid ---

        // Total Payment = Monthly Payment (M) * Number of Monthly Payments (n)
        double totalPayment = monthlyPayment_M * numberOfPayments_n;

        // Total Interest = Total Payment - Principal (P)
        // Total Interest = (M * n) - P
        double totalInterest = totalPayment - principal;

        // Round the Total Interest to two decimal places
        totalInterest = Math.round(totalInterest * 100.0) / 100.0;

        // --- 5. Display Results ---
        System.out.println("\n--- Calculation Results ---");
        System.out.printf("Expected Monthly Payment (M): $%,.2f\n", monthlyPayment_M);
        System.out.printf("Total Interest Paid Over Loan Life: $%,.2f\n", totalInterest);
        System.out.println("---------------------------");
    }
}
