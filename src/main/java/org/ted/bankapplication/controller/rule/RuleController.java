package org.ted.bankapplication.controller.rule;

import org.springframework.web.bind.annotation.*;
import org.ted.bankapplication.model.rule.Rule;
import org.ted.bankapplication.repository.secondary.RuleRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rule")
public class RuleController {

    private final RuleRepository repository;

    public RuleController(RuleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Rule create(@RequestBody Rule rule) {
        return repository.save(rule);
    }

    @GetMapping
    public Map<String, List<Rule>> getAll() {
        return Map.of("data", repository.findAll());
    }

    @DeleteMapping("/{productId}")
    public void delete(@PathVariable String productId) {
        repository.deleteByProductId(productId);
    }
}
