package com.tracker.util;

import com.tracker.model.Activity;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class FileHandler {
    private static final String FILE_PATH = "data/activities.txt";

    public static void saveActivity(Activity activity) {
        // Appends new records instead of overwriting 
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH, true))) {
            writer.println(activity.toString());
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public static String getAnalytics(List<Activity> activities) {
        if (activities.isEmpty()) return "No data recorded yet.";

        // Total time spent on each activity 
        Map<String, Integer> timeMap = activities.stream()
            .collect(Collectors.groupingBy(Activity::getName, Collectors.summingInt(Activity::getDuration)));

        StringBuilder summary = new StringBuilder("--- Activity Analytics ---\n");
        timeMap.forEach((name, time) -> summary.append(String.format("• %s: %d mins\n", name, time)));

        // Most frequent activity [cite: 10]
        String mostFreq = activities.stream()
            .collect(Collectors.groupingBy(Activity::getName, Collectors.counting()))
            .entrySet().stream().max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey).orElse("N/A");

        summary.append("\nMost Frequent: ").append(mostFreq);
        return summary.toString();
    }

    public static List<Activity> loadActivities() {
        List<Activity> activities = new ArrayList<>();
        File file = new File(FILE_PATH);
        // Handle missing files gracefully 
        if (!file.exists()) return activities; 

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    activities.add(new Activity(parts[0], Integer.parseInt(parts[1]), LocalDate.parse(parts[2])));
                }
            }
        } catch (Exception e) {
            System.err.println("File error: " + e.getMessage());
        }
        return activities;
    }
}