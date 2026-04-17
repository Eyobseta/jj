package com.tracker.util;

import com.tracker.model.Activity;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_PATH = "data/activities.txt";

    public static void saveActivity(Activity activity) {
        // 'true' allows appending instead of overwriting 
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH, true))) {
            writer.println(activity.toString());
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public static List<Activity> loadActivities() {
        List<Activity> activities = new ArrayList<>();
        File file = new File(FILE_PATH);
        
        if (!file.exists()) return activities; // Graceful handling 

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                activities.add(new Activity(parts[0], Integer.parseInt(parts[1]), LocalDate.parse(parts[2])));
            }
        } catch (Exception e) {
            System.err.println("Corrupted file or error: " + e.getMessage());
        }
        return activities;
    }
}