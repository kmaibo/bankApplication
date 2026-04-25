package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Component;
import org.ted.bankapplication.enums.ProductType;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;
import org.ted.bankapplication.repository.primary.TransactionRepository;

@Component
public class ActiveUserOfExecutor implements QueryExecutor {

    private final TransactionRepository repo;

    public ActiveUserOfExecutor(TransactionRepository repo) {
        this.repo = repo;
    }

    @Override
    public boolean supports(String queryType) {
        return queryType.equals("ACTIVE_USER_OF");
    }

    @Override
    public boolean execute(Query query, User user) {
        ProductType type = ProductType.valueOf(query.getArguments().get(0));

        long count = repo.findTransactionsByUserId(user.getId())
                .stream()
                .filter(t -> t.getProductType() == type)
                .count();

        return count >= 5;
    }
}
