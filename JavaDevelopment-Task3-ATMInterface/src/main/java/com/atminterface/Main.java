package com.atminterface;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize the Bank with sample accounts
        Bank bank = new Bank();
        bank.addAccount(new Account("ACC1001", "user001", "Poorna Kumar", 1234, 10000.0));
        bank.addAccount(new Account("ACC1002", "user002", "Rahul Kumar", 2345, 15000.0));
        bank.addAccount(new Account("ACC1003", "user003", "Ananya Rao", 3456, 20000.0));

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("             ATM INTERFACE");
        System.out.println("========================================");

        int maxAttempts = 3;
        int attempt = 1;
        Account authenticatedAccount = null;

        while (attempt <= maxAttempts) {
            System.out.printf("\nAttempt %d of %d\n", attempt, maxAttempts);
            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine().trim();
            
            System.out.print("Enter PIN: ");
            String pinStr = scanner.nextLine().trim();
            
            int pin = -1;
            try {
                pin = Integer.parseInt(pinStr);
            } catch (NumberFormatException e) {
                // Pin remains -1, causing authentication to fail safely without exception
            }

            authenticatedAccount = bank.authenticate(userId, pin);
            if (authenticatedAccount != null) {
                System.out.println("\nLogin successful!");
                break;
            } else {
                System.out.println("\nInvalid User ID or PIN.");
                System.out.printf("Attempts remaining: %d\n", maxAttempts - attempt);
                attempt++;
            }
        }

        if (authenticatedAccount != null) {
            ATM atm = new ATM(bank, scanner);
            atm.startSession(authenticatedAccount);
        } else {
            System.out.println("\nMaximum login attempts exceeded.\n");
            System.out.println("Access Denied.\n");
            System.out.println("Thank you for using the ATM.");
        }
        
        scanner.close();
    }
}
