package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Component;
import org.ted.bankapplication.enums.ProductType;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;
import org.ted.bankapplication.repository.primary.TransactionRepository;
import org.ted.bankapplication.service.TransactionQueryService;

@Component
public class UserOfExecutor implements QueryExecutor {

    private final TransactionRepository repository;
    private final TransactionQueryService queryService;

    public UserOfExecutor(TransactionRepository repository, TransactionQueryService queryService) {
        this.repository = repository;
        this.queryService = queryService;
    }

    @Override
    public boolean supports(String queryType) {
        return queryType.equals("USER_OF");
    }

    @Override
    public boolean execute(Query query, User user) {
        ProductType type = ProductType.valueOf(query.getArguments().get(0));

        return repository.findAllUserTransactions(user.getId())
                .stream().anyMatch(t -> t.getProductType() == type);
    }
}
