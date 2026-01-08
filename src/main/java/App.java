package main.java;

import java.util.List;
import java.util.Scanner;

import main.java.enums.Country;
import main.java.enums.TravelPurpose;


public class App {
    public static void main(String[] args) {
      
        List<VisaRule> rules = RuleLoader.loadRules("D:\\TripFactoryAssignment\\src\\resources\\rules.json");
        RuleRepository repository = new RuleRepository(rules);
        VisaRuleEvaluator evaluator = new VisaRuleEvaluator(repository);
        
        Scanner scanner = new Scanner(System.in);

       
        System.out.println(" VISA REQUIREMENT CHECKER ");
      
        while (true) {
            try {
                System.out.println("\n--- New Inquiry (Type 'exit' to quit) ---");
                
                System.out.print("Enter Passport Country (e.g., INDIA, USA): ");
                String passportStr = scanner.next().toUpperCase();
                if (passportStr.equals("EXIT")) break;
                Country passport = Country.valueOf(passportStr);

                System.out.print("Enter Destination Country (e.g., GERMANY, UK): ");
                Country destination = Country.valueOf(scanner.next().toUpperCase());

                System.out.print("Enter Purpose (TOURIST, BUSINESS): ");
                TravelPurpose purpose = TravelPurpose.valueOf(scanner.next().toUpperCase());

                System.out.print("Enter Planned Stay Duration (days): ");
                int duration = scanner.nextInt();

                // Process Request
                VisaDecision decision = evaluator.evaluate(destination, passport, purpose, duration);
                System.out.println("Processing your request....");
                System.out.println("-----------------------------------------");
                System.out.println( "the DTOs object string  ---->"+decision.toString());
                System.out.println("-----------------------------------------");
                // Display Output
                printResult(decision);

              // System.out.println("        DECISION RESULT             ");
               

            } catch (IllegalArgumentException e) {
                System.out.println("Error: Invalid Input. Please use the exact names from the Enums.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine(); 
            }
        }
        System.out.println("Thank you for using the Visa Checker. Goodbye!");
        scanner.close();
    }

    private static void printResult(VisaDecision d) {
        System.out.println("-----------------------------------------");
        System.out.println("        DECISION RESULT             ");
        System.out.println("-----------------------------------------");
      
        System.out.println("Visa Required: " + (d.isVisaRequired() ? "YES" : "NO "));
        System.out.println("Visa Type:     " + d.getVisaType());
        System.out.println("Processing:    " + d.getEstimatedProcessingDays() + " days (approx)");
        System.out.println("Documents:     " + d.getRequiredDocuments());
        if (!d.getWarnings().isEmpty()) {
            System.out.println("WARNINGS:   " + d.getWarnings());
        }
        System.out.println("-----------------------------------------");
    }
}