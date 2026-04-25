package org.ted.bankapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.bankapplication.model.BankAccount;
import org.ted.bankapplication.model.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccountOrToAccount(BankAccount from, BankAccount to);
}
