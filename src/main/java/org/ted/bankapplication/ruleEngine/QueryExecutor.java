package org.ted.bankapplication.ruleEngine;

import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.Query;

public interface QueryExecutor {

    boolean supports(String queryType);

    boolean execute(Query query, User user);
}
