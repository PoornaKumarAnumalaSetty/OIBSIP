package com.atminterface;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        if (account != null) {
            accounts.add(account);
        }
    }

    public Account findAccountByUserId(String userId) {
        if (userId == null) {
            return null;
        }
        for (Account account : accounts) {
            if (account.getUserId().equalsIgnoreCase(userId)) {
                return account;
            }
        }
        return null;
    }

    public Account findAccountByAccountId(String accountId) {
        if (accountId == null) {
            return null;
        }
        for (Account account : accounts) {
            if (account.getAccountId().equalsIgnoreCase(accountId)) {
                return account;
            }
        }
        return null;
    }

    public Account authenticate(String userId, int pin) {
        Account account = findAccountByUserId(userId);
        if (account != null && account.getPin() == pin) {
            return account;
        }
        return null;
    }
}
