package com.example.bank.service;

import com.example.bank.entity.Account;
import com.example.bank.entity.CurrentAccount;
import com.example.bank.entity.SavingsAccount;
import com.example.bank.entity.Transaction;
import com.example.bank.enums.AccountType;
import com.example.bank.enums.TransactionType;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.TransactionRepository;
import com.example.bank.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public CurrentAccount createCurrentAccount(CurrentAccount account) {
        account.setAccountType(AccountType.CURRENT);
        return accountRepository.save(account);
    }

    @Override
    public SavingsAccount createSavingsAccount(SavingsAccount account) {
        account.setAccountType(AccountType.SAVINGS);
        return accountRepository.save(account);
    }

    @Override
    public void deposit(UUID accountId, double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transaction tx = Transaction.builder()
                .amount(amount)
                .type(TransactionType.DEPOSIT)
                .toAccount(account)
                .date(LocalDateTime.now())
                .build();
        transactionRepository.save(tx);
    }

    @Override
    public void withdraw(UUID accountId, double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if(account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction tx = Transaction.builder()
                .amount(amount)
                .type(TransactionType.WITHDRAW)
                .fromAccount(account)
                .date(LocalDateTime.now())
                .build();
        transactionRepository.save(tx);
    }

    @Override
    public void transfer(UUID fromAccountId, UUID toAccountId, double amount) {
        Account from = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new RuntimeException("From account not found"));
        Account to = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if(from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance for transfer");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepository.save(from);
        accountRepository.save(to);

        Transaction tx = Transaction.builder()
                .amount(amount)
                .type(TransactionType.TRANSFER)
                .fromAccount(from)
                .toAccount(to)
                .date(LocalDateTime.now())
                .build();
        transactionRepository.save(tx);
    }

    @Override
    public Account getAccount(UUID accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}
