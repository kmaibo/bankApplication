package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Component;
import org.ted.bankapplication.enums.ProductType;
import org.ted.bankapplication.enums.TransactionType;
import org.ted.bankapplication.model.Transaction;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;
import org.ted.bankapplication.repository.primary.TransactionRepository;
import org.ted.bankapplication.service.TransactionQueryService;

@Component
public class TransactionSumCompareDWExecutor implements QueryExecutor {

    private final TransactionRepository repo;
    private final TransactionQueryService queryService;

    public TransactionSumCompareDWExecutor(TransactionRepository repo, TransactionQueryService queryService) {
        this.repo = repo;
        this.queryService = queryService;
    }

    @Override
    public boolean supports(String queryType) {
        return queryType.equals("TRANSACTION_SUM_COMPARE_DEPOSIT_WITHDRAW");
    }

    @Override
    public boolean execute(Query query, User user) {

        ProductType productType = ProductType.valueOf(query.getArguments().get(0));
        String operator = query.getArguments().get(1);

        var transactions = repo.findAllUserTransactions(user.getId());

        long deposit = transactions.stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType() == TransactionType.DEPOSIT)
                .mapToLong(t->t.getAmount().longValue()).sum();


        long withdraw = transactions.stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType() == TransactionType.DEPOSIT)
                .mapToLong(t->t.getAmount().longValue()).sum();

        return compare(deposit, withdraw, operator);
    }

    private boolean compare(long a, long b, String op) {
        return switch (op) {
            case ">" -> a > b;
            case "<" -> a < b;
            case "=" -> a == b;
            case ">=" -> a >= b;
            case "<=" -> a <= b;
            default -> throw new IllegalArgumentException();
        };
    }
}