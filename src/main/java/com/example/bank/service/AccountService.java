package com.example.bank.service;

import com.example.bank.entity.Account;
import com.example.bank.entity.CurrentAccount;
import com.example.bank.entity.SavingsAccount;

import java.util.UUID;

public interface AccountService {

    CurrentAccount createCurrentAccount(CurrentAccount account);

    SavingsAccount createSavingsAccount(SavingsAccount account);

    void deposit(UUID accountId, double amount);

    void withdraw(UUID accountId, double amount);

    void transfer(UUID fromAccountId, UUID toAccountId, double amount);

    Account getAccount(UUID accountId);
}

