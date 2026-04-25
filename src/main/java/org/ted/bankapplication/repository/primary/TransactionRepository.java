package org.ted.bankapplication.repository.primary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.ted.bankapplication.model.BankAccount;
import org.ted.bankapplication.model.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
    SELECT t FROM Transaction t
    WHERE t.fromAccount.user.id = :userId
       OR t.toAccount.user.id = :userId
""")
    List<Transaction> findAllUserTransactions(Long userId);
}
