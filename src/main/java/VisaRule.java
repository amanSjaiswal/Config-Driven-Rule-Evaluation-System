package main.java;

import java.util.List;

import main.java.enums.Country;
import main.java.enums.DocumentType;
import main.java.enums.TravelPurpose;
import main.java.enums.VisaType;

public class VisaRule {
    private Country destination;
    private Country passportCountry;
    private TravelPurpose purpose;
    private int maxStayDuration;
    private boolean visaRequired;
    private VisaType visaType;
    private List<DocumentType> documents;
    private int processingDays;


    public Country getDestination() { return destination; }
    public Country getPassportCountry() { return passportCountry; }
    public TravelPurpose getPurpose() { return purpose; }
    public int getMaxStayDuration() { return maxStayDuration; }
    public boolean isVisaRequired() { return visaRequired; }
    public VisaType getVisaType() { return visaType; }
    public List<DocumentType> getDocuments() { return documents; }
    public int getProcessingDays() { return processingDays; }
}