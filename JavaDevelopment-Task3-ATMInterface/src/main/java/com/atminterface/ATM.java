package com.atminterface;

import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Account currentAccount;
    private Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    public void startSession(Account account) {
        this.currentAccount = account;
        
        System.out.println("\n========================================");
        System.out.println("          WELCOME TO THE ATM");
        System.out.println("========================================");
        System.out.printf("\nWelcome, %s\n", currentAccount.getAccountHolderName());
        System.out.printf("Current Balance: ₹%.2f\n", currentAccount.getBalance());

        boolean running = true;
        while (running) {
            System.out.println("\n----------------------------------------\n");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("\nEnter your choice: ");
            
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    showTransactionHistory();
                    break;
                case "2":
                    handleWithdraw();
                    break;
                case "3":
                    handleDeposit();
                    break;
                case "4":
                    handleTransfer();
                    break;
                case "5":
                    handleQuit();
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice.");
                    System.out.println("Please select an option between 1 and 5.");
                    break;
            }
        }
    }

    private void showTransactionHistory() {
        ArrayList<Transaction> history = currentAccount.getTransactions();
        System.out.println("\n========================================");
        System.out.println("        TRANSACTION HISTORY");
        System.out.println("========================================");
        
        if (history.isEmpty()) {
            System.out.println("\nNo transactions found for this session.");
        } else {
            System.out.println();
            int idx = 1;
            for (Transaction t : history) {
                System.out.println(idx + ". " + t.toString());
                System.out.println();
                idx++;
            }
        }
        System.out.println("========================================");
        System.out.printf("Current Balance: ₹%.2f\n", currentAccount.getBalance());
    }

    private void handleWithdraw() {
        System.out.print("\nEnter withdrawal amount: ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("\nInvalid amount. Please enter a positive amount.");
        } else if (amount > currentAccount.getBalance()) {
            System.out.println("\nInsufficient Funds.");
            System.out.printf("Available Balance: ₹%.2f\n", currentAccount.getBalance());
        } else {
            boolean success = currentAccount.withdraw(amount);
            if (success) {
                System.out.println("\nWithdrawal successful.");
                System.out.printf("\nAmount Withdrawn: ₹%.2f\n", amount);
                System.out.printf("Remaining Balance: ₹%.2f\n", currentAccount.getBalance());
            } else {
                System.out.println("\nWithdrawal failed.");
            }
        }
    }

    private void handleDeposit() {
        System.out.print("\nEnter deposit amount: ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("\nInvalid amount. Please enter a positive amount.");
        } else {
            boolean success = currentAccount.deposit(amount);
            if (success) {
                System.out.println("\nDeposit successful.");
                System.out.printf("\nAmount Deposited: ₹%.2f\n", amount);
                System.out.printf("New Balance: ₹%.2f\n", currentAccount.getBalance());
            } else {
                System.out.println("\nDeposit failed.");
            }
        }
    }

    private void handleTransfer() {
        System.out.print("\nEnter recipient Account ID: ");
        String recipientId = scanner.nextLine().trim();
        if (recipientId.isEmpty()) {
            System.out.println("\nRecipient account not found.");
            System.out.println("Transfer cancelled.");
            return;
        }
        if (recipientId.equalsIgnoreCase(currentAccount.getAccountId())) {
            System.out.println("\nYou cannot transfer money to your own account.");
            return;
        }
        Account recipient = bank.findAccountByAccountId(recipientId);
        if (recipient == null) {
            System.out.println("\nRecipient account not found.");
            System.out.println("Transfer cancelled.");
            return;
        }

        System.out.print("Enter transfer amount: ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("\nInvalid amount. Please enter a positive amount.");
        } else if (amount > currentAccount.getBalance()) {
            System.out.println("\nInsufficient Funds.");
            System.out.println("Transfer cancelled.");
        } else {
            boolean success = currentAccount.sendTransfer(recipient, amount);
            if (success) {
                System.out.println("\n========================================");
                System.out.println("       TRANSFER SUCCESSFUL");
                System.out.println("========================================");
                System.out.printf("\nRecipient Account : %s\n", recipient.getAccountId());
                System.out.printf("Amount            : ₹%.2f\n", amount);
                System.out.printf("Remaining Balance : ₹%.2f\n", currentAccount.getBalance());
                System.out.println("\n========================================");
            } else {
                System.out.println("\nTransfer failed.");
            }
        }
    }

    private void handleQuit() {
        System.out.println("\n========================================");
        System.out.println("       Thank You for Using Our ATM");
        System.out.println("========================================");
        System.out.printf("\nGoodbye, %s!\n", currentAccount.getAccountHolderName());
        System.out.println("\nHave a great day!");
        System.out.println("========================================");
    }

    private double readAmount() {
        String input = scanner.nextLine().trim();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1; // Return an invalid amount, which will trigger validation errors gracefully.
        }
    }
}
