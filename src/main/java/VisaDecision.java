package main.java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import main.java.enums.DocumentType;
import main.java.enums.VisaType;

public final class VisaDecision {
    private final boolean visaRequired;
    private final VisaType visaType;
    private final List<DocumentType> requiredDocuments;
    private final int estimatedProcessingDays;
    private final List<String> warnings;

    public VisaDecision(boolean visaRequired, VisaType visaType, 
                        List<DocumentType> docs, int days, List<String> warnings) {
        this.visaRequired = visaRequired;
        this.visaType = visaType;
        this.estimatedProcessingDays = days;
        this.requiredDocuments = Collections.unmodifiableList(new ArrayList<>(docs));
        this.warnings = Collections.unmodifiableList(new ArrayList<>(warnings));
    }

    public boolean isVisaRequired() { return visaRequired; }
    public VisaType getVisaType() { return visaType; }
    public List<DocumentType> getRequiredDocuments() { return requiredDocuments; }
    public int getEstimatedProcessingDays() { return estimatedProcessingDays; }
    public List<String> getWarnings() { return warnings; }

    @Override
    public String toString() {
        return "VisaDecision{" + "required=" + visaRequired + ", type=" + visaType + 
               ", docs=" + requiredDocuments + ", days=" + estimatedProcessingDays + 
               ", warnings=" + warnings + '}';
    }
}