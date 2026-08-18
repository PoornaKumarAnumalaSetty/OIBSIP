package com.atminterface;

import java.util.ArrayList;

public class Account {
    private String accountId;
    private String userId;
    private String accountHolderName;
    private int pin;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(String accountId, String userId, String accountHolderName, int pin, double balance) {
        this.accountId = accountId;
        this.userId = userId;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getAccountId() {
        return accountId;
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    // Expose a copy to prevent external modification of the list itself
    public ArrayList<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        this.transactions.add(new Transaction("DEPOSIT", amount, "Deposit successful."));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        this.transactions.add(new Transaction("WITHDRAW", amount, "Withdrawal successful."));
        return true;
    }

    public boolean sendTransfer(Account recipient, double amount) {
        if (recipient == null || recipient == this || amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        this.transactions.add(new Transaction("TRANSFER_SENT", amount, "To: " + recipient.getAccountId()));
        recipient.receiveTransfer(this, amount);
        return true;
    }

    public void receiveTransfer(Account sender, double amount) {
        if (sender == null || amount <= 0) {
            return;
        }
        this.balance += amount;
        this.transactions.add(new Transaction("TRANSFER_RECEIVED", amount, "From: " + sender.getAccountId()));
    }
}
