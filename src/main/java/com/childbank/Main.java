package com.childbank;

import com.childbank.model.ChildAccount;
import com.childbank.repo.InMemoryAccountRepository;
import com.childbank.service.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        var repo = new InMemoryAccountRepository();
        var notifier = new ConsoleNotificationService();
        var interestCalc = new SimpleInterestCalculator(new BigDecimal("0.04")); // 4% base
        var service = new AccountService(repo, notifier, interestCalc);

        var acc = new ChildAccount("Aarav", 7, "Parent Kumar", new BigDecimal("1000"));
        service.openAccount(acc);

        service.deposit(acc.getId(), new BigDecimal("500"));
        try {
            service.withdraw(acc.getId(), new BigDecimal("800"));
        } catch (Exception e) {
            System.out.println("Withdraw failed: " + e.getMessage());
        }

        service.applyMonthlyInterest(acc.getId());

        System.out.println("Final account: " + repo.findById(acc.getId()).get());
    }
}
