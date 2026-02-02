package com.childbank.model;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.Objects;

public class ChildAccount implements Account {
    private final UUID id;
    private final String holderName;
    private final int holderAge;
    private final String guardianName;
    private BigDecimal balance;

    public ChildAccount(String holderName, int holderAge, String guardianName, BigDecimal initialDeposit) {
        if (holderAge <= 0 || holderAge > 18) throw new IllegalArgumentException("Age must be 1-18");
        this.id = UUID.randomUUID();
        this.holderName = Objects.requireNonNull(holderName);
        this.holderAge = holderAge;
        this.guardianName = Objects.requireNonNull(guardianName);
        this.balance = initialDeposit != null ? initialDeposit.max(BigDecimal.ZERO) : BigDecimal.ZERO;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public String getHolderName() { return holderName; }

    @Override
    public int getHolderAge() { return holderAge; }

    @Override
    public BigDecimal getBalance() { return balance; }

    @Override
    public synchronized void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance = balance.add(amount);
    }

    @Override
    public synchronized void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Withdraw must be positive");
        // business rule: children cannot withdraw more than 50% of balance in single transaction or exceed 2000 units
        BigDecimal limit = balance.multiply(new BigDecimal("0.5"));
        BigDecimal hardLimit = new BigDecimal("2000");
        BigDecimal allowed = limit.min(hardLimit);
        if (amount.compareTo(allowed) > 0) throw new IllegalArgumentException("Withdrawal exceeds permitted child limit");
        if (amount.compareTo(balance) > 0) throw new IllegalArgumentException("Insufficient funds");
        balance = balance.subtract(amount);
    }

    public String getGuardianName() { return guardianName; }

    @Override
    public String toString() {
        return "ChildAccount{id=" + id + ", holder='" + holderName + "', age=" + holderAge + ", guardian='" + guardianName + "', balance=" + balance + "}";
    }
}
