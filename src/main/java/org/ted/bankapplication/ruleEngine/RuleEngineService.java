package org.ted.bankapplication.ruleEngine;

import org.springframework.stereotype.Service;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Rule;
import org.ted.bankapplication.repository.secondary.RuleRepository;

import java.util.List;

@Service
public class RuleEngineService {

    private final RuleRepository ruleRepository;
    private final List<QueryExecutor> executors;

    public RuleEngineService(RuleRepository ruleRepository,
                             List<QueryExecutor> executors) {
        this.ruleRepository = ruleRepository;
        this.executors = executors;
    }

    public List<Rule> getValidRules(User user) {
        return ruleRepository.findAll()
                .stream()
                .filter(rule -> evaluate(rule, user))
                .toList();
    }

    private boolean evaluate(Rule rule, User user) {

        return rule.getQueries().stream()
                .allMatch(query -> {

                    QueryExecutor executor = executors.stream()
                            .filter(e -> e.supports(query.getQuery()))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("No executor"));

                    boolean result = executor.execute(query, user);

                    return query.isNegate() ? !result : result;
                });
    }
}