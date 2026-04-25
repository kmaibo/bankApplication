package org.ted.bankapplication.repository.primary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.bankapplication.model.BankAccount;
import org.ted.bankapplication.model.User;

import java.util.List;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    List<BankAccount> findByUser(User user);
    Optional<BankAccount> findByAccountNumber(String accountNumber);

}
