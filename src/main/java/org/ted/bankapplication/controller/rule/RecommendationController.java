package org.ted.bankapplication.controller.rule;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.ted.bankapplication.model.User;
import org.ted.bankapplication.model.rule.RecommendationResponse;
import org.ted.bankapplication.model.rule.Rule;
import org.ted.bankapplication.repository.primary.UserRepository;
import org.ted.bankapplication.ruleEngine.RuleEngineService;

import java.util.List;

@RestController
@RequestMapping("/recommendation")
public class RecommendationController {


    private final UserRepository userRepository;
    private final RuleEngineService ruleEngineService;

    public RecommendationController(UserRepository userRepository,RuleEngineService ruleEngineService) {
        this.userRepository = userRepository;
        this.ruleEngineService = ruleEngineService;
    }

    @GetMapping("/{userId}")
    public List<RecommendationResponse> recommend(@PathVariable long userId) {

        User user = userRepository.findById(userId).orElseThrow();

        List<Rule> validRules = ruleEngineService.getValidRules(user);

        return validRules.stream()
                .map(rule -> new RecommendationResponse(
                        rule.getProductId(),
                        rule.getProductName(),
                        rule.getProductText()
                ))
                .toList();
    }
}
