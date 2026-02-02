package com.childbank.service;

import com.childbank.model.Account;
import java.math.BigDecimal;

public interface InterestCalculator {
    BigDecimal calculateMonthlyInterest(Account account);
}
