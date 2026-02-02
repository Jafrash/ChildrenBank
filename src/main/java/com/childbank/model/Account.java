package com.childbank.model;

import java.math.BigDecimal;
import java.util.UUID;

public interface Account {
    UUID getId();
    String getHolderName();
    int getHolderAge();
    BigDecimal getBalance();
    void deposit(BigDecimal amount);
    void withdraw(BigDecimal amount) throws IllegalArgumentException;
}
