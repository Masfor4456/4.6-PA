/**
 * Name: Mason Ford
 * Date: 2026-03-30
 * Assignment: SDC230 Performance Assessment - Account Balance Calculations
 * Description: This program manages an account balance by allowing
 * the user to enter credits and debits. It uses exception handling
 * to prevent invalid input and negative balances.
 */

import java.util.Scanner;
import java.util.InputMismatchException;

// Custom Exception (User-defined)
class NegativeBalanceException extends Exception {
    public NegativeBalanceException(String message) {
        super(message);
    }
}

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double balance = 0.0;

        System.out.println("Mason Ford - Week 4 PA Account Balance Calculations");

        // Get starting balance
        System.out.print("Please enter the starting balance: ");
        balance = scanner.nextDouble();

        while (true) {
            try {
                System.out.print("Please enter a credit or debit amount (0 to quit): ");

                double amount = scanner.nextDouble();

                // Exit condition
                if (amount == 0) {
                    System.out.println("The updated balance is: " + balance);
                    break;
                }

                // Check for negative balance BEFORE applying
                if (balance + amount < 0) {
                    throw new NegativeBalanceException(
                        "Amount entered will cause account to be negative."
                    );
                }

                // Apply transaction
                balance += amount;
                System.out.println("The updated balance is: " + balance);

            } catch (NegativeBalanceException e) {
                System.out.println("java.lang.Exception: " + e.getMessage());

            } catch (InputMismatchException e) {
                System.out.println("java.util.InputMismatchException");
                System.out.println("Please enter a numeric value.");
                scanner.nextLine(); // clear bad input
            }
        }

        scanner.close();
    }
}