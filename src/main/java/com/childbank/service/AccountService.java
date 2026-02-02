package com.childbank.service;

import com.childbank.model.Account;
import com.childbank.repo.AccountRepository;
import java.math.BigDecimal;
import java.util.UUID;

public class AccountService {
    private final AccountRepository repository;
    private final NotificationService notifier;
    private final InterestCalculator interestCalculator;

    public AccountService(AccountRepository repository, NotificationService notifier, InterestCalculator interestCalculator) {
        this.repository = repository;
        this.notifier = notifier;
        this.interestCalculator = interestCalculator;
    }

    public void openAccount(Account account) {
        repository.save(account);
        notifier.notify(account.getHolderName(), "Account opened: " + account.getId());
    }

    public void deposit(UUID accountId, BigDecimal amount) {
        Account acc = repository.findById(accountId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        acc.deposit(amount);
        repository.save(acc);
        notifier.notify(acc.getHolderName(), "Deposited " + amount + " new balance " + acc.getBalance());
    }

    public void withdraw(UUID accountId, BigDecimal amount) {
        Account acc = repository.findById(accountId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        acc.withdraw(amount);
        repository.save(acc);
        notifier.notify(acc.getHolderName(), "Withdrawn " + amount + " new balance " + acc.getBalance());
    }

    public void applyMonthlyInterest(UUID accountId) {
        Account acc = repository.findById(accountId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        BigDecimal interest = interestCalculator.calculateMonthlyInterest(acc);
        if (interest.compareTo(BigDecimal.ZERO) > 0) {
            acc.deposit(interest);
            repository.save(acc);
            notifier.notify(acc.getHolderName(), "Interest applied " + interest + " new balance " + acc.getBalance());
        }
    }
}
