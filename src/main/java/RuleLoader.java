package main.java;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class RuleLoader {

    public static List<VisaRule> loadRules(String filePath) {
        Gson gson = new Gson();
        // Using try-with-resources to ensure the file is closed automatically
        try (Reader reader = new FileReader(filePath)) {
            // This 'TypeToken' tells GSON how to handle the List of VisaRules
            Type listType = new TypeToken<ArrayList<VisaRule>>(){}.getType();
            List<VisaRule> rules = gson.fromJson(reader, listType);
            
            return (rules != null) ? rules : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("❌ Error: Could not load the JSON config file at " + filePath);
            return new ArrayList<>();
        }
    }
}