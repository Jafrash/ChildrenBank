package com.childbank.repo;

import com.childbank.model.Account;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    void save(Account account);
    Optional<Account> findById(UUID id);
    void delete(UUID id);
}
