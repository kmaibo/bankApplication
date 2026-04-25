package org.ted.bankapplication.repository.secondary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ted.bankapplication.model.rule.Rule;

import java.util.UUID;

public interface RuleRepository extends JpaRepository<Rule, UUID> {
    void deleteByProductId(String productId);
}