package main.java;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import main.java.enums.Country;
import main.java.enums.TravelPurpose;

public class RuleRepository {
    private final List<VisaRule> rules;

    public RuleRepository(List<VisaRule> rules) {
        this.rules = rules;
    }

  
    public Optional<VisaRule> findRule(Country dest, Country passport, TravelPurpose purpose) {
        List<VisaRule> matches = rules.stream()
            .filter(r -> r.getDestination() == dest)
            .filter(r -> r.getPassportCountry() == passport)
            .filter(r -> r.getPurpose() == purpose)
            .collect(Collectors.toList());

        // Check for 'Multiple Rule Conflict' as per assignment requirements
        if (matches.size() > 1) {
            System.err.println("⚠️ Warning: Multiple conflicting rules found for this route!");
        }

        return matches.stream().findFirst();
    }
}