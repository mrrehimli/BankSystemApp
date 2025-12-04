package com.example.bank.controller;

import com.example.bank.entity.Account;
import com.example.bank.entity.CurrentAccount;
import com.example.bank.entity.SavingsAccount;
import com.example.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/current")
    public ResponseEntity<CurrentAccount> createCurrentAccount(@RequestBody CurrentAccount account) {
        return ResponseEntity.ok(accountService.createCurrentAccount(account));
    }

    @PostMapping("/savings")
    public ResponseEntity<SavingsAccount> createSavingsAccount(@RequestBody SavingsAccount account) {
        return ResponseEntity.ok(accountService.createSavingsAccount(account));
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<String> deposit(@PathVariable("id") UUID accountId,
                                          @RequestParam double amount) {
        accountService.deposit(accountId, amount);
        return ResponseEntity.ok("Deposit successful");
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable("id") UUID accountId,
                                           @RequestParam double amount) {
        accountService.withdraw(accountId, amount);
        return ResponseEntity.ok("Withdraw successful");
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam UUID fromAccountId,
                                           @RequestParam UUID toAccountId,
                                           @RequestParam double amount) {
        accountService.transfer(fromAccountId, toAccountId, amount);
        return ResponseEntity.ok("Transfer successful");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable("id") UUID accountId) {
        return ResponseEntity.ok(accountService.getAccount(accountId));
    }
}
