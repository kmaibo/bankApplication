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
public class TransactionSumCompareExecutor implements QueryExecutor {

    private final TransactionRepository repo;
    private final TransactionQueryService queryService;

    public TransactionSumCompareExecutor(TransactionRepository repo, TransactionQueryService queryService) {
        this.repo = repo;
        this.queryService = queryService;
    }

    @Override
    public boolean supports(String queryType) {
        return queryType.equals("TRANSACTION_SUM_COMPARE");
    }

    @Override
    public boolean execute(Query query, User user) {

        ProductType productType = ProductType.valueOf(query.getArguments().get(0));
        String txType = query.getArguments().get(1);
        String operator = query.getArguments().get(2);
        long value = Long.parseLong(query.getArguments().get(3));

        long sum = repo.findAllUserTransactions(user.getId())
                .stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType() == TransactionType.DEPOSIT)
                .mapToLong(t->t.getAmount().longValue()).sum();

        return compare(sum, value, operator);
    }

    private boolean compare(long a, long b, String op) {
        return switch (op) {
            case ">" -> a > b;
            case "<" -> a < b;
            case "=" -> a == b;
            case ">=" -> a >= b;
            case "<=" -> a <= b;
            default -> throw new IllegalArgumentException("Unknown operator " + op);
        };
    }
}
