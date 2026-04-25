package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Component;
import org.ted.bankapplication.enums.ProductType;
import org.ted.bankapplication.model.Transaction;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;
import org.ted.bankapplication.repository.primary.TransactionRepository;

@Component
public class TransactionSumCompareExecutor implements QueryExecutor {

    private final TransactionRepository repo;

    public TransactionSumCompareExecutor(TransactionRepository repo) {
        this.repo = repo;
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

        long sum = repo.findTransactionsByUserId(user.getId())
                .stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType().equals(txType))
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
