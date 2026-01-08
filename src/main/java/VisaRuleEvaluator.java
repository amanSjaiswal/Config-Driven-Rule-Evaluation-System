package main.java;



import java.util.Collections;
import java.util.Optional;

import main.java.enums.Country;
import main.java.enums.TravelPurpose;
import main.java.enums.VisaType;

public class VisaRuleEvaluator {
    private final RuleRepository repository;

    public VisaRuleEvaluator(RuleRepository repository) {
        this.repository = repository;
    }

    public VisaDecision evaluate(Country dest, Country passport, TravelPurpose purpose, int duration) {
    
        if (duration <= 0) {
            return new VisaDecision(true, VisaType.UNKNOWN, Collections.emptyList(), 0, 
                Collections.singletonList("Invalid stay duration provided."));
        }

        
        Optional<VisaRule> ruleOpt = repository.findRule(dest, passport, purpose);

        // 2. Use Optional to handle the "No rule found" scenario
        return ruleOpt.map(rule -> {
            
            // Scenario: Stay duration exceeds maximum allowed by the rule
            if (duration > rule.getMaxStayDuration()) {
                return new VisaDecision(true, rule.getVisaType(), rule.getDocuments(), 
                    rule.getProcessingDays(), 
                    Collections.singletonList("Stay exceeds maximum allowed duration of " + rule.getMaxStayDuration() + " days."));
            }

            // Normal case: Return the decision from the config
            return new VisaDecision(
                rule.isVisaRequired(),
                rule.getVisaType(),
                rule.getDocuments(),
                rule.getProcessingDays(),
                Collections.emptyList()
            );

        }).orElseGet(() -> 
            // Scenario: No rule found in the JSON config
            new VisaDecision(true, VisaType.UNKNOWN, Collections.emptyList(), 0, 
                Collections.singletonList("No visa rule found for this specific route. Please consult the embassy."))
        );
    }
}