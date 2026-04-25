package org.ted.bankapplication.service;

import com.github.benmanes.caffeine.cache.Cache;
import org.springframework.stereotype.Service;
import org.ted.bankapplication.model.Transaction;
import org.ted.bankapplication.repository.primary.TransactionRepository;

import java.util.List;

@Service
public class TransactionQueryService {

    private final TransactionRepository repository;
    private final Cache<Long, List<Transaction>> cache;

    public TransactionQueryService(TransactionRepository repository,
                                   Cache<Long, List<Transaction>> cache) {
        this.repository = repository;
        this.cache = cache;
    }

    public List<Transaction> getUserTransactions(Long userId) {
        return cache.get(userId, id ->
                repository.findAllUserTransactions(id)
        );
    }
}