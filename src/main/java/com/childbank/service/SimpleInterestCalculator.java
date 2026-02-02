package com.childbank.service;

import com.childbank.model.Account;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SimpleInterestCalculator implements InterestCalculator {
    private final BigDecimal baseAnnualRate; // e.g. 4% = 0.04

    public SimpleInterestCalculator(BigDecimal baseAnnualRate) {
        this.baseAnnualRate = baseAnnualRate;
    }

    @Override
    public BigDecimal calculateMonthlyInterest(Account account) {
        BigDecimal rate = baseAnnualRate;
        int age = account.getHolderAge();
        if (age < 5) rate = rate.add(new BigDecimal("0.01"));
        else if (age <= 12) rate = rate.add(new BigDecimal("0.005"));
        BigDecimal monthlyRate = rate.divide(new BigDecimal("12"), 10, RoundingMode.HALF_UP);
        return account.getBalance().multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
    }
}
