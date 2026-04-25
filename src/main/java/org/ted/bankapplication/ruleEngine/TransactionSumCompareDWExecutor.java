package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Component;
import org.ted.bankapplication.enums.ProductType;
import org.ted.bankapplication.model.Transaction;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;
import org.ted.bankapplication.repository.primary.TransactionRepository;

@Component
public class TransactionSumCompareDWExecutor implements QueryExecutor {

    private final TransactionRepository repo;

    public TransactionSumCompareDWExecutor(TransactionRepository repo) {
        this.repo = repo;
    }

    @Override
    public boolean supports(String queryType) {
        return queryType.equals("TRANSACTION_SUM_COMPARE_DEPOSIT_WITHDRAW");
    }

    @Override
    public boolean execute(Query query, User user) {

        ProductType productType = ProductType.valueOf(query.getArguments().get(0));
        String operator = query.getArguments().get(1);

        var transactions = repo.findTransactionsByUserId(user.getId());

        long deposit = transactions.stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType().equals("DEPOSIT"))
                .mapToLong(t->t.getAmount().longValue()).sum();


        long withdraw = transactions.stream()
                .filter(t -> t.getProductType() == productType)
                .filter(t -> t.getType().equals("WITHDRAW"))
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